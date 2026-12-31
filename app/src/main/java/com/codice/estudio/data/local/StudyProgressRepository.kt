package com.codice.estudio.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.ErrorCategory
import com.codice.estudio.domain.model.ErrorNotebookItem
import com.codice.estudio.domain.model.FeynmanEntry
import com.codice.estudio.domain.model.FlashcardProgress
import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.QuestionAttempt
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudySessionLog
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.domain.model.UserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StudyProgressRepository(context: Context) {

    private val dbHelper = CodiceDatabaseHelper(context.applicationContext)
    private val _state = MutableStateFlow(loadSnapshotSync())
    val state: StateFlow<StudyStateSnapshot> = _state.asStateFlow()

    private fun refresh() {
        _state.value = loadSnapshotSync()
    }

    suspend fun markUnitRead(unitId: String) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("unit_id", unitId)
            put("read_at", System.currentTimeMillis())
        }
        db.insertWithOnConflict("unit_reads", null, values, SQLiteDatabase.CONFLICT_REPLACE)
        refresh()
    }

    suspend fun recordFlashcardReview(card: StudyFlashcard, rating: ReviewRating) = withContext(Dispatchers.IO) {
        val current = _state.value.flashcardProgress[card.id]
        val updated = SpacedRepetitionEngine.scheduleReview(current, card, rating)
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("card_id", updated.cardId)
            put("unit_id", updated.unitId)
            put("subject_id", updated.subjectId.name)
            put("repetitions", updated.repetitions)
            put("interval_days", updated.intervalDays)
            put("ease_factor", updated.easeFactor)
            put("lapses", updated.lapses)
            put("next_review_at", updated.nextReviewAtMillis)
            put("last_reviewed_at", updated.lastReviewedAtMillis)
        }
        db.insertWithOnConflict("flashcard_progress", null, values, SQLiteDatabase.CONFLICT_REPLACE)
        refresh()
    }

    suspend fun recordQuestionAttempt(
        question: PracticeQuestion,
        isCorrect: Boolean,
        confidence: ConfidenceLevel,
        hintsUsed: Int
    ) = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        val db = dbHelper.writableDatabase

        val attemptValues = ContentValues().apply {
            put("question_id", question.id)
            put("unit_id", question.unitId)
            put("subject_id", question.subjectId.name)
            put("is_correct", if (isCorrect) 1 else 0)
            put("confidence", confidence.name)
            put("hints_used", hintsUsed)
            put("error_category", question.errorCategory.name)
            put("timestamp_millis", now)
        }
        db.insert("question_attempts", null, attemptValues)

        val existingError = _state.value.errorNotebook.find { it.questionId == question.id }
        if (!isCorrect) {
            val isIllusion = SpacedRepetitionEngine.isCompetenceIllusion(false, confidence)
            val errValues = ContentValues().apply {
                put("question_id", question.id)
                put("unit_id", question.unitId)
                put("subject_id", question.subjectId.name)
                put("error_category", question.errorCategory.name)
                put("mistake_count", (existingError?.mistakeCount ?: 0) + 1)
                put("illusion_count", (existingError?.illusionCount ?: 0) + if (isIllusion) 1 else 0)
                put("last_mistake_at", now)
                put("user_note", existingError?.userDiagnosisNote ?: "")
                put("resolved", 0)
            }
            db.insertWithOnConflict("error_notebook", null, errValues, SQLiteDatabase.CONFLICT_REPLACE)
        } else if (existingError != null && !existingError.resolved && hintsUsed == 0) {
            val resolveValues = ContentValues().apply {
                put("resolved", 1)
            }
            db.update("error_notebook", resolveValues, "question_id = ?", arrayOf(question.id))
        }

        refresh()
    }

    suspend fun updateErrorNote(questionId: String, note: String, resolved: Boolean) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("user_note", note.trim())
            put("resolved", if (resolved) 1 else 0)
        }
        db.update("error_notebook", values, "question_id = ?", arrayOf(questionId))
        refresh()
    }

    suspend fun saveFeynmanEntry(
        unitId: String,
        explanationText: String,
        matchedKeywords: Int,
        totalKeywords: Int,
        selfRating: Int
    ) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("unit_id", unitId)
            put("explanation_text", explanationText.trim())
            put("matched_keywords", matchedKeywords)
            put("total_keywords", totalKeywords)
            put("self_rating", selfRating)
            put("updated_at", System.currentTimeMillis())
        }
        db.insertWithOnConflict("feynman_notes", null, values, SQLiteDatabase.CONFLICT_REPLACE)
        refresh()
    }

    suspend fun logStudySession(subjectId: SubjectId?, minutes: Int, mode: String) = withContext(Dispatchers.IO) {
        if (minutes <= 0) return@withContext
        val now = System.currentTimeMillis()
        val dateKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(now))
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            if (subjectId != null) put("subject_id", subjectId.name) else putNull("subject_id")
            put("minutes", minutes)
            put("mode", mode)
            put("date_key", dateKey)
            put("timestamp_millis", now)
        }
        db.insert("study_sessions", null, values)
        refresh()
    }

    suspend fun updatePreferences(transform: (UserPreferences) -> UserPreferences) = withContext(Dispatchers.IO) {
        val updated = transform(_state.value.preferences)
        val db = dbHelper.writableDatabase
        val pairs = mapOf(
            "dark_theme" to updated.darkTheme.toString(),
            "daily_goal_minutes" to updated.dailyGoalMinutes.toString(),
            "focus_minutes" to updated.focusMinutes.toString(),
            "break_minutes" to updated.breakMinutes.toString(),
            "student_name" to updated.studentName
        )
        for ((k, v) in pairs) {
            val cv = ContentValues().apply {
                put("pref_key", k)
                put("pref_value", v)
            }
            db.insertWithOnConflict("app_prefs", null, cv, SQLiteDatabase.CONFLICT_REPLACE)
        }
        refresh()
    }

    private fun loadSnapshotSync(): StudyStateSnapshot {
        val db = dbHelper.readableDatabase

        val flashcards = mutableMapOf<String, FlashcardProgress>()
        db.rawQuery("SELECT * FROM flashcard_progress", null).use { c ->
            while (c.moveToNext()) {
                val subject = runCatching { SubjectId.valueOf(c.getString(2)) }.getOrNull() ?: continue
                val fp = FlashcardProgress(
                    cardId = c.getString(0),
                    unitId = c.getString(1),
                    subjectId = subject,
                    repetitions = c.getInt(3),
                    intervalDays = c.getDouble(4),
                    easeFactor = c.getDouble(5),
                    lapses = c.getInt(6),
                    nextReviewAtMillis = c.getLong(7),
                    lastReviewedAtMillis = c.getLong(8)
                )
                flashcards[fp.cardId] = fp
            }
        }

        val attempts = mutableListOf<QuestionAttempt>()
        db.rawQuery("SELECT * FROM question_attempts ORDER BY timestamp_millis DESC LIMIT 600", null).use { c ->
            while (c.moveToNext()) {
                val subject = runCatching { SubjectId.valueOf(c.getString(3)) }.getOrNull() ?: continue
                val conf = runCatching { ConfidenceLevel.valueOf(c.getString(5)) }.getOrDefault(ConfidenceLevel.DUDOSO)
                val cat = runCatching { ErrorCategory.valueOf(c.getString(7)) }.getOrDefault(ErrorCategory.CONCEPTUAL)
                attempts.add(
                    QuestionAttempt(
                        id = c.getLong(0),
                        questionId = c.getString(1),
                        unitId = c.getString(2),
                        subjectId = subject,
                        isCorrect = c.getInt(4) == 1,
                        confidence = conf,
                        hintsUsed = c.getInt(6),
                        errorCategory = cat,
                        timestampMillis = c.getLong(8)
                    )
                )
            }
        }

        val errors = mutableListOf<ErrorNotebookItem>()
        db.rawQuery("SELECT * FROM error_notebook ORDER BY resolved ASC, illusion_count DESC, last_mistake_at DESC", null).use { c ->
            while (c.moveToNext()) {
                val subject = runCatching { SubjectId.valueOf(c.getString(2)) }.getOrNull() ?: continue
                val cat = runCatching { ErrorCategory.valueOf(c.getString(3)) }.getOrDefault(ErrorCategory.CONCEPTUAL)
                errors.add(
                    ErrorNotebookItem(
                        questionId = c.getString(0),
                        unitId = c.getString(1),
                        subjectId = subject,
                        errorCategory = cat,
                        mistakeCount = c.getInt(4),
                        illusionCount = c.getInt(5),
                        lastMistakeAtMillis = c.getLong(6),
                        userDiagnosisNote = c.getString(7),
                        resolved = c.getInt(8) == 1
                    )
                )
            }
        }

        val feynmanMap = mutableMapOf<String, FeynmanEntry>()
        db.rawQuery("SELECT * FROM feynman_notes", null).use { c ->
            while (c.moveToNext()) {
                val entry = FeynmanEntry(
                    unitId = c.getString(0),
                    explanationText = c.getString(1),
                    matchedKeywordsCount = c.getInt(2),
                    totalKeywordsCount = c.getInt(3),
                    selfRating = c.getInt(4),
                    updatedAtMillis = c.getLong(5)
                )
                feynmanMap[entry.unitId] = entry
            }
        }

        val reads = mutableSetOf<String>()
        db.rawQuery("SELECT unit_id FROM unit_reads", null).use { c ->
            while (c.moveToNext()) {
                reads.add(c.getString(0))
            }
        }

        val sessions = mutableListOf<StudySessionLog>()
        db.rawQuery("SELECT * FROM study_sessions ORDER BY timestamp_millis DESC LIMIT 200", null).use { c ->
            while (c.moveToNext()) {
                val subjStr = if (c.isNull(1)) null else c.getString(1)
                val subject = subjStr?.let { runCatching { SubjectId.valueOf(it) }.getOrNull() }
                sessions.add(
                    StudySessionLog(
                        id = c.getLong(0),
                        subjectId = subject,
                        minutes = c.getInt(2),
                        mode = c.getString(3),
                        dateKey = c.getString(4),
                        timestampMillis = c.getLong(5)
                    )
                )
            }
        }

        val prefMap = mutableMapOf<String, String>()
        db.rawQuery("SELECT pref_key, pref_value FROM app_prefs", null).use { c ->
            while (c.moveToNext()) {
                prefMap[c.getString(0)] = c.getString(1)
            }
        }
        val prefs = UserPreferences(
            darkTheme = prefMap["dark_theme"]?.toBooleanStrictOrNull() ?: false,
            dailyGoalMinutes = prefMap["daily_goal_minutes"]?.toIntOrNull() ?: 25,
            focusMinutes = prefMap["focus_minutes"]?.toIntOrNull() ?: 25,
            breakMinutes = prefMap["break_minutes"]?.toIntOrNull() ?: 5,
            studentName = prefMap["student_name"]?.takeIf { it.isNotBlank() } ?: "Estudiante"
        )

        return StudyStateSnapshot(
            flashcardProgress = flashcards,
            attempts = attempts,
            errorNotebook = errors,
            feynmanEntries = feynmanMap,
            readUnitIds = reads,
            sessions = sessions,
            preferences = prefs
        )
    }
}
