package com.codice.estudio.ui.labs

import kotlin.math.roundToInt

enum class ElementCategory(val label: String, val colorHex: Long) {
    NONMETAL("No metal", 0xFF1B7A5C),
    NOBLE_GAS("Gas noble", 0xFF6B4C9A),
    ALKALI("Alcalino", 0xFFB85D19),
    ALKALINE_EARTH("Alcalinotérreo", 0xFFC48B1E),
    METALLOID("Metaloide", 0xFF1E6F7E),
    HALOGEN("Halógeno", 0xFF9E2A3B),
    TRANSITION("Metal transición", 0xFF2B4C7E),
    POST_TRANSITION("Otro metal", 0xFF566B7A)
}

data class ChemicalElement(
    val number: Int,
    val symbol: String,
    val name: String,
    val atomicMass: Double,
    val group: Int,
    val period: Int,
    val category: ElementCategory,
    val electronegativity: Double?,
    val shells: List<Int>,
    val oxidationStates: String,
    val keyFact: String
)

data class FormulaBreakdown(
    val formula: String,
    val totalMolarMass: Double,
    val elements: List<ElementContribution>
)

data class ElementContribution(
    val element: ChemicalElement,
    val count: Int,
    val subtotalMass: Double,
    val massPercent: Double
)

object ChemistryFormulaEngine {

