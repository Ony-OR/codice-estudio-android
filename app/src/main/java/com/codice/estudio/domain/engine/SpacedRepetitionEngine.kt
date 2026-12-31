package com.codice.estudio.domain.engine

import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.FlashcardProgress
import com.codice.estudio.domain.model.QuestionPayload
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.StudyUnit
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.domain.model.SubjectMasterySummary
import com.codice.estudio.domain.model.UnitMasterySummary
import java.text.Normalizer
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Motor cognitivo de repetición espaciada (SM-2 mejorado), evaluación de respuestas,
 * calibración metacognitiva y análisis del reto Feynman.
 */
object SpacedRepetitionEngine {

    private const val MILLIS_PER_DAY = 86_400_000L
    private const val MILLIS_TEN_MINUTES = 600_000L
    private const val MIN_EASE_FACTOR = 1.3

    fun scheduleReview(
        current: FlashcardProgress?,
        card: StudyFlashcard,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis()
    ): FlashcardProgress {
        val base = current ?: FlashcardProgress(
            cardId = card.id,
            unitId = card.unitId,
            subjectId = card.subjectId
        )

        val quality = rating.quality
        val newEase = max(
            MIN_EASE_FACTOR,
            base.easeFactor + (0.1 - (5 - quality) * (0.08 + (5 - quality) * 0.02))
        )

        return when (rating) {
            ReviewRating.AGAIN -> base.copy(
                repetitions = 0,
                intervalDays = 0.0,
                easeFactor = max(MIN_EASE_FACTOR, base.easeFactor - 0.2),
                lapses = base.lapses + 1,
                nextReviewAtMillis = nowMillis + MILLIS_TEN_MINUTES,
                lastReviewedAtMillis = nowMillis
            )

            ReviewRating.HARD -> {
                val nextInterval = when {
                    base.repetitions == 0 -> 0.5
                    base.intervalDays < 1.0 -> 1.0
                    else -> max(1.0, base.intervalDays * 1.2)
                }
                base.copy(
                    repetitions = base.repetitions + 1,
                    intervalDays = nextInterval,
                    easeFactor = max(MIN_EASE_FACTOR, newEase - 0.05),
                    nextReviewAtMillis = nowMillis + (nextInterval * MILLIS_PER_DAY).toLong(),
                    lastReviewedAtMillis = nowMillis
                )
            }

            ReviewRating.GOOD -> {
                val nextInterval = when (base.repetitions) {
                    0 -> 1.0
                    1 -> 4.0
                    else -> max(1.0, base.intervalDays * newEase)
                }
                base.copy(
                    repetitions = base.repetitions + 1,
                    intervalDays = nextInterval,
                    easeFactor = newEase,
                    nextReviewAtMillis = nowMillis + (nextInterval * MILLIS_PER_DAY).toLong(),
                    lastReviewedAtMillis = nowMillis
                )
            }

            ReviewRating.EASY -> {
                val nextInterval = when (base.repetitions) {
                    0 -> 3.0
                    1 -> 7.0
                    else -> max(2.0, base.intervalDays * newEase * 1.3)
                }
                base.copy(
                    repetitions = base.repetitions + 1,
                    intervalDays = nextInterval,
                    easeFactor = newEase + 0.1,
                    nextReviewAtMillis = nowMillis + (nextInterval * MILLIS_PER_DAY).toLong(),
                    lastReviewedAtMillis = nowMillis
                )
            }
        }
    }

    fun previewIntervalLabel(
        current: FlashcardProgress?,
        card: StudyFlashcard,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis()
    ): String {
        val scheduled = scheduleReview(current, card, rating, nowMillis)
        return when {
            rating == ReviewRating.AGAIN -> "10 min"
            scheduled.intervalDays < 1.0 -> "12 h"
            scheduled.intervalDays < 1.5 -> "1 día"
            scheduled.intervalDays < 30.0 -> "${scheduled.intervalDays.roundToInt()} días"
            else -> "${(scheduled.intervalDays / 30.0).roundToInt()} meses"
        }
    }

