package com.codice.estudio.ui.labs

data class VerseAnalysis(
    val verse: String,
    val grammaticalSyllables: Int,
    val sinalefaCount: Int,
    val finalWordAccent: String,
    val accentAdjustment: Int,
    val metricSyllables: Int,
    val verseName: String,
    val artType: String
)

data class SyntaxChunk(
    val text: String,
    val correctRole: String,
    val explanation: String
)

data class SyntaxExercise(
    val id: String,
    val sentence: String,
    val chunks: List<SyntaxChunk>
)

object LanguageMetricEngine {

    private val strongVowels = setOf('a', 'e', 'o', 'á', 'é', 'ó')
    private val weakVowels = setOf('i', 'u', 'ü')
    private val accentedWeak = setOf('í', 'ú')
    private val allVowels = strongVowels + weakVowels + accentedWeak

    fun analyzeVerse(rawVerse: String): VerseAnalysis {
        val cleaned = rawVerse
            .trim()
            .replace(Regex("[^\\p{L}\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        if (cleaned.isEmpty()) {
            return VerseAnalysis("", 0, 0, "—", 0, 0, "Sin texto", "—")
        }

        val words = cleaned.split(" ").filter { it.isNotBlank() }
        val wordSyllables = words.map { countWordSyllables(it) }
        val grammatical = wordSyllables.sum()

        var sinalefas = 0
        for (i in 0 until words.size - 1) {
            val left = words[i].lowercase()
            val right = words[i + 1].lowercase()
            val endsVowel = left.last() in allVowels || left == "y"
            val startsVowel = right.first() in allVowels ||
                right == "y" ||
                (right.startsWith("h") && right.length > 1 && right[1] in allVowels)
            if (endsVowel && startsVowel) {
                sinalefas++
            }
        }

        val lastWord = words.last()
        val lastCount = wordSyllables.last()
        val accentType = classifyWordAccent(lastWord, lastCount)
        val adjustment = when (accentType) {
            "Aguda / Monosílabo" -> 1
            "Esdrújula" -> -1
            else -> 0
        }

        val metric = (grammatical - sinalefas + adjustment).coerceAtLeast(1)
        val verseName = when (metric) {
            5 -> "Pentasílabo"
            6 -> "Hexasílabo"
            7 -> "Heptasílabo"
            8 -> "Octosílabo"
            9 -> "Eneasílabo"
            10 -> "Decasílabo"
            11 -> "Endecasílabo"
            12 -> "Dodecasílabo"
            14 -> "Alejandrino"
            else -> "$metric sílabas"
        }
        val artType = if (metric <= 8) "Arte menor (≤ 8)" else "Arte mayor (≥ 9)"

        return VerseAnalysis(
            verse = rawVerse.trim(),
            grammaticalSyllables = grammatical,
            sinalefaCount = sinalefas,
            finalWordAccent = accentType,
            accentAdjustment = adjustment,
            metricSyllables = metric,
            verseName = verseName,
            artType = artType
        )
    }

    internal fun countWordSyllables(word: String): Int {
        val w = word.lowercase().replace("qu", "k").replace("gue", "ge").replace("gui", "gi")
        if (w == "y") return 1
        var syllables = 0
        var i = 0
        while (i < w.length) {
            if (w[i] in allVowels) {
                syllables++
                val v1 = w[i]
                if (i + 1 < w.length && w[i + 1] in allVowels) {
                    val v2 = w[i + 1]
                    val isHiatus = (v1 in strongVowels && v2 in strongVowels) ||
                        (v1 in accentedWeak && v2 in strongVowels) ||
                        (v1 in strongVowels && v2 in accentedWeak)
                    if (!isHiatus) {
                        i++ // diptongo en la misma sílaba
                        if (i + 1 < w.length && w[i + 1] in weakVowels) {
                            i++ // triptongo
                        }
                    }
                }
            }
            i++
        }
        return syllables.coerceAtLeast(1)
    }

    private fun classifyWordAccent(word: String, syllableCount: Int): String {
        val lower = word.lowercase()
        if (syllableCount == 1) return "Aguda / Monosílabo"

        val accentedChars = setOf('á', 'é', 'í', 'ó', 'ú')
        val accentIdx = lower.indexOfFirst { it in accentedChars }
        if (accentIdx >= 0) {
            var nextPos = accentIdx + 1
            // Si una vocal fuerte tónica (á, é, ó) va seguida de vocal débil átona (i, u), forman diptongo en la misma sílaba
            if (lower[accentIdx] in setOf('á', 'é', 'ó') && nextPos < lower.length && lower[nextPos] in weakVowels) {
                nextPos++
            }
            val remaining = if (nextPos < lower.length) lower.substring(nextPos) else ""
            val remainingSyllables = if (remaining.any { it in allVowels }) countWordSyllables(remaining) else 0
            return when (remainingSyllables) {
                0 -> "Aguda / Monosílabo"
                1 -> "Llana (grave)"
                else -> "Esdrújula"
            }
        }

        // Sin tilde: reglas generales del español
        val lastChar = lower.last()
        return if (lastChar in listOf('a', 'e', 'i', 'o', 'u', 'n', 's')) {
            "Llana (grave)"
        } else {
            "Aguda / Monosílabo"
        }
    }

    val syntaxRoles = listOf("Sujeto", "Verbo", "CD", "CI", "CC", "Atributo")

    val syntaxExercises: List<SyntaxExercise> = listOf(
        SyntaxExercise(
            id = "syn_1",
            sentence = "La investigadora presentó el informe al comité ayer.",
            chunks = listOf(
                SyntaxChunk("La investigadora", "Sujeto", "Concuerda en singular con 'presentó'."),
                SyntaxChunk("presentó", "Verbo", "Núcleo verbal conjugado del predicado."),
                SyntaxChunk("el informe", "CD", "Recibe directamente la acción ('lo presentó')."),
                SyntaxChunk("al comité", "CI", "Destinatario de la acción ('le presentó el informe')."),
                SyntaxChunk("ayer", "CC", "Complemento Circunstancial de Tiempo.")
            )
        ),
        SyntaxExercise(
            id = "syn_2",
            sentence = "A los lectores les fascinan las novelas de misterio.",
            chunks = listOf(
                SyntaxChunk("A los lectores", "CI", "Va con preposición 'a' y se duplica en 'les'."),
                SyntaxChunk("fascinan", "Verbo", "Verbo en plural que exige sujeto en plural."),
                SyntaxChunk("las novelas de misterio", "Sujeto", "Concuerda con 'fascinan' ('fascina la novela').")
            )
        ),
        SyntaxExercise(
            id = "syn_3",
            sentence = "El experimento parece decisivo en el laboratorio.",
            chunks = listOf(
                SyntaxChunk("El experimento", "Sujeto", "Concuerda en singular con 'parece'."),
                SyntaxChunk("parece", "Verbo", "Verbo copulativo (ser/estar/parecer)."),
                SyntaxChunk("decisivo", "Atributo", "Cualidad asignada al sujeto tras verbo copulativo ('lo parece')."),
                SyntaxChunk("en el laboratorio", "CC", "Complemento Circunstancial de Lugar.")
            )
        )
    )
}