    val elements: List<ChemicalElement> = listOf(
        ChemicalElement(1, "H", "Hidrógeno", 1.008, 1, 1, ElementCategory.NONMETAL, 2.20, listOf(1), "+1, -1", "Elemento más abundante del universo y combustible estelar."),
        ChemicalElement(2, "He", "Helio", 4.003, 18, 1, ElementCategory.NOBLE_GAS, null, listOf(2), "0", "Gas noble inerte con capa K completa (dueto estable)."),
        ChemicalElement(3, "Li", "Litio", 6.94, 1, 2, ElementCategory.ALKALI, 0.98, listOf(2, 1), "+1", "Metal más ligero; clave en baterías recargables modernas."),
        ChemicalElement(4, "Be", "Berilio", 9.012, 2, 2, ElementCategory.ALKALINE_EARTH, 1.57, listOf(2, 2), "+2", "Metal alcalinotérreo rígido y transparente a rayos X."),
        ChemicalElement(5, "B", "Boro", 10.81, 13, 2, ElementCategory.METALLOID, 2.04, listOf(2, 3), "+3", "Metaloide usado en vidrios borosilicato de laboratorio."),
        ChemicalElement(6, "C", "Carbono", 12.011, 14, 2, ElementCategory.NONMETAL, 2.55, listOf(2, 4), "-4 a +4", "Tetravalente: forma la columna vertebral de toda la química orgánica."),
        ChemicalElement(7, "N", "Nitrógeno", 14.007, 15, 2, ElementCategory.NONMETAL, 3.04, listOf(2, 5), "-3, +3, +5", "Compone el 78% del aire y es esencial en proteínas y ADN."),
        ChemicalElement(8, "O", "Oxígeno", 15.999, 16, 2, ElementCategory.NONMETAL, 3.44, listOf(2, 6), "-2", "Vital para la respiración celular y la capa de ozono (O₃)."),
        ChemicalElement(9, "F", "Flúor", 18.998, 17, 2, ElementCategory.HALOGEN, 3.98, listOf(2, 7), "-1", "El elemento más electronegativo y reactivo de toda la tabla."),
        ChemicalElement(10, "Ne", "Neón", 20.18, 18, 2, ElementCategory.NOBLE_GAS, null, listOf(2, 8), "0", "Gas noble de octeto completo; emite luz rojo-naranja en tubos."),
        ChemicalElement(11, "Na", "Sodio", 22.99, 1, 3, ElementCategory.ALKALI, 0.93, listOf(2, 8, 1), "+1", "Metal alcalino reactivo con agua; clave en la bomba Na⁺/K⁺."),
        ChemicalElement(12, "Mg", "Magnesio", 24.305, 2, 3, ElementCategory.ALKALINE_EARTH, 1.31, listOf(2, 8, 2), "+2", "Átomo central de la molécula de clorofila en las plantas."),
        ChemicalElement(13, "Al", "Aluminio", 26.982, 13, 3, ElementCategory.POST_TRANSITION, 1.61, listOf(2, 8, 3), "+3", "Metal más abundante en la corteza terrestre, ligero y anticorrosivo."),
        ChemicalElement(14, "Si", "Silicio", 28.085, 14, 3, ElementCategory.METALLOID, 1.90, listOf(2, 8, 4), "+4, -4", "Base de silicatos minerales y de los microchips semiconductores."),
        ChemicalElement(15, "P", "Fósforo", 30.974, 15, 3, ElementCategory.NONMETAL, 2.19, listOf(2, 8, 5), "-3, +3, +5", "Forma los grupos fosfato del ATP y del esqueleto del ADN."),
        ChemicalElement(16, "S", "Azufre", 32.06, 16, 3, ElementCategory.NONMETAL, 2.58, listOf(2, 8, 6), "-2, +4, +6", "Forma puentes disulfuro en proteínas y el ácido sulfúrico."),
        ChemicalElement(17, "Cl", "Cloro", 35.45, 17, 3, ElementCategory.HALOGEN, 3.16, listOf(2, 8, 7), "-1, +1, +3, +5, +7", "Halógeno desinfectante y componente de la sal de mesa (NaCl)."),
        ChemicalElement(18, "Ar", "Argón", 39.948, 18, 3, ElementCategory.NOBLE_GAS, null, listOf(2, 8, 8), "0", "Tercer gas más abundante de la atmósfera terrestre (~0.93%)."),
        ChemicalElement(19, "K", "Potasio", 39.098, 1, 4, ElementCategory.ALKALI, 0.82, listOf(2, 8, 8, 1), "+1", "Electrolito esencial para impulsos nerviosos y contracción cardíaca."),
        ChemicalElement(20, "Ca", "Calcio", 40.078, 2, 4, ElementCategory.ALKALINE_EARTH, 1.00, listOf(2, 8, 8, 2), "+2", "Mineral estructural de huesos, dientes y conchas (CaCO₃)."),
        ChemicalElement(24, "Cr", "Cromo", 51.996, 6, 4, ElementCategory.TRANSITION, 1.66, listOf(2, 8, 13, 1), "+2, +3, +6", "Metal de transición presente en aceros inoxidables."),
        ChemicalElement(25, "Mn", "Manganeso", 54.938, 7, 4, ElementCategory.TRANSITION, 1.55, listOf(2, 8, 13, 2), "+2, +4, +7", "Esencial en aleaciones de acero y en el fotosistema II vegetal."),
        ChemicalElement(26, "Fe", "Hierro", 55.845, 8, 4, ElementCategory.TRANSITION, 1.83, listOf(2, 8, 14, 2), "+2, +3", "Transporta oxígeno en la hemoglobina y compone el núcleo terrestre."),
        ChemicalElement(28, "Ni", "Níquel", 58.693, 10, 4, ElementCategory.TRANSITION, 1.91, listOf(2, 8, 16, 2), "+2, +3", "Presente junto al hierro en el núcleo de la Tierra y catalizadores."),
        ChemicalElement(29, "Cu", "Cobre", 63.546, 11, 4, ElementCategory.TRANSITION, 1.90, listOf(2, 8, 18, 1), "+1, +2", "Excelente conductor eléctrico y térmico usado en todo cableado."),
        ChemicalElement(30, "Zn", "Zinc", 65.38, 12, 4, ElementCategory.TRANSITION, 1.65, listOf(2, 8, 18, 2), "+2", "Protege el acero contra oxidación (galvanizado) y cofactor enzimático."),
        ChemicalElement(35, "Br", "Bromo", 79.904, 17, 4, ElementCategory.HALOGEN, 2.96, listOf(2, 8, 18, 7), "-1, +1, +5", "Único elemento no metálico líquido a temperatura ambiente."),
        ChemicalElement(47, "Ag", "Plata", 107.87, 11, 5, ElementCategory.TRANSITION, 1.93, listOf(2, 8, 18, 18, 1), "+1", "El metal con mayor conductividad eléctrica y térmica conocida."),
        ChemicalElement(53, "I", "Yodo", 126.90, 17, 5, ElementCategory.HALOGEN, 2.66, listOf(2, 8, 18, 18, 7), "-1, +5, +7", "Necesario para las hormonas tiroideas que regulan el metabolismo."),
        ChemicalElement(56, "Ba", "Bario", 137.33, 2, 6, ElementCategory.ALKALINE_EARTH, 0.89, listOf(2, 8, 18, 18, 8, 2), "+2", "El sulfato de bario sirve de contraste en radiografías digestivas."),
        ChemicalElement(79, "Au", "Oro", 196.97, 11, 6, ElementCategory.TRANSITION, 2.54, listOf(2, 8, 18, 32, 18, 1), "+1, +3", "Metal noble extremadamente maleable e inmune a la oxidación común."),
        ChemicalElement(80, "Hg", "Mercurio", 200.59, 12, 6, ElementCategory.TRANSITION, 2.00, listOf(2, 8, 18, 32, 18, 2), "+1, +2", "Único metal líquido a temperatura ambiente (punto de fusión -38.8 °C)."),
        ChemicalElement(82, "Pb", "Plomo", 207.2, 14, 6, ElementCategory.POST_TRANSITION, 2.33, listOf(2, 8, 18, 32, 18, 4), "+2, +4", "Metal muy denso empleado como blindaje contra rayos X y gamma.")
    )