    /**
     * Estima la retención actual (0..100%) usando una curva exponencial de olvido R = e^(-t/S).
     */
    fun estimateRetentionPercent(progress: FlashcardProgress?, nowMillis: Long): Int {
        if (progress == null || progress.lastReviewedAtMillis == 0L) return 0
        val elapsedDays = max(0.0, (nowMillis - progress.lastReviewedAtMillis).toDouble() / MILLIS_PER_DAY)
        val stabilityDays = max(0.5, progress.intervalDays * 1.45)
        val retention = exp(-elapsedDays / stabilityDays)
        return (retention * 100.0).roundToInt().coerceIn(5, 100)
    }

    fun isDue(progress: FlashcardProgress?, nowMillis: Long): Boolean {
        if (progress == null) return true
        return progress.nextReviewAtMillis <= nowMillis
    }

    /**
     * Evalúa respuestas numéricas admitiendo coma decimal, fracciones (ej. "3/4") y texto equivalente.
     */
    fun evaluateNumericAnswer(rawInput: String, payload: QuestionPayload.NumericInput): Boolean {
        val cleaned = rawInput.trim().replace(",", ".").replace(" ", "")
        if (cleaned.isEmpty()) return false

        val normalizedInput = normalizeText(rawInput)
        if (payload.acceptedTextVariants.any { normalizeText(it) == normalizedInput }) {
            return true
        }

        val stripped = cleaned
            .removeSuffix("%")
            .removeSuffix(payload.unit.replace(" ", ""))

        val parsedValue = parseNumericOrFraction(stripped) ?: return false
        return abs(parsedValue - payload.expectedValue) <= payload.tolerance
    }

    private fun parseNumericOrFraction(expr: String): Double? {
        if (expr.contains("/")) {
            val parts = expr.split("/")
            if (parts.size == 2) {
                val num = parts[0].toDoubleOrNull()
                val den = parts[1].toDoubleOrNull()
                if (num != null && den != null && den != 0.0) {
                    return num / den
                }
            }
            return null
        }
        return expr.toDoubleOrNull()
    }

    data class FeynmanEvaluation(
        val matchedKeywords: List<String>,
        val missingKeywords: List<String>,
        val coveragePercent: Int,
        val feedback: String
    )

    fun evaluateFeynman(explanation: String, expectedKeywords: List<String>): FeynmanEvaluation {
        val normalized = normalizeText(explanation)
        val matched = mutableListOf<String>()
        val missing = mutableListOf<String>()

        for (keyword in expectedKeywords) {
            val normKey = normalizeText(keyword)
            if (normKey.isNotEmpty() && normalized.contains(normKey)) {
                matched.add(keyword)
            } else {
                missing.add(keyword)
            }
        }

        val percent = if (expectedKeywords.isEmpty()) {
            100
        } else {
            ((matched.size.toDouble() / expectedKeywords.size) * 100.0).roundToInt()
        }

        val wordCount = normalized.split(" ").count { it.length > 1 }
        val feedback = when {
            wordCount < 12 -> "Tu explicación es muy breve. Intenta desarrollarla como si se la enseñaras a alguien que nunca vio este tema."
            percent >= 80 -> "Excelente claridad: cubriste los conceptos medulares con tus propias palabras."
            percent >= 50 -> "Buen avance. Revisa los conceptos faltantes para cerrar huecos en tu explicación."
            else -> "Detectamos vacíos clave. Relee la intuición de la lección y vuelve a redactarlo sin mirar."
        }

        return FeynmanEvaluation(
            matchedKeywords = matched,
            missingKeywords = missing,
            coveragePercent = percent,
            feedback = feedback
        )
    }

    fun isCompetenceIllusion(isCorrect: Boolean, confidence: ConfidenceLevel): Boolean {
        return !isCorrect && confidence == ConfidenceLevel.SEGURO
    }

