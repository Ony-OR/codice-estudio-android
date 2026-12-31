package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.PracticeQuestion
import com.codice.estudio.domain.model.StudyFlashcard
import com.codice.estudio.domain.model.StudyUnit
import com.codice.estudio.domain.model.SubjectId

object CurriculumCatalog {

    val allUnits: List<StudyUnit> =
        MathCurriculum.units +
            PhysicsCurriculum.units +
            ChemistryCurriculum.units +
            BiologyCurriculum.units +
            LanguageCurriculum.units +
            HistoryCurriculum.units +
            GeographyCurriculum.units

    private val unitsById: Map<String, StudyUnit> = allUnits.associateBy { it.id }

    val allFlashcards: List<StudyFlashcard> = allUnits.flatMap { it.flashcards }

    val allQuestions: List<PracticeQuestion> = allUnits.flatMap { it.questions }

    private val questionsById: Map<String, PracticeQuestion> = allQuestions.associateBy { it.id }

    fun unitsForSubject(subjectId: SubjectId): List<StudyUnit> =
        allUnits.filter { it.subjectId == subjectId }.sortedBy { it.order }

    fun unitById(unitId: String): StudyUnit? = unitsById[unitId]

    fun questionById(questionId: String): PracticeQuestion? = questionsById[questionId]

    fun flashcardsForSubject(subjectId: SubjectId?): List<StudyFlashcard> =
        if (subjectId == null) allFlashcards else allFlashcards.filter { it.subjectId == subjectId }

    fun buildExamQuestions(
        subjects: Set<SubjectId>,
        count: Int,
        prioritizeQuestionIds: Set<String> = emptySet()
    ): List<PracticeQuestion> {
        val pool = allQuestions.filter { subjects.isEmpty() || it.subjectId in subjects }
        if (pool.isEmpty()) return emptyList()

        val prioritized = pool.filter { it.id in prioritizeQuestionIds }.shuffled()
        val remaining = pool.filter { it.id !in prioritizeQuestionIds }

        // Intercalado equilibrado por materia (interleaving cognitivo)
        val grouped = remaining.groupBy { it.subjectId }.mapValues { it.value.shuffled().toMutableList() }
        val interleaved = mutableListOf<PracticeQuestion>()
        var added = true
        while (added) {
            added = false
            for (subject in SubjectId.entries) {
                val bucket = grouped[subject]
                if (!bucket.isNullOrEmpty()) {
                    interleaved.add(bucket.removeAt(0))
                    added = true
                }
            }
        }

        return (prioritized + interleaved).take(count.coerceIn(1, pool.size))
    }

    fun searchUnits(query: String): List<StudyUnit> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return allUnits
        return allUnits.filter { unit ->
            unit.title.lowercase().contains(q) ||
                unit.subtitle.lowercase().contains(q) ||
                unit.bigIdea.lowercase().contains(q) ||
                unit.subjectId.displayName.lowercase().contains(q) ||
                unit.sections.any { it.title.lowercase().contains(q) || it.body.lowercase().contains(q) }
        }
    }
}
