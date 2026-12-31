package com.codice.estudio.domain.model

enum class ConfidenceLevel(val label: String, val shortLabel: String) {
    ADIVINE("Adiviné", "Baja"),
    DUDOSO("Dudoso", "Media"),
    SEGURO("Seguro", "Alta")
}

enum class ReviewRating(val label: String, val quality: Int) {
    AGAIN("Otra vez", 1),
    HARD("Difícil", 3),
    GOOD("Bien", 4),
    EASY("Fácil", 5)
}

data class FlashcardProgress(
    val cardId: String,
    val unitId: String,
    val subjectId: SubjectId,
    val repetitions: Int = 0,
    val intervalDays: Double = 0.0,
    val easeFactor: Double = 2.5,
    val lapses: Int = 0,
    val nextReviewAtMillis: Long = 0L,
    val lastReviewedAtMillis: Long = 0L
)

data class QuestionAttempt(
    val id: Long = 0L,
    val questionId: String,
    val unitId: String,
    val subjectId: SubjectId,
    val isCorrect: Boolean,
    val confidence: ConfidenceLevel,
    val hintsUsed: Int,
    val errorCategory: ErrorCategory,
    val timestampMillis: Long
)

data class ErrorNotebookItem(
    val questionId: String,
    val unitId: String,
    val subjectId: SubjectId,
    val errorCategory: ErrorCategory,
    val mistakeCount: Int,
    val illusionCount: Int,
    val lastMistakeAtMillis: Long,
    val userDiagnosisNote: String,
    val resolved: Boolean
)

data class FeynmanEntry(
    val unitId: String,
    val explanationText: String,
    val matchedKeywordsCount: Int,
    val totalKeywordsCount: Int,
    val selfRating: Int,
    val updatedAtMillis: Long
)

data class StudySessionLog(
    val id: Long = 0L,
    val subjectId: SubjectId?,
    val minutes: Int,
    val mode: String,
    val dateKey: String,
    val timestampMillis: Long
)

data class UserPreferences(
    val darkTheme: Boolean = false,
    val dailyGoalMinutes: Int = 25,
    val focusMinutes: Int = 25,
    val breakMinutes: Int = 5,
    val studentName: String = "Estudiante"
)

data class UnitMasterySummary(
    val unitId: String,
    val subjectId: SubjectId,
    val lessonRead: Boolean,
    val feynmanCompleted: Boolean,
    val accuracyPercent: Int,
    val attemptedQuestions: Int,
    val totalQuestions: Int,
    val cardsReviewed: Int,
    val totalCards: Int,
    val dueCards: Int,
    val masteryScore: Int,
    val illusionsCount: Int
)

data class SubjectMasterySummary(
    val subjectId: SubjectId,
    val masteryScore: Int,
    val unitsMastered: Int,
    val totalUnits: Int,
    val dueCards: Int,
    val unresolvedErrors: Int,
    val illusionsCount: Int
)

data class StudyStateSnapshot(
    val flashcardProgress: Map<String, FlashcardProgress> = emptyMap(),
    val attempts: List<QuestionAttempt> = emptyList(),
    val errorNotebook: List<ErrorNotebookItem> = emptyList(),
    val feynmanEntries: Map<String, FeynmanEntry> = emptyMap(),
    val readUnitIds: Set<String> = emptySet(),
    val sessions: List<StudySessionLog> = emptyList(),
    val preferences: UserPreferences = UserPreferences()
)
