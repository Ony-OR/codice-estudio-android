package com.codice.estudio.domain.model

enum class SubjectId(
    val displayName: String,
    val shortName: String,
    val tagline: String,
    val accentLightHex: Long,
    val accentDarkHex: Long,
    val labTitle: String,
    val labSubtitle: String
) {
    MATH(
        displayName = "Matemáticas",
        shortName = "Mate",
        tagline = "Álgebra, funciones, geometría y razonamiento cuantitativo",
        accentLightHex = 0xFF2B4C7E,
        accentDarkHex = 0xFF7CB0FF,
        labTitle = "Graficador de Funciones",
        labSubtitle = "Explora parábolas, senoides, raíces y derivadas en tiempo real"
    ),
    PHYSICS(
        displayName = "Física",
        shortName = "Física",
        tagline = "Movimiento, fuerzas, energía, ondas y electricidad",
        accentLightHex = 0xFFB85D19,
        accentDarkHex = 0xFFFFAB66,
        labTitle = "Simulador de Tiro Parabólico",
        labSubtitle = "Cinemática animada con ángulo, velocidad y gravedad planetaria"
    ),
    CHEMISTRY(
        displayName = "Química",
        shortName = "Química",
        tagline = "Materia, átomos, enlaces, estequiometría y pH",
        accentLightHex = 0xFF1B7A5C,
        accentDarkHex = 0xFF5CE0B3,
        labTitle = "Tabla Periódica y Masa Molar",
        labSubtitle = "Modelo de Bohr interactivo y calculador de fórmulas químicas"
    ),
    BIOLOGY(
        displayName = "Biología",
        shortName = "Biología",
        tagline = "Célula, metabolismo, genética molecular y ecosistemas",
        accentLightHex = 0xFF3D7A2F,
        accentDarkHex = 0xFF8BE075,
        labTitle = "Célula y Cuadro de Punnett",
        labSubtitle = "Organelos interactivos y simulador de herencia mendeliana"
    ),
    LANGUAGE(
        displayName = "Lengua y Literatura",
        shortName = "Lengua",
        tagline = "Sintaxis, argumentación, ortografía razonada y retórica",
        accentLightHex = 0xFF9E2A3B,
        accentDarkHex = 0xFFF27E8E,
        labTitle = "Taller de Sintaxis y Métrica",
        labSubtitle = "Analizador de funciones sintácticas y medidor de versos"
    ),
    HISTORY(
        displayName = "Historia",
        shortName = "Historia",
        tagline = "Procesos globales, causalidad histórica y mundo contemporáneo",
        accentLightHex = 0xFF8C6226,
        accentDarkHex = 0xFFE8BD74,
        labTitle = "Línea de Tiempo Comparada",
        labSubtitle = "Sincronía entre Historia Universal e Hispanoamérica"
    ),
    GEOGRAPHY(
        displayName = "Geografía",
        shortName = "Geografía",
        tagline = "Cartografía, climas Köppen, demografía y geopolítica",
        accentLightHex = 0xFF1E6F7E,
        accentDarkHex = 0xFF63D2E3,
        labTitle = "Atlas Climático y Biomas",
        labSubtitle = "Explora latitud, altitud, clima Köppen y pisos térmicos"
    )
}

enum class DifficultyLevel(val label: String, val badgeOrder: Int) {
    FUNDAMENTOS("Fundamentos", 1),
    INTERMEDIO("Intermedio", 2),
    AVANZADO("Avanzado", 3),
    PREUNIVERSITARIO("Preuniversitario", 4)
}

enum class ErrorCategory(val label: String, val advice: String) {
    CONCEPTUAL("Conceptual", "Vuelve a leer la intuición base y explica la idea con el reto Feynman."),
    PROCEDIMIENTO("Procedimiento", "Practica el orden de pasos en el ejemplo resuelto sin mirar."),
    CALCULO("Cálculo / Precisión", "Verifica signos, unidades y despejes antes de confirmar."),
    INTERPRETACION("Lectura / Análisis", "Subraya qué pide exactamente la pregunta y descarta distractores.")
}

data class LessonSection(
    val title: String,
    val body: String,
    val formulaOrKey: String? = null,
    val formulaExplanation: String? = null,
    val highlightNote: String? = null
)

data class WorkedStep(
    val prompt: String,
    val resolution: String,
    val reasoning: String
)

data class WorkedExample(
    val problem: String,
    val steps: List<WorkedStep>,
    val finalAnswer: String
)

data class CommonMistake(
    val trapTitle: String,
    val wrongThinking: String,
    val whyItFails: String,
    val correctApproach: String
)

data class InterdisciplinaryLink(
    val targetSubjectId: SubjectId,
    val targetUnitId: String,
    val connectionTitle: String,
    val explanation: String
)

data class FeynmanPrompt(
    val promptQuestion: String,
    val expectedKeywords: List<String>,
    val rubricChecks: List<String>,
    val modelSummary: String
)

data class StudyFlashcard(
    val id: String,
    val unitId: String,
    val subjectId: SubjectId,
    val front: String,
    val back: String,
    val hint: String,
    val tags: List<String> = emptyList()
)

sealed class QuestionPayload {
    data class MultipleChoice(
        val options: List<String>,
        val correctIndex: Int,
        val distractorExplanations: List<String>
    ) : QuestionPayload()

    data class NumericInput(
        val expectedValue: Double,
        val tolerance: Double = 0.05,
        val unit: String = "",
        val acceptedTextVariants: List<String> = emptyList(),
        val placeholder: String = "Escribe tu resultado numérico"
    ) : QuestionPayload()

    data class OrderSteps(
        val correctOrder: List<String>,
        val instruction: String = "Ordena los pasos del primero al último"
    ) : QuestionPayload()
}

data class PracticeQuestion(
    val id: String,
    val unitId: String,
    val subjectId: SubjectId,
    val difficulty: DifficultyLevel,
    val prompt: String,
    val payload: QuestionPayload,
    val hint1: String,
    val hint2: String,
    val solutionExplanation: String,
    val errorCategory: ErrorCategory
)

data class StudyUnit(
    val id: String,
    val subjectId: SubjectId,
    val order: Int,
    val title: String,
    val subtitle: String,
    val level: DifficultyLevel,
    val estimatedMinutes: Int,
    val bigIdea: String,
    val sections: List<LessonSection>,
    val workedExample: WorkedExample,
    val commonMistakes: List<CommonMistake>,
    val connections: List<InterdisciplinaryLink>,
    val feynman: FeynmanPrompt,
    val flashcards: List<StudyFlashcard>,
    val questions: List<PracticeQuestion>
)
