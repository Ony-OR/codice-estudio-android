package com.codice.estudio.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.QuestionPayload
import com.codice.estudio.ui.theme.SemanticDanger
import com.codice.estudio.ui.theme.SemanticDangerDark
import com.codice.estudio.ui.theme.SemanticSuccess
import com.codice.estudio.ui.theme.SemanticSuccessDark
import com.codice.estudio.ui.theme.SemanticWarning
import com.codice.estudio.ui.theme.subjectAccentColor

/**
 * Motor visual unificado de preguntas activas con:
 * - Opción múltiple con feedback específico por distractor
 * - Entrada numérica / fracciones con tolerancia
 * - Reordenamiento táctil de pasos/cronologías
 * - Pistas Socráticas en 2 niveles
 * - Calibración metacognitiva de confianza (detección de Ilusiones de Competencia)
 */
@Composable
fun InteractiveQuestionCard(
    question: PracticeQuestion,
    darkTheme: Boolean,
    allowHints: Boolean = true,
    onEvaluated: (isCorrect: Boolean, confidence: ConfidenceLevel, hintsUsed: Int) -> Unit,
    onNext: (() -> Unit)? = null,
    nextButtonLabel: String = "Siguiente pregunta"
) {
    val accent = subjectAccentColor(question.subjectId, darkTheme)
    val successColor = if (darkTheme) SemanticSuccessDark else SemanticSuccess
    val dangerColor = if (darkTheme) SemanticDangerDark else SemanticDanger

    var selectedOption by remember(question.id) { mutableIntStateOf(-1) }
    var numericInput by remember(question.id) { mutableStateOf("") }
    val orderedSteps = remember(question.id) {
        val initial = (question.payload as? QuestionPayload.OrderSteps)?.correctOrder?.let { orig ->
            val shuffled = orig.shuffled()
            if (shuffled == orig && orig.size > 1) orig.reversed() else shuffled
        } ?: emptyList()
        mutableStateListOf<String>().apply { addAll(initial) }
    }

    var confidence by remember(question.id) { mutableStateOf(ConfidenceLevel.DUDOSO) }
    var hintsRevealed by remember(question.id) { mutableIntStateOf(0) }
    var submitted by remember(question.id) { mutableStateOf(false) }
    var isCorrect by remember(question.id) { mutableStateOf(false) }

    val canSubmit = when (question.payload) {
        is QuestionPayload.MultipleChoice -> selectedOption >= 0
        is QuestionPayload.NumericInput -> numericInput.isNotBlank()
        is QuestionPayload.OrderSteps -> orderedSteps.isNotEmpty()
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Encabezado con materia y dificultad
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
                        text = "${question.subjectId.shortName} · ${question.difficulty.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = when (question.payload) {
                        is QuestionPayload.MultipleChoice -> "Opción razonada"
                        is QuestionPayload.NumericInput -> "Cálculo exacto"
                        is QuestionPayload.OrderSteps -> "Ordenar secuencia"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(text = question.prompt, style = MaterialTheme.typography.titleMedium)

            // Cuerpo según tipo de pregunta
            when (val payload = question.payload) {
                is QuestionPayload.MultipleChoice -> {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        payload.options.forEachIndexed { idx, optText ->
                            val isSelected = selectedOption == idx
                            val isRightOpt = idx == payload.correctIndex
                            val borderColor = when {
                                submitted && isRightOpt -> successColor
                                submitted && isSelected && !isRightOpt -> dangerColor
                                isSelected -> accent
                                else -> MaterialTheme.colorScheme.outline
                            }
                            val bgColor = when {
                                submitted && isRightOpt -> successColor.copy(alpha = 0.12f)
                                submitted && isSelected && !isRightOpt -> dangerColor.copy(alpha = 0.12f)
                                isSelected -> accent.copy(alpha = 0.10f)
                                else -> Color.Transparent
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bgColor,
                                border = BorderStroke(if (isSelected || (submitted && isRightOpt)) 1.8.dp else 1.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !submitted) { selectedOption = idx }
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "${'A' + idx}. $optText",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isSelected || (submitted && isRightOpt)) FontWeight.SemiBold else FontWeight.Normal
                                    )
                                    if (submitted && (isSelected || isRightOpt) && idx < payload.distractorExplanations.size) {
                                        Text(
                                            text = payload.distractorExplanations[idx],
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isRightOpt) successColor else dangerColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                is QuestionPayload.NumericInput -> {
                    OutlinedTextField(
                        value = numericInput,
                        onValueChange = { if (!submitted) numericInput = it },
                        enabled = !submitted,
                        label = { Text(payload.placeholder) },
                        suffix = if (payload.unit.isNotBlank()) {
                            { Text(payload.unit) }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (submitted) {
                        Text(
                            text = "Respuesta esperada: ${formatCleanNumber(payload.expectedValue)} ${payload.unit}".trim(),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isCorrect) successColor else dangerColor
                        )
                    }
                }

                is QuestionPayload.OrderSteps -> {
                    Text(
                        text = payload.instruction,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        orderedSteps.forEachIndexed { idx, stepText ->
                            val matchesPosition = submitted && idx < payload.correctOrder.size && payload.correctOrder[idx] == stepText
                            val borderColor = when {
                                submitted && matchesPosition -> successColor
                                submitted && !matchesPosition -> dangerColor
                                else -> MaterialTheme.colorScheme.outline
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (submitted) borderColor.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                border = BorderStroke(1.dp, borderColor),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${idx + 1}.",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = accent,
                                        modifier = Modifier.width(24.dp)
                                    )
                                    Text(
                                        text = stepText,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (!submitted) {
                                        IconButton(
                                            onClick = {
                                                if (idx > 0) {
                                                    val tmp = orderedSteps[idx - 1]
                                                    orderedSteps[idx - 1] = orderedSteps[idx]
                                                    orderedSteps[idx] = tmp
                                                }
                                            },
                                            enabled = idx > 0,
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(Icons.Rounded.KeyboardArrowUp, contentDescription = "Subir")
                                        }
                                        IconButton(
                                            onClick = {
                                                if (idx < orderedSteps.lastIndex) {
                                                    val tmp = orderedSteps[idx + 1]
                                                    orderedSteps[idx + 1] = orderedSteps[idx]
                                                    orderedSteps[idx] = tmp
                                                }
                                            },
                                            enabled = idx < orderedSteps.lastIndex,
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Bajar")
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (submitted && !isCorrect) {
                        Text(
                            text = "Orden correcto:\n" + payload.correctOrder.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n"),
                            style = MaterialTheme.typography.bodySmall,
                            color = successColor
                        )
                    }
                }
            }

            // Pistas socráticas en 2 niveles
            if (allowHints && !submitted) {
                if (hintsRevealed >= 1) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SemanticWarning.copy(alpha = 0.12f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Pista 1: ${question.hint1}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
                if (hintsRevealed >= 2) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SemanticWarning.copy(alpha = 0.16f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Pista 2: ${question.hint2}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
                if (hintsRevealed < 2) {
                    OutlinedButton(
                        onClick = { hintsRevealed++ },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (hintsRevealed == 0) "Pedir pista socrática (1/2)" else "Pedir pista clave (2/2)")
                    }
                }
            }

            // Calibración metacognitiva antes de comprobar
            if (!submitted) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "¿Qué tan seguro estás de tu respuesta?",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ConfidenceLevel.entries.forEach { level ->
                            FilterChip(
                                selected = confidence == level,
                                onClick = { confidence = level },
                                label = { Text(level.label) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        val correct = when (val p = question.payload) {
                            is QuestionPayload.MultipleChoice -> selectedOption == p.correctIndex
                            is QuestionPayload.NumericInput -> SpacedRepetitionEngine.evaluateNumericAnswer(numericInput, p)
                            is QuestionPayload.OrderSteps -> orderedSteps.toList() == p.correctOrder
                        }
                        isCorrect = correct
                        submitted = true
                        onEvaluated(correct, confidence, hintsRevealed)
                    },
                    enabled = canSubmit,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Comprobar respuesta")
                }
            } else {
                // Retroalimentación completa + detección de Ilusión de Competencia
                val illusion = SpacedRepetitionEngine.isCompetenceIllusion(isCorrect, confidence)
                val feedbackColor = if (isCorrect) successColor else dangerColor

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = feedbackColor.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, feedbackColor.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = feedbackColor
                            )
                            Text(
                                text = if (isCorrect) "¡Correcto!" else "Revisa este fallo (guardado en Cuaderno de Errores)",
                                style = MaterialTheme.typography.titleSmall,
                                color = feedbackColor
                            )
                        }
                        Text(question.solutionExplanation, style = MaterialTheme.typography.bodySmall)

                        if (illusion) {
                            Spacer(Modifier.height(2.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SemanticWarning.copy(alpha = 0.18f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Rounded.Warning, contentDescription = null, tint = SemanticWarning, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "Ilusión de competencia detectada: marcaste 'Seguro' pero hubo un error (${question.errorCategory.label}). ${question.errorCategory.advice}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }

                if (onNext != null) {
                    Button(
                        onClick = onNext,
                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(nextButtonLabel)
                    }
                }
            }
        }
    }
}

private fun formatCleanNumber(value: Double): String {
    return if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()
}
