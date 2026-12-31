package com.codice.estudio.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.ErrorNotebookItem
import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.components.InteractiveQuestionCard
import com.codice.estudio.ui.theme.SemanticDanger
import com.codice.estudio.ui.theme.SemanticSuccess
import com.codice.estudio.ui.theme.SemanticWarning
import com.codice.estudio.ui.theme.subjectAccentColor
import kotlinx.coroutines.delay

@Composable
fun ExamAndErrorsScreen(
    initialTab: Int,
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    contentPadding: PaddingValues,
    onRecordAttempt: (PracticeQuestion, Boolean, ConfidenceLevel, Int) -> Unit,
    onUpdateErrorNote: (String, String, Boolean) -> Unit,
    onLogStudyMinutes: (SubjectId?, Int, String) -> Unit,
    onOpenUnit: (String) -> Unit
) {
    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 2)) }
    var recoveryQuestionIds by remember { mutableStateOf<List<String>?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
    ) {
        TabRow(selectedTabIndex = activeTab) {
            Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Simulacro") })
            val errCount = snapshot.errorNotebook.count { !it.resolved }
            Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Errores ($errCount)") })
            Tab(selected = activeTab == 2, onClick = { activeTab = 2 }, text = { Text("Pomodoro") })
        }

        when (activeTab) {
            0 -> ExamSimulatorTab(
                snapshot = snapshot,
                darkTheme = darkTheme,
                forcedQuestionIds = recoveryQuestionIds,
                onClearForced = { recoveryQuestionIds = null },
                onRecordAttempt = onRecordAttempt,
                onLogMinutes = { mins -> onLogStudyMinutes(null, mins, "Simulacro") }
            )

            1 -> ErrorNotebookTab(
                errors = snapshot.errorNotebook,
                darkTheme = darkTheme,
                onUpdateErrorNote = onUpdateErrorNote,
                onOpenUnit = onOpenUnit,
                onStartRecovery = { ids ->
                    recoveryQuestionIds = ids
                    activeTab = 0
                }
            )

            2 -> FocusPomodoroTab(
                darkTheme = darkTheme,
                onCompleteSession = { subject, mins ->
                    onLogStudyMinutes(subject, mins, "Pomodoro")
                }
            )
        }
    }
}

