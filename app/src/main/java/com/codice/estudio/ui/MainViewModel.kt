package com.codice.estudio.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.data.local.StudyProgressRepository
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudyStateSnapshot
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.domain.model.SubjectMasterySummary
import com.codice.estudio.domain.model.UnitMasterySummary
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class DashboardMetrics(
    val overallMastery: Int,
    val dueFlashcardsCount: Int,
    val unresolvedErrorsCount: Int,
    val competenceIllusionsCount: Int,
    val minutesToday: Int,
    val dailyGoalMinutes: Int,
    val streakDays: Int,
    val subjectSummaries: List<SubjectMasterySummary>,
    val recommendedUnitId: String
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyProgressRepository(application)

    val snapshot: StateFlow<StudyStateSnapshot> = repository.state

    val dashboard: StateFlow<DashboardMetrics> = repository.state
        .map { snap -> buildDashboard(snap) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = buildDashboard(repository.state.value)
        )

    fun unitMastery(unitId: String, snap: StudyStateSnapshot): UnitMasterySummary? {
        val unit = CurriculumCatalog.unitById(unitId) ?: return null
        return SpacedRepetitionEngine.computeUnitMastery(unit, snap)
    }

    fun dueFlashcards(subjectFilter: SubjectId?, snap: StudyStateSnapshot): List<StudyFlashcard> {
        val now = System.currentTimeMillis()
        return CurriculumCatalog.flashcardsForSubject(subjectFilter).filter { card ->
            val progress = snap.flashcardProgress[card.id]
            progress == null || SpacedRepetitionEngine.isDue(progress, now)
        }.sortedBy { card ->
            val p = snap.flashcardProgress[card.id]
            when {
                p == null -> 1L
                p.lapses > 0 -> 0L
                else -> p.nextReviewAtMillis
            }
        }
    }

    fun markUnitRead(unitId: String) {
        viewModelScope.launch { repository.markUnitRead(unitId) }
    }

    fun recordFlashcardReview(card: StudyFlashcard, rating: ReviewRating) {
        viewModelScope.launch { repository.recordFlashcardReview(card, rating) }
    }

    fun recordQuestionAttempt(
        question: PracticeQuestion,
        isCorrect: Boolean,
        confidence: ConfidenceLevel,
        hintsUsed: Int
    ) {
        viewModelScope.launch {
            repository.recordQuestionAttempt(question, isCorrect, confidence, hintsUsed)
        }
    }

    fun updateErrorNote(questionId: String, note: String, resolved: Boolean) {
        viewModelScope.launch { repository.updateErrorNote(questionId, note, resolved) }
    }

    fun saveFeynman(
        unitId: String,
        explanationText: String,
        matchedKeywords: Int,
        totalKeywords: Int,
        selfRating: Int
    ) {
        viewModelScope.launch {
            repository.saveFeynmanEntry(unitId, explanationText, matchedKeywords, totalKeywords, selfRating)
        }
    }

    fun logStudyMinutes(subjectId: SubjectId?, minutes: Int, mode: String) {
        viewModelScope.launch { repository.logStudySession(subjectId, minutes, mode) }
    }

    fun toggleDarkTheme() {
        viewModelScope.launch {
            repository.updatePreferences { it.copy(darkTheme = !it.darkTheme) }
        }
    }

    fun updateDailyGoal(minutes: Int) {
        viewModelScope.launch {
            repository.updatePreferences { it.copy(dailyGoalMinutes = minutes.coerceIn(10, 120)) }
        }
    }

    private fun buildDashboard(snap: StudyStateSnapshot): DashboardMetrics {
        val now = System.currentTimeMillis()
        val summaries = SubjectId.entries.map { subject ->
            SpacedRepetitionEngine.computeSubjectMastery(subject, CurriculumCatalog.allUnits, snap, now)
        }
        val overall = if (summaries.isEmpty()) 0 else summaries.map { it.masteryScore }.average().toInt()
        val dueTotal = summaries.sumOf { it.dueCards }
        val unresolvedErrors = snap.errorNotebook.count { !it.resolved }
        val illusions = snap.errorNotebook.filter { !it.resolved }.sumOf { it.illusionCount }

        val dateFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val todayKey = dateFmt.format(Date(now))
        val minutesToday = snap.sessions.filter { it.dateKey == todayKey }.sumOf { it.minutes }

        val uniqueDates = snap.sessions.map { it.dateKey }.toSet()
        val streak = computeStreak(uniqueDates, dateFmt, now)

        val recommended = CurriculumCatalog.allUnits
            .map { u -> u.id to SpacedRepetitionEngine.computeUnitMastery(u, snap, now) }
            .sortedWith(compareBy<Pair<String, UnitMasterySummary>>({ it.second.masteryScore >= 75 }, { it.second.masteryScore }))
            .firstOrNull()?.first ?: CurriculumCatalog.allUnits.first().id

        return DashboardMetrics(
            overallMastery = overall,
            dueFlashcardsCount = dueTotal,
            unresolvedErrorsCount = unresolvedErrors,
            competenceIllusionsCount = illusions,
            minutesToday = minutesToday,
            dailyGoalMinutes = snap.preferences.dailyGoalMinutes,
            streakDays = streak,
            subjectSummaries = summaries,
            recommendedUnitId = recommended
        )
    }

    private fun computeStreak(activeDates: Set<String>, fmt: SimpleDateFormat, nowMillis: Long): Int {
        if (activeDates.isEmpty()) return 0
        val cal = Calendar.getInstance().apply { timeInMillis = nowMillis }
        var streak = 0
        // Si hoy aún no hay registro, verificamos desde ayer para no romper la racha hasta terminar el día
        if (!activeDates.contains(fmt.format(cal.time))) {
            cal.add(Calendar.DAY_OF_YEAR, -1)
        }
        while (activeDates.contains(fmt.format(cal.time))) {
            streak++
            cal.add(Calendar.DAY_OF_YEAR, -1)
        }
        return streak
    }
}
