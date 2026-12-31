package com.codice.estudio.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.theme.SemanticDanger
import com.codice.estudio.ui.theme.SemanticSuccess
import com.codice.estudio.ui.theme.SemanticWarning
import com.codice.estudio.ui.theme.subjectAccentColor

@Composable
fun ReviewScreen(
    snapshot: StudyStateSnapshot,
    darkTheme: Boolean,
    contentPadding: PaddingValues,
    onReviewCard: (StudyFlashcard, ReviewRating) -> Unit,
    onOpenUnit: (String) -> Unit
) {
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }
    var reviewedCount by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var showHint by remember { mutableStateOf(false) }

    val now = System.currentTimeMillis()
    val dueCards = remember(snapshot.flashcardProgress, selectedSubject) {
        CurriculumCatalog.flashcardsForSubject(selectedSubject).filter { card ->
            val progress = snapshot.flashcardProgress[card.id]
            progress == null || SpacedRepetitionEngine.isDue(progress, now)
        }.sortedBy { card ->
            val p = snapshot.flashcardProgress[card.id]
            when {
                p == null -> 1L
                p.lapses > 0 -> 0L
                else -> p.nextReviewAtMillis
            }
        }
    }

    val currentCard = dueCards.firstOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Repaso Inteligente SM-2", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Repetición espaciada adaptativa que refuerza justo antes de que olvides.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Filtro por materia
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = selectedSubject == null,
                onClick = {
                    selectedSubject = null
                    flipped = false
                    showHint = false
                },
                label = { Text("Todas (${CurriculumCatalog.allFlashcards.size})") }
            )
            SubjectId.entries.forEach { subj ->
                FilterChip(
                    selected = selectedSubject == subj,
                    onClick = {
                        selectedSubject = subj
                        flipped = false
                        showHint = false
                    },
                    label = { Text(subj.shortName) }
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Pendientes ahora: ${dueCards.size}", style = MaterialTheme.typography.labelLarge)
            Text("Repasadas esta sesión: $reviewedCount", style = MaterialTheme.typography.labelLarge, color = SemanticSuccess)
        }

        if (currentCard == null) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, SemanticSuccess.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SemanticSuccess, modifier = Modifier.size(48.dp))
                    Text("¡Cola de repaso al día!", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Todas las tarjetas de este filtro están programadas para futuros repasos óptimos según tu curva de memoria.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            val accent = subjectAccentColor(currentCard.subjectId, darkTheme)
            val progress = snapshot.flashcardProgress[currentCard.id]
            val unitTitle = CurriculumCatalog.unitById(currentCard.unitId)?.title ?: ""
            val retention = SpacedRepetitionEngine.estimateRetentionPercent(progress, now)

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { flipped = !flipped }
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(shape = RoundedCornerShape(8.dp), color = accent.copy(alpha = 0.14f)) {
                            Text(
                                text = currentCard.subjectId.displayName,
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = if (progress == null) "Nueva" else "Retención: $retention% · Rep. ${progress.repetitions}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Text(unitTitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Text(currentCard.front, style = MaterialTheme.typography.headlineSmall)

                    if (!flipped && showHint) {
                        Surface(shape = RoundedCornerShape(10.dp), color = SemanticWarning.copy(alpha = 0.14f)) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = SemanticWarning, modifier = Modifier.size(18.dp))
                                Text(currentCard.hint, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    if (flipped) {
                        HorizontalDivider()
                        Text("RESPUESTA", style = MaterialTheme.typography.labelMedium, color = accent)
                        Text(currentCard.back, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "Abrir unidad completa →",
                            style = MaterialTheme.typography.labelLarge,
                            color = accent,
                            modifier = Modifier.clickable { onOpenUnit(currentCard.unitId) }
                        )
                    } else {
                        Text(
                            text = "Intenta formular la respuesta mentalmente antes de voltear la tarjeta.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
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
                        Text("Voltear tarjeta")
                    }
                }
            } else {
                Text("¿Cómo te fue recordándolo?", style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ReviewRating.entries.forEach { rating ->
                        val intervalText = SpacedRepetitionEngine.previewIntervalLabel(progress, currentCard, rating, now)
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
                                    onReviewCard(currentCard, rating)
                                    reviewedCount++
                                    flipped = false
                                    showHint = false
                                }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp)
                            ) {
                                Text(rating.label, style = MaterialTheme.typography.labelLarge, color = btnColor)
                                Text(intervalText, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}