    private val bySymbol: Map<String, ChemicalElement> = elements.associateBy { it.symbol }

    /**
     * Analiza fórmulas químicas con paréntesis anidados, p. ej. H2O, H2SO4, C6H12O6, Ca(OH)2, Al2(SO4)3.
     */
    fun parseFormula(rawFormula: String): Result<FormulaBreakdown> {
        val cleaned = rawFormula.trim().replace(" ", "")
        if (cleaned.isEmpty()) {
            return Result.failure(IllegalArgumentException("Ingresa una fórmula química (ej. H2O, H2SO4)."))
        }

        val stack = ArrayDeque<MutableMap<String, Int>>()
        stack.addLast(mutableMapOf())

        var i = 0
        while (i < cleaned.length) {
            val ch = cleaned[i]
            when {
                ch == '(' -> {
                    stack.addLast(mutableMapOf())
                    i++
                }

                ch == ')' -> {
                    if (stack.size <= 1) {
                        return Result.failure(IllegalArgumentException("Paréntesis de cierre sin apertura."))
                    }
                    i++
                    val multStart = i
                    while (i < cleaned.length && cleaned[i].isDigit()) i++
                    val multiplier = if (i > multStart) cleaned.substring(multStart, i).toInt() else 1
                    val group = stack.removeLast()
                    val parent = stack.last()
                    for ((sym, cnt) in group) {
                        parent[sym] = (parent[sym] ?: 0) + cnt * multiplier
                    }
                }

                ch.isUpperCase() -> {
                    val symStart = i
                    i++
                    while (i < cleaned.length && cleaned[i].isLowerCase()) i++
                    val symbol = cleaned.substring(symStart, i)
                    if (!bySymbol.containsKey(symbol)) {
                        return Result.failure(IllegalArgumentException("Elemento '$symbol' no encontrado en la tabla cargada."))
                    }
                    val countStart = i
                    while (i < cleaned.length && cleaned[i].isDigit()) i++
                    val count = if (i > countStart) cleaned.substring(countStart, i).toInt() else 1
                    val current = stack.last()
                    current[symbol] = (current[symbol] ?: 0) + count
                }

                else -> {
                    return Result.failure(IllegalArgumentException("Carácter inválido '$ch' en la fórmula."))
                }
            }
        }

        if (stack.size != 1) {
            return Result.failure(IllegalArgumentException("Falta cerrar un paréntesis en la fórmula."))
        }

        val counts = stack.last()
        if (counts.isEmpty()) {
            return Result.failure(IllegalArgumentException("No se detectaron elementos químicos."))
        }

        val totalMass = counts.entries.sumOf { (sym, cnt) ->
            (bySymbol[sym]?.atomicMass ?: 0.0) * cnt
        }

        val contributions = counts.entries.map { (sym, cnt) ->
            val el = bySymbol.getValue(sym)
            val subtotal = el.atomicMass * cnt
            val pct = if (totalMass > 0.0) (subtotal / totalMass) * 100.0 else 0.0
            ElementContribution(
                element = el,
                count = cnt,
                subtotalMass = (subtotal * 100.0).roundToInt() / 100.0,
                massPercent = (pct * 10.0).roundToInt() / 10.0
            )
        }.sortedByDescending { it.massPercent }

        return Result.success(
            FormulaBreakdown(
                formula = cleaned,
                totalMolarMass = (totalMass * 100.0).roundToInt() / 100.0,
                elements = contributions
            )
        )
    }
}