private data class ExamAnswerLog(
    val question: PracticeQuestion,
    val isCorrect: Boolean,
    val confidence: ConfidenceLevel
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExamSimulatorTab(
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    forcedQuestionIds: List<String>?,
    onClearForced: () -> Unit,
    onRecordAttempt: (PracticeQuestion, Boolean, ConfidenceLevel, Int) -> Unit,
    onLogMinutes: (Int) -> Unit
) {
    val selectedSubjects = remember { mutableStateListOf<SubjectId>().apply { addAll(SubjectId.entries) } }
    var questionCount by remember { mutableIntStateOf(10) }
    var timerEnabled by remember { mutableStateOf(true) }
    var allowHints by remember { mutableStateOf(false) }

    var activeQuestions by remember { mutableStateOf<List<PracticeQuestion>>(emptyList()) }
    var currentIdx by remember { mutableIntStateOf(0) }
    var secondsLeft by remember { mutableIntStateOf(0) }
    var examFinished by remember { mutableStateOf(false) }
    val answerLogs = remember { mutableStateListOf<ExamAnswerLog>() }

    // Si venimos desde "Entrenar mis errores"
    LaunchedEffect(forcedQuestionIds) {
        if (!forcedQuestionIds.isNullOrEmpty()) {
            val qs = forcedQuestionIds.mapNotNull { CurriculumCatalog.questionById(it) }
            if (qs.isNotEmpty()) {
                activeQuestions = qs
                currentIdx = 0
                answerLogs.clear()
                examFinished = false
                timerEnabled = false
                allowHints = true
                secondsLeft = qs.size * 90
            }
            onClearForced()
        }
    }

    LaunchedEffect(activeQuestions, examFinished, timerEnabled) {
        if (activeQuestions.isNotEmpty() && !examFinished && timerEnabled) {
            while (secondsLeft > 0 && !examFinished) {
                delay(1000L)
                secondsLeft--
            }
            if (secondsLeft == 0 && !examFinished) {
                examFinished = true
                onLogMinutes((activeQuestions.size * 1).coerceAtLeast(3))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (activeQuestions.isEmpty()) {
            Text("Simulacro Intercalado de Examen", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Mezcla preguntas de distintas materias (práctica intercalada) con calibración metacognitiva para entrenar bajo condiciones reales.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text("Materias incluidas:", style = MaterialTheme.typography.titleSmall)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                SubjectId.entries.forEach { subj ->
                    val isSelected = subj in selectedSubjects
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected && selectedSubjects.size > 1) selectedSubjects.remove(subj)
                            else if (!isSelected) selectedSubjects.add(subj)
                        },
                        label = { Text(subj.shortName) }
                    )
                }
            }

            Text("Extensión del simulacro:", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(8, 15, 25).forEach { count ->
                    FilterChip(
                        selected = questionCount == count,
                        onClick = { questionCount = count },
                        label = { Text("$count preguntas") }
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = timerEnabled,
                    onClick = { timerEnabled = !timerEnabled },
                    label = { Text(if (timerEnabled) "Cronómetro: SÍ" else "Cronómetro: Libre") }
                )
                FilterChip(
                    selected = allowHints,
                    onClick = { allowHints = !allowHints },
                    label = { Text(if (allowHints) "Pistas: Permitidas" else "Modo estricto (sin pistas)") }
                )
            }

            Button(
                onClick = {
                    val unresolvedIds = snapshot.errorNotebook.filter { !it.resolved }.map { it.questionId }.toSet()
                    val qs = CurriculumCatalog.buildExamQuestions(
                        subjects = selectedSubjects.toSet(),
                        count = questionCount,
                        prioritizeQuestionIds = unresolvedIds
                    )
                    activeQuestions = qs
                    currentIdx = 0
                    answerLogs.clear()
                    examFinished = false
                    secondsLeft = qs.size * 75
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Comenzar simulacro")
            }
        } else if (examFinished) {
            val correctTotal = answerLogs.count { it.isCorrect }
            val totalAnswered = answerLogs.size.coerceAtLeast(1)
            val pct = (correctTotal * 100) / totalAnswered
            val illusions = answerLogs.count { SpacedRepetitionEngine.isCompetenceIllusion(it.isCorrect, it.confidence) }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("AUTOPSIA DEL SIMULACRO", style = MaterialTheme.typography.labelMedium)
                    Text("$pct% de precisión ($correctTotal / ${answerLogs.size})", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        if (illusions > 0) "Atención: $illusions ilusiones de competencia detectadas (fallos con confianza alta)."
                        else "Excelente calibración metacognitiva: cero ilusiones de competencia.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Text("Desglose por materia", style = MaterialTheme.typography.titleMedium)
            answerLogs.groupBy { it.question.subjectId }.forEach { (subj, list) ->
                val ok = list.count { it.isCorrect }
                val sPct = (ok * 100) / list.size
                val color = subjectAccentColor(subj, darkTheme)
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(subj.displayName, style = MaterialTheme.typography.titleSmall)
                            Text("$ok / ${list.size} ($sPct%)", color = color, fontWeight = FontWeight.Bold)
                        }
                        LinearProgressIndicator(
                            progress = { sPct / 100f },
                            color = color,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )
                    }
                }
            }

            Button(
                onClick = { activeQuestions = emptyList() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Configurar nuevo simulacro")
            }
        } else {
            val q = activeQuestions[currentIdx]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Pregunta ${currentIdx + 1} de ${activeQuestions.size}", style = MaterialTheme.typography.titleSmall)
                if (timerEnabled) {
                    val mins = secondsLeft / 60
                    val secs = secondsLeft % 60
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (secondsLeft < 60) SemanticDanger.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(
                                text = String.format("%02d:%02d", mins, secs),
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            LinearProgressIndicator(
                progress = { (currentIdx + 1f) / activeQuestions.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
            )

            InteractiveQuestionCard(
                question = q,
                darkTheme = darkTheme,
                allowHints = allowHints,
                onEvaluated = { ok, conf, hints ->
                    answerLogs.add(ExamAnswerLog(q, ok, conf))
                    onRecordAttempt(q, ok, conf, hints)
                },
                onNext = {
                    if (currentIdx < activeQuestions.lastIndex) {
                        currentIdx++
                    } else {
                        examFinished = true
                        onLogMinutes((activeQuestions.size / 2).coerceAtLeast(3))
                    }
                },
                nextButtonLabel = if (currentIdx < activeQuestions.lastIndex) "Siguiente" else "Finalizar y ver autopsia"
            )

            OutlinedButton(
                onClick = { activeQuestions = emptyList() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Abandonar simulacro")
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ErrorNotebookTab(
    errors: List<ErrorNotebookItem>,
    darkTheme: Boolean,
    onUpdateErrorNote: (String, String, Boolean) -> Unit,
    onOpenUnit: (String) -> Unit,
    onStartRecovery: (List<String>) -> Unit
) {
    var showResolved by remember { mutableStateOf(false) }
    val visible = remember(errors, showResolved) {
        if (showResolved) errors else errors.filter { !it.resolved }
    }
    val unresolvedIds = remember(errors) { errors.filter { !it.resolved }.map { it.questionId } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Cuaderno de Errores", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Los mejores estudiantes estudian sus fallos: aquí se registran tus errores, ilusiones de competencia y notas personales de corrección.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (unresolvedIds.isNotEmpty()) {
                Button(
                    onClick = { onStartRecovery(unresolvedIds) },
                    colors = ButtonDefaults.buttonColors(containerColor = SemanticDanger),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Entrenar ${unresolvedIds.size} fallos")
                }
            }
            FilterChip(
                selected = showResolved,
                onClick = { showResolved = !showResolved },
                label = { Text(if (showResolved) "Mostrando todos" else "Ver resueltos") }
            )
        }

        if (visible.isEmpty()) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SemanticSuccess, modifier = Modifier.size(40.dp))
                    Text("Sin errores pendientes", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Cuando falles una pregunta en práctica o simulacro aparecerá aquí automáticamente para que hagas su autopsia.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            visible.forEach { item ->
                val question = CurriculumCatalog.questionById(item.questionId)
                val accent = subjectAccentColor(item.subjectId, darkTheme)
                var noteDraft by remember(item.questionId, item.userDiagnosisNote) { mutableStateOf(item.userDiagnosisNote) }

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, if (item.illusionCount > 0 && !item.resolved) SemanticWarning else MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "${item.subjectId.displayName} · ${item.errorCategory.label}",
                                style = MaterialTheme.typography.labelLarge,
                                color = accent
                            )
                            Text(
                                text = "Fallos: ${item.mistakeCount}" + if (item.illusionCount > 0) " · ⚠ Ilusión" else "",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (item.illusionCount > 0) SemanticWarning else SemanticDanger
                            )
                        }

                        if (question != null) {
                            Text(question.prompt, style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Clave: ${question.solutionExplanation}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        OutlinedTextField(
                            value = noteDraft,
                            onValueChange = { noteDraft = it },
                            label = { Text("Mi nota de autopsia (¿por qué fallé y cómo evitarlo?)") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { onOpenUnit(item.unitId) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Repasar unidad")
                            }
                            Button(
                                onClick = { onUpdateErrorNote(item.questionId, noteDraft, !item.resolved) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (item.resolved) "Reabrir" else "Guardar y resolver")
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun FocusPomodoroTab(
    darkTheme: Boolean,
    onCompleteSession: (SubjectId?, Int) -> Unit
) {
    var selectedSubject by remember { mutableStateOf<SubjectId?>(SubjectId.MATH) }
    var durationMinutes by remember { mutableIntStateOf(25) }
    var secondsRemaining by remember { mutableIntStateOf(25 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var finishedBanner by remember { mutableStateOf(false) }

    val accent = selectedSubject?.let { subjectAccentColor(it, darkTheme) } ?: MaterialTheme.colorScheme.primary

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (secondsRemaining > 0 && isRunning) {
                delay(1000L)
                secondsRemaining--
            }
            if (secondsRemaining == 0 && isRunning) {
                isRunning = false
                finishedBanner = true
                onCompleteSession(selectedSubject, durationMinutes)
            }
        }
    }

    val progress = 1f - (secondsRemaining.toFloat() / (durationMinutes * 60).coerceAtLeast(1))
    val trackBg = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Sesión de Enfoque Profundo", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Estudia sin distracciones; al completar el bloque, tus minutos se suman a tu meta diaria y racha.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            SubjectId.entries.forEach { subj ->
                FilterChip(
                    selected = selectedSubject == subj,
                    onClick = { selectedSubject = subj },
                    label = { Text(subj.shortName) }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(15, 25, 45).forEach { mins ->
                FilterChip(
                    selected = durationMinutes == mins,
                    onClick = {
                        if (!isRunning) {
                            durationMinutes = mins
                            secondsRemaining = mins * 60
                            finishedBanner = false
                        }
                    },
                    label = { Text("$mins min") }
                )
            }
        }

        // Anillo circular de progreso en Canvas
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(210.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeW = 14.dp.toPx()
                val inset = strokeW / 2f
                val arcSize = Size(size.width - strokeW, size.height - strokeW)
                drawArc(
                    color = trackBg,
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokeW)
                )
                drawArc(
                    color = accent,
                    startAngle = -90f,
                    sweepAngle = 360f * progress.coerceIn(0f, 1f),
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = String.format("%02d:%02d", secondsRemaining / 60, secondsRemaining % 60),
                    style = MaterialTheme.typography.displaySmall,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = selectedSubject?.displayName ?: "Estudio general",
                    style = MaterialTheme.typography.bodySmall,
                    color = accent
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = {
                    finishedBanner = false
                    isRunning = !isRunning
                },
                colors = ButtonDefaults.buttonColors(containerColor = accent)
            ) {
                Icon(if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(if (isRunning) "Pausar" else "Iniciar bloque")
            }
            OutlinedButton(
                onClick = {
                    isRunning = false
                    secondsRemaining = durationMinutes * 60
                    finishedBanner = false
                }
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = "Reiniciar")
            }
        }

        OutlinedButton(
            onClick = {
                val elapsedMins = ((durationMinutes * 60 - secondsRemaining) / 60).coerceAtLeast(1)
                isRunning = false
                secondsRemaining = durationMinutes * 60
                finishedBanner = true
                onCompleteSession(selectedSubject, elapsedMins)
            }
        ) {
            Text("Registrar avance manual ahora")
        }

        if (finishedBanner) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SemanticSuccess.copy(alpha = 0.14f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "¡Sesión registrada en tu historial de estudio y meta diaria!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SemanticSuccess,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}