    fun computeUnitMastery(
        unit: StudyUnit,
        snapshot: StudyStateSnapshot,
        nowMillis: Long = System.currentTimeMillis()
    ): UnitMasterySummary {
        val lessonRead = snapshot.readUnitIds.contains(unit.id)
        val feynmanCompleted = snapshot.feynmanEntries.containsKey(unit.id)

        val unitAttempts = snapshot.attempts.filter { it.unitId == unit.id }
        val latestByQuestion = unitAttempts
            .groupBy { it.questionId }
            .mapValues { (_, list) -> list.maxBy { it.timestampMillis } }

        val attemptedCount = latestByQuestion.size
        val correctCount = latestByQuestion.values.count { it.isCorrect }
        val accuracy = if (attemptedCount == 0) 0 else ((correctCount.toDouble() / attemptedCount) * 100.0).roundToInt()

        val illusions = unitAttempts.count { isCompetenceIllusion(it.isCorrect, it.confidence) }

        val cardProgressList = unit.flashcards.mapNotNull { snapshot.flashcardProgress[it.id] }
        val cardsReviewed = cardProgressList.size
        val dueCards = unit.flashcards.count { card ->
            val progress = snapshot.flashcardProgress[card.id]
            progress == null || isDue(progress, nowMillis)
        }
        val avgRetention = if (unit.flashcards.isEmpty()) 0.0 else {
            unit.flashcards.map { card ->
                estimateRetentionPercent(snapshot.flashcardProgress[card.id], nowMillis)
            }.average()
        }

        // Ponderación holística de dominio (0..100):
        // 15% lectura comprensiva + 45% precisión práctica + 25% retención espaciada + 15% reto Feynman
        val practiceScore = if (unit.questions.isEmpty()) 0.0 else {
            (correctCount.toDouble() / unit.questions.size) * 100.0
        }
        val readScore = if (lessonRead) 100.0 else 0.0
        val feynmanScore = if (feynmanCompleted) 100.0 else 0.0

        val mastery = (
            readScore * 0.15 +
                practiceScore * 0.45 +
                avgRetention * 0.25 +
                feynmanScore * 0.15
            ).roundToInt().coerceIn(0, 100)

        return UnitMasterySummary(
            unitId = unit.id,
            subjectId = unit.subjectId,
            lessonRead = lessonRead,
            feynmanCompleted = feynmanCompleted,
            accuracyPercent = accuracy,
            attemptedQuestions = attemptedCount,
            totalQuestions = unit.questions.size,
            cardsReviewed = cardsReviewed,
            totalCards = unit.flashcards.size,
            dueCards = dueCards,
            masteryScore = mastery,
            illusionsCount = illusions
        )
    }

    fun computeSubjectMastery(
        subjectId: SubjectId,
        units: List<StudyUnit>,
        snapshot: StudyStateSnapshot,
        nowMillis: Long = System.currentTimeMillis()
    ): SubjectMasterySummary {
        val subjectUnits = units.filter { it.subjectId == subjectId }
        val summaries = subjectUnits.map { computeUnitMastery(it, snapshot, nowMillis) }
        val avgMastery = if (summaries.isEmpty()) 0 else summaries.map { it.masteryScore }.average().roundToInt()
        val unitsMastered = summaries.count { it.masteryScore >= 75 }
        val dueCards = summaries.sumOf { it.dueCards }
        val unresolvedErrors = snapshot.errorNotebook.count { it.subjectId == subjectId && !it.resolved }
        val illusions = summaries.sumOf { it.illusionsCount }

        return SubjectMasterySummary(
            subjectId = subjectId,
            masteryScore = avgMastery,
            unitsMastered = unitsMastered,
            totalUnits = subjectUnits.size,
            dueCards = dueCards,
            unresolvedErrors = unresolvedErrors,
            illusionsCount = illusions
        )
    }

    fun normalizeText(input: String): String {
        val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
        return decomposed
            .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
