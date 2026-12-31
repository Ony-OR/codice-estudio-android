package com.codice.estudio

import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.domain.engine.SpacedRepetitionEngine
import com.codice.estudio.domain.model.ConfidenceLevel
import com.codice.estudio.domain.model.QuestionPayload
import com.codice.estudio.domain.model.ReviewRating
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.labs.ChemistryFormulaEngine
import com.codice.estudio.ui.labs.LanguageMetricEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CodiceEnginesTest {

    @Test
    fun curriculumIntegrity_allSevenSubjectsAndValidLinks() {
        assertEquals(28, CurriculumCatalog.allUnits.size)
        assertEquals(84, CurriculumCatalog.allFlashcards.size)
        assertEquals(112, CurriculumCatalog.allQuestions.size)

        // Cada materia debe tener exactamente 4 unidades progresivas
        for (subject in SubjectId.entries) {
            val units = CurriculumCatalog.unitsForSubject(subject)
            assertEquals("Materia ${subject.name} debe tener 4 unidades", 4, units.size)
        }

        // Todos los IDs deben ser únicos
        assertEquals(CurriculumCatalog.allUnits.size, CurriculumCatalog.allUnits.map { it.id }.toSet().size)
        assertEquals(CurriculumCatalog.allFlashcards.size, CurriculumCatalog.allFlashcards.map { it.id }.toSet().size)
        assertEquals(CurriculumCatalog.allQuestions.size, CurriculumCatalog.allQuestions.map { it.id }.toSet().size)

        // Todas las conexiones interdisciplinarias deben apuntar a unidades válidas
        for (unit in CurriculumCatalog.allUnits) {
            assertTrue(unit.sections.isNotEmpty())
            assertTrue(unit.workedExample.steps.isNotEmpty())
            assertTrue(unit.commonMistakes.isNotEmpty())
            assertTrue(unit.feynman.expectedKeywords.isNotEmpty())
            for (link in unit.connections) {
                assertNotNull("Enlace roto en ${unit.id} -> ${link.targetUnitId}", CurriculumCatalog.unitById(link.targetUnitId))
            }
            for (q in unit.questions) {
                when (val payload = q.payload) {
                    is QuestionPayload.MultipleChoice -> {
                        assertTrue("Índice fuera de rango en ${q.id}", payload.correctIndex in payload.options.indices)
                        assertEquals("Distractores desalineados en ${q.id}", payload.options.size, payload.distractorExplanations.size)
                    }
                    is QuestionPayload.OrderSteps -> {
                        assertTrue("Se requieren al menos 3 pasos en ${q.id}", payload.correctOrder.size >= 3)
                    }
                    is QuestionPayload.NumericInput -> {
                        assertTrue(payload.tolerance >= 0.0)
                    }
                }
            }
        }
    }

    @Test
    fun spacedRepetition_intervalsGrowOnGoodAndResetOnAgain() {
        val card = CurriculumCatalog.allFlashcards.first()
        val now = 1_700_000_000_000L

        val rep1 = SpacedRepetitionEngine.scheduleReview(null, card, ReviewRating.GOOD, now)
        assertEquals(1, rep1.repetitions)
        assertEquals(1.0, rep1.intervalDays, 0.01)

        val rep2 = SpacedRepetitionEngine.scheduleReview(rep1, card, ReviewRating.GOOD, now)
        assertEquals(2, rep2.repetitions)
        assertEquals(4.0, rep2.intervalDays, 0.01)

        val rep3 = SpacedRepetitionEngine.scheduleReview(rep2, card, ReviewRating.GOOD, now)
        assertEquals(3, rep3.repetitions)
        assertTrue(rep3.intervalDays > 8.0)

        val lapsed = SpacedRepetitionEngine.scheduleReview(rep3, card, ReviewRating.AGAIN, now)
        assertEquals(0, lapsed.repetitions)
        assertEquals(1, lapsed.lapses)
        assertEquals(0.0, lapsed.intervalDays, 0.01)
    }

    @Test
    fun numericAndFeynmanEvaluators_handleFractionsAccentsAndIllusions() {
        val fracPayload = QuestionPayload.NumericInput(expectedValue = 0.8, tolerance = 0.01)
        assertTrue(SpacedRepetitionEngine.evaluateNumericAnswer("4/5", fracPayload))
        assertTrue(SpacedRepetitionEngine.evaluateNumericAnswer("0,8", fracPayload))
        assertFalse(SpacedRepetitionEngine.evaluateNumericAnswer("0.5", fracPayload))

        val feynman = SpacedRepetitionEngine.evaluateFeynman(
            "El discriminante indica cuántas raíces reales tiene la ecuación cuadrática al igualar factores a cero.",
            listOf("discriminante", "raices", "cero", "factor")
        )
        assertEquals(100, feynman.coveragePercent)

        assertTrue(SpacedRepetitionEngine.isCompetenceIllusion(isCorrect = false, confidence = ConfidenceLevel.SEGURO))
        assertFalse(SpacedRepetitionEngine.isCompetenceIllusion(isCorrect = true, confidence = ConfidenceLevel.SEGURO))
        assertFalse(SpacedRepetitionEngine.isCompetenceIllusion(isCorrect = false, confidence = ConfidenceLevel.ADIVINE))
    }

    @Test
    fun chemistryFormulaParser_calculatesComplexFormulasWithParentheses() {
        val water = ChemistryFormulaEngine.parseFormula("H2O").getOrThrow()
        assertEquals(18.02, water.totalMolarMass, 0.05)

        val calciumHydroxide = ChemistryFormulaEngine.parseFormula("Ca(OH)2").getOrThrow()
        assertEquals(74.09, calciumHydroxide.totalMolarMass, 0.1)

        val glucose = ChemistryFormulaEngine.parseFormula("C6H12O6").getOrThrow()
        assertEquals(180.16, glucose.totalMolarMass, 0.2)

        assertTrue(ChemistryFormulaEngine.parseFormula("H2(O").isFailure)
    }

    @Test
    fun languageMetricEngine_measuresClassicSpanishVerses() {
        val sorJuana = LanguageMetricEngine.analyzeVerse("Hombres necios que acusáis")
        assertEquals(8, sorJuana.metricSyllables)
        assertEquals("Octosílabo", sorJuana.verseName)

        val garcilaso = LanguageMetricEngine.analyzeVerse("En tanto que de rosa y de azucena")
        assertEquals(11, garcilaso.metricSyllables)
        assertEquals("Endecasílabo", garcilaso.verseName)

        val becquer = LanguageMetricEngine.analyzeVerse("Volverán las oscuras golondrinas")
        assertEquals(11, becquer.metricSyllables)

        val machado = LanguageMetricEngine.analyzeVerse("Caminante no hay camino")
        assertEquals(8, machado.metricSyllables)
    }
}
