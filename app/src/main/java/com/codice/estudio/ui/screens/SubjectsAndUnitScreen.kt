package com.codice.estudio.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.StudyUnit
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.components.InteractiveQuestionCard
import com.codice.estudio.ui.theme.SemanticDanger
import com.codice.estudio.ui.theme.SemanticSuccess
import com.codice.estudio.ui.theme.SemanticWarning
import com.codice.estudio.ui.theme.subjectAccentColor
import com.codice.estudio.ui.theme.subjectIcon

@Composable
fun SubjectsLibraryScreen(
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    contentPadding: PaddingValues,
    onOpenSubject: (SubjectId) -> Unit,
    onOpenLab: (SubjectId) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Biblioteca Troncal", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "7 materias · 28 unidades progresivas de Secundaria a Preuniversitario.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(SubjectId.entries, key = { it.name }) { subject ->
            val summary = SpacedRepetitionEngine.computeSubjectMastery(subject, CurriculumCatalog.allUnits, snapshot)
            val accent = subjectAccentColor(subject, darkTheme)

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenSubject(subject) }
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = accent.copy(alpha = 0.14f),
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = subjectIcon(subject),
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.padding(11.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(subject.displayName, style = MaterialTheme.typography.titleLarge)
                            Text(
                                subject.tagline,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            "${summary.masteryScore}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                    }

                    LinearProgressIndicator(
                        progress = { (summary.masteryScore / 100f).coerceIn(0f, 1f) },
                        color = accent,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "${summary.totalUnits} unidades · ${summary.dueCards} tarjetas hoy",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = accent.copy(alpha = 0.12f),
                            modifier = Modifier.clickable { onOpenLab(subject) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.Science, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
                                Text("Abrir Lab", style = MaterialTheme.typography.labelLarge, color = accent)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subjectId: SubjectId,
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    onBack: () -> Unit,
    onOpenUnit: (String) -> Unit,
    onOpenLab: (SubjectId) -> Unit
) {
    val units = remember(subjectId) { CurriculumCatalog.unitsForSubject(subjectId) }
    val accent = subjectAccentColor(subjectId, darkTheme)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subjectId.displayName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { onOpenLab(subjectId) }) {
                        Icon(Icons.Rounded.Science, contentDescription = "Abrir laboratorio", tint = accent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = accent.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(subjectId.tagline, style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(
                            onClick = { onOpenLab(subjectId) },
                            border = BorderStroke(1.dp, accent)
                        ) {
                            Icon(Icons.Rounded.Science, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Laboratorio: ${subjectId.labTitle}", color = accent)
                        }
                    }
                }
            }

            items(units, key = { it.id }) { unit ->
                val mastery = SpacedRepetitionEngine.computeUnitMastery(unit, snapshot)
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenUnit(unit.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = accent.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    "Unidad ${unit.order} · ${unit.level.label}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                "${mastery.masteryScore}% dominio",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (mastery.masteryScore >= 75) SemanticSuccess else accent
                            )
                        }

                        Text(unit.title, style = MaterialTheme.typography.titleLarge)
                        Text(
                            unit.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        LinearProgressIndicator(
                            progress = { (mastery.masteryScore / 100f).coerceIn(0f, 1f) },
                            color = accent,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = if (mastery.lessonRead) "✓ Lección" else "○ Lección",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (mastery.lessonRead) SemanticSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Práctica ${mastery.attemptedQuestions}/${mastery.totalQuestions}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (mastery.feynmanCompleted) "✓ Feynman" else "○ Feynman",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (mastery.feynmanCompleted) SemanticSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun UnitStudyScreen(
    unit: StudyUnit,
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    onBack: () -> Unit,
    onOpenOtherUnit: (String) -> Unit,
    onOpenLab: (SubjectId) -> Unit,
    onMarkUnitRead: (String) -> Unit,
    onRecordAttempt: (PracticeQuestion, Boolean, ConfidenceLevel, Int) -> Unit,
    onSaveFeynman: (String, String, Int, Int, Int) -> Unit,
    onReviewFlashcard: (StudyFlashcard, ReviewRating) -> Unit
) {
    val accent = subjectAccentColor(unit.subjectId, darkTheme)
    var selectedTab by remember(unit.id) { mutableIntStateOf(0) }
    val tabs = listOf("Lección", "Práctica", "Feynman", "Tarjetas")
    val mastery = SpacedRepetitionEngine.computeUnitMastery(unit, snapshot)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(unit.title, maxLines = 1, style = MaterialTheme.typography.titleMedium)
                        Text(
                            "${unit.subjectId.displayName} · ${unit.level.label} · ${mastery.masteryScore}% dominio",
                            style = MaterialTheme.typography.labelMedium,
                            color = accent
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { onOpenLab(unit.subjectId) }) {
                        Icon(Icons.Rounded.Science, contentDescription = "Laboratorio", tint = accent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label) }
                    )
                }
            }

            when (selectedTab) {
                0 -> LessonTabContent(
                    unit = unit,
                    accent = accent,
                    darkTheme = darkTheme,
                    isRead = mastery.lessonRead,
                    onMarkRead = { onMarkUnitRead(unit.id) },
                    onOpenOtherUnit = onOpenOtherUnit,
                    onGoToPractice = { selectedTab = 1 }
                )

                1 -> UnitPracticeTabContent(
                    unit = unit,
                    darkTheme = darkTheme,
                    onRecordAttempt = onRecordAttempt
                )

                2 -> UnitFeynmanTabContent(
                    unit = unit,
                    accent = accent,
                    existingText = snapshot.feynmanEntries[unit.id]?.explanationText ?: "",
                    onSave = { text, matched, total, rating ->
                        onSaveFeynman(unit.id, text, matched, total, rating)
                    }
                )

                3 -> UnitFlashcardsTabContent(
                    unit = unit,
                    snapshot = snapshot,
                    accent = accent,
                    onReview = onReviewFlashcard
                )
            }
        }
    }
}

@Composable
private fun LessonTabContent(
    unit: StudyUnit,
    accent: Color,
    darkTheme: Boolean,
    isRead: Boolean,
    onMarkRead: () -> Unit,
    onOpenOtherUnit: (String) -> Unit,
    onGoToPractice: () -> Unit
) {
    var revealedSteps by remember(unit.id) { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // La Gran Idea
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = accent.copy(alpha = 0.11f),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("LA GRAN IDEA", style = MaterialTheme.typography.labelMedium, color = accent)
                Text(unit.bigIdea, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            }
        }

        // Bloques teóricos estructurados
        unit.sections.forEachIndexed { idx, section ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("${idx + 1}. ${section.title}", style = MaterialTheme.typography.titleLarge)
                    Text(section.body, style = MaterialTheme.typography.bodyMedium)

                    if (!section.formulaOrKey.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = section.formulaOrKey,
                                fontFamily = FontFamily.Monospace,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = accent,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (!section.formulaExplanation.isNullOrBlank()) {
                        Text(
                            text = section.formulaExplanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (!section.highlightNote.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SemanticWarning.copy(alpha = 0.12f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = section.highlightNote,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }

        // Ejemplo resuelto interactivo paso a paso (predicción activa)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("EJEMPLO RESUELTO PASO A PASO", style = MaterialTheme.typography.labelMedium, color = accent)
                Text(unit.workedExample.problem, style = MaterialTheme.typography.titleMedium)
                Text(
                    "Intenta anticipar cada paso mentalmente antes de revelarlo:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                unit.workedExample.steps.forEachIndexed { idx, step ->
                    val isRevealed = idx < revealedSteps
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isRevealed) accent.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Paso ${idx + 1}: ${step.prompt}", style = MaterialTheme.typography.titleSmall)
                            if (isRevealed) {
                                Text(
                                    step.resolution,
                                    fontFamily = FontFamily.Monospace,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = accent
                                )
                                Text(
                                    step.reasoning,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else {
                                Text(
                                    "Pulsa el botón inferior para comprobar tu razonamiento...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                if (revealedSteps < unit.workedExample.steps.size) {
                    Button(
                        onClick = { revealedSteps++ },
                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Revelar paso ${revealedSteps + 1} de ${unit.workedExample.steps.size}")
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SemanticSuccess.copy(alpha = 0.14f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Resultado final: ${unit.workedExample.finalAnswer}",
                            style = MaterialTheme.typography.titleSmall,
                            color = SemanticSuccess,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // Trampas comunes de examen
        Text("Trampas comunes en exámenes", style = MaterialTheme.typography.titleLarge)
        unit.commonMistakes.forEach { trap ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SemanticDanger.copy(alpha = 0.06f)),
                border = BorderStroke(1.dp, SemanticDanger.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Warning, contentDescription = null, tint = SemanticDanger, modifier = Modifier.size(18.dp))
                        Text(trap.trapTitle, style = MaterialTheme.typography.titleSmall, color = SemanticDanger)
                    }
                    Text("Error habitual: ${trap.wrongThinking}", style = MaterialTheme.typography.bodySmall)
                    Text("Por qué falla: ${trap.whyItFails}", style = MaterialTheme.typography.bodySmall)
                    Text(
                        "Enfoque correcto: ${trap.correctApproach}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = SemanticSuccess
                    )
                }
            }
        }

        // Conexiones interdisciplinarias navegables
        Text("Conexiones con otras materias", style = MaterialTheme.typography.titleLarge)
        unit.connections.forEach { link ->
            val targetColor = subjectAccentColor(link.targetSubjectId, darkTheme)
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, targetColor.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenOtherUnit(link.targetUnitId) }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CompareArrows, contentDescription = null, tint = targetColor)
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            "${link.targetSubjectId.displayName} · ${link.connectionTitle}",
                            style = MaterialTheme.typography.titleSmall,
                            color = targetColor
                        )
                        Text(link.explanation, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        HorizontalDivider()

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = onMarkRead,
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(if (isRead) "Lección completada" else "Marcar leída")
            }
            Button(
                onClick = {
                    if (!isRead) onMarkRead()
                    onGoToPractice()
                },
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.weight(1f)
            ) {
                Text("Ir a Práctica →")
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun UnitPracticeTabContent(
    unit: StudyUnit,
    darkTheme: Boolean,
    onRecordAttempt: (PracticeQuestion, Boolean, ConfidenceLevel, Int) -> Unit
) {
    var currentIndex by remember(unit.id) { mutableIntStateOf(0) }
    var sessionCorrect by remember(unit.id) { mutableIntStateOf(0) }
    var completed by remember(unit.id) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (completed) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Práctica de unidad completada", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Aciertos en esta ronda: $sessionCorrect de ${unit.questions.size}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        "Todos los errores quedaron registrados automáticamente en tu Cuaderno de Errores para recuperación dirigida.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = {
                            currentIndex = 0
                            sessionCorrect = 0
                            completed = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Practicar de nuevo")
                    }
                }
            }
        } else {
            val question = unit.questions[currentIndex]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Pregunta ${currentIndex + 1} de ${unit.questions.size}", style = MaterialTheme.typography.labelLarge)
                Text("Aciertos: $sessionCorrect", style = MaterialTheme.typography.labelLarge, color = SemanticSuccess)
            }
            LinearProgressIndicator(
                progress = { (currentIndex + 1f) / unit.questions.size.coerceAtLeast(1) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
            )

            InteractiveQuestionCard(
                question = question,
                darkTheme = darkTheme,
                allowHints = true,
                onEvaluated = { ok, conf, hints ->
                    if (ok) sessionCorrect++
                    onRecordAttempt(question, ok, conf, hints)
                },
                onNext = {
                    if (currentIndex < unit.questions.lastIndex) {
                        currentIndex++
                    } else {
                        completed = true
                    }
                },
                nextButtonLabel = if (currentIndex < unit.questions.lastIndex) "Siguiente pregunta" else "Ver resumen"
            )
        }
        Spacer(Modifier.height(20.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun UnitFeynmanTabContent(
    unit: StudyUnit,
    accent: Color,
    existingText: String,
    onSave: (String, Int, Int, Int) -> Unit
) {
    var explanation by remember(unit.id, existingText) { mutableStateOf(existingText) }
    var evaluated by remember(unit.id) { mutableStateOf<SpacedRepetitionEngine.FeynmanEvaluation?>(null) }
    var showModel by remember(unit.id) { mutableStateOf(false) }
    val rubricChecked = remember(unit.id) {
        mutableStateListOf<Boolean>().apply { repeat(unit.feynman.rubricChecks.size) { add(false) } }
    }
    var savedFeedback by remember(unit.id) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = accent.copy(alpha = 0.1f),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Psychology, contentDescription = null, tint = accent)
                    Text("MÉTODO FEYNMAN · ENSEÑA PARA DOMINAR", style = MaterialTheme.typography.labelMedium, color = accent)
                }
                Text(unit.feynman.promptQuestion, style = MaterialTheme.typography.titleMedium)
            }
        }

        OutlinedTextField(
            value = explanation,
            onValueChange = {
                explanation = it
                savedFeedback = false
            },
            label = { Text("Explícalo con tus propias palabras (sin copiar la teoría)") },
            minLines = 5,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Autoevaluación de comprensión:", style = MaterialTheme.typography.titleSmall)
        unit.feynman.rubricChecks.forEachIndexed { idx, checkText ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { rubricChecked[idx] = !rubricChecked[idx] }
            ) {
                Checkbox(checked = rubricChecked[idx], onCheckedChange = { rubricChecked[idx] = it })
                Text(checkText, style = MaterialTheme.typography.bodySmall)
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    val eval = SpacedRepetitionEngine.evaluateFeynman(explanation, unit.feynman.expectedKeywords)
                    evaluated = eval
                    val rating = rubricChecked.count { it }
                    onSave(explanation, eval.matchedKeywords.size, unit.feynman.expectedKeywords.size, rating)
                    savedFeedback = true
                },
                enabled = explanation.trim().length >= 10,
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.weight(1f)
            ) {
                Text("Evaluar y guardar")
            }
            OutlinedButton(onClick = { showModel = !showModel }) {
                Text(if (showModel) "Ocultar modelo" else "Ver modelo")
            }
        }

        if (savedFeedback && evaluated != null) {
            val ev = evaluated!!
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Cobertura de conceptos clave: ${ev.coveragePercent}% (guardado en tu cuaderno)",
                        style = MaterialTheme.typography.titleSmall,
                        color = accent
                    )
                    Text(ev.feedback, style = MaterialTheme.typography.bodySmall)
                    if (ev.matchedKeywords.isNotEmpty()) {
                        Text("Conceptos presentes:", style = MaterialTheme.typography.labelMedium, color = SemanticSuccess)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            ev.matchedKeywords.forEach { kw ->
                                Surface(shape = RoundedCornerShape(8.dp), color = SemanticSuccess.copy(alpha = 0.14f)) {
                                    Text("✓ $kw", style = MaterialTheme.typography.labelMedium, color = SemanticSuccess, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                }
                            }
                        }
                    }
                    if (ev.missingKeywords.isNotEmpty()) {
                        Text("Te faltó mencionar:", style = MaterialTheme.typography.labelMedium, color = SemanticWarning)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            ev.missingKeywords.forEach { kw ->
                                Surface(shape = RoundedCornerShape(8.dp), color = SemanticWarning.copy(alpha = 0.16f)) {
                                    Text("• $kw", style = MaterialTheme.typography.labelMedium, color = SemanticWarning, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showModel) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("SÍNTESIS MODELO DE REFERENCIA", style = MaterialTheme.typography.labelMedium, color = accent)
                    Text(unit.feynman.modelSummary, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun UnitFlashcardsTabContent(
    unit: StudyUnit,
    snapshot: StudyStateSnapshot,
    accent: Color,
    onReview: (StudyFlashcard, ReviewRating) -> Unit
) {
    var index by remember(unit.id) { mutableIntStateOf(0) }
    var flipped by remember(unit.id, index) { mutableStateOf(false) }
    var showHint by remember(unit.id, index) { mutableStateOf(false) }

    val card = unit.flashcards[index % unit.flashcards.size]
    val progress = snapshot.flashcardProgress[card.id]
    val retention = SpacedRepetitionEngine.estimateRetentionPercent(progress, System.currentTimeMillis())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Tarjeta ${index + 1} de ${unit.flashcards.size}", style = MaterialTheme.typography.labelLarge)
            Text(
                text = if (progress == null) "Nueva" else "Retención estimada: $retention%",
                style = MaterialTheme.typography.labelLarge,
                color = accent
            )
        }

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.4f)),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { flipped = !flipped }
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = if (flipped) "RESPUESTA ACTIVA" else "PREGUNTA DE RECUPERACIÓN",
                    style = MaterialTheme.typography.labelMedium,
                    color = accent
                )
                Text(card.front, style = MaterialTheme.typography.titleLarge)

                if (!flipped && showHint) {
                    Surface(shape = RoundedCornerShape(10.dp), color = SemanticWarning.copy(alpha = 0.14f)) {
                        Text("Pista: ${card.hint}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                    }
                }

                if (flipped) {
                    HorizontalDivider()
                    Text(card.back, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        if (!flipped) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { showHint = true }, modifier = Modifier.weight(1f)) {
                    Text("Ver pista")
                }
                Button(
                    onClick = { flipped = true },
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mostrar respuesta")
                }
            }
        } else {
            Text("Califica qué tan fácil fue recordarlo (SM-2):", style = MaterialTheme.typography.labelLarge)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                ReviewRating.entries.forEach { rating ->
                    val nextLabel = SpacedRepetitionEngine.previewIntervalLabel(progress, card, rating)
                    val btnColor = when (rating) {
                        ReviewRating.AGAIN -> SemanticDanger
                        ReviewRating.HARD -> SemanticWarning
                        ReviewRating.GOOD -> accent
                        ReviewRating.EASY -> SemanticSuccess
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = btnColor.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, btnColor),
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                onReview(card, rating)
                                flipped = false
                                showHint = false
                                index = (index + 1) % unit.flashcards.size
                            }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp)
                        ) {
                            Text(rating.label, style = MaterialTheme.typography.labelLarge, color = btnColor)
                            Text(nextLabel, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }
    }
}
