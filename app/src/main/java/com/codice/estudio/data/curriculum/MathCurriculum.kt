package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object MathCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "math_1_algebra",
            subjectId = SubjectId.MATH,
            order = 1,
            title = "Álgebra, Factorización y Ecuaciones",
            subtitle = "Ecuaciones lineales, cuadráticas, discriminante y sistemas 2×2",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "El álgebra no consiste en 'mover letras de lado', sino en preservar el equilibrio de una igualdad mientras transformas una expresión compleja en su estructura elemental (factores) para revelar sus soluciones.",
            sections = listOf(
                LessonSection(
                    title = "Identidades notables y factorización estratégica",
                    body = "Factorizar convierte una suma en un producto. Cuando un producto vale cero (A·B = 0), basta que uno de los factores sea cero. Antes de aplicar fórmulas largas, revisa siempre en este orden: factor común, diferencia de cuadrados, trinomio cuadrado perfecto y trinomio de la forma x² + bx + c.",
                    formulaOrKey = "a² - b² = (a - b)(a + b)   |   (a ± b)² = a² ± 2ab + b²",
                    formulaExplanation = "En un binomio al cuadrado siempre aparece el doble producto 2ab; omitirlo destruye la igualdad.",
                    highlightNote = "Truco de examen: comprueba tu factorización sustituyendo x = 2 en la expresión original y en la factorizada; deben dar exactamente lo mismo."
                ),
                LessonSection(
                    title = "Ecuación cuadrática y poder del discriminante",
                    body = "Toda ecuación de segundo grado ax² + bx + c = 0 (con a ≠ 0) se resuelve completando el cuadrado, lo que origina la fórmula general. Antes de calcular raíces, el discriminante Δ te dice cuántas soluciones reales existen.",
                    formulaOrKey = "x = (-b ± √(b² - 4ac)) / (2a)   |   Δ = b² - 4ac",
                    formulaExplanation = "Si Δ > 0 hay 2 raíces reales distintas; si Δ = 0 hay 1 raíz real doble (vértice sobre el eje x); si Δ < 0 no hay raíces reales (son complejas conjugadas).",
                    highlightNote = "Relaciones de Vieta: la suma de raíces es -b/a y su producto es c/a. Sirven para verificar resultados en segundos."
                ),
                LessonSection(
                    title = "Sistemas de ecuaciones 2×2 y su sentido geométrico",
                    body = "Resolver un sistema de dos ecuaciones lineales equivale a encontrar el punto (x, y) donde se cruzan dos rectas. Puedes resolverlo por sustitución, igualación o reducción (eliminación sumando múltiplos de ecuaciones).",
                    formulaOrKey = "Compatible determinado (1 cruce) | Incompatible (paralelas) | Indeterminado (coincidentes)",
                    formulaExplanation = "Si al eliminar una variable llegas a 0 = 5, las rectas son paralelas (sin solución). Si llegas a 0 = 0, son la misma recta (infinitas soluciones)."
                )
            ),
            workedExample = WorkedExample(
                problem = "Resuelve la ecuación cuadrática 2x² - 7x + 3 = 0 y verifica sus raíces con Vieta.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica los coeficientes a, b, c y calcula el discriminante Δ = b² - 4ac.",
                        resolution = "a = 2, b = -7, c = 3  →  Δ = (-7)² - 4(2)(3) = 49 - 24 = 25",
                        reasoning = "Como Δ = 25 > 0 y es cuadrado perfecto, habrá dos raíces reales racionales."
                    ),
                    WorkedStep(
                        prompt = "Aplica la fórmula general x = (-b ± √Δ) / (2a).",
                        resolution = "x = (7 ± √25) / (2·2) = (7 ± 5) / 4",
                        reasoning = "Atención al signo: -b = -(-7) = +7."
                    ),
                    WorkedStep(
                        prompt = "Calcula ambas raíces y comprueba suma (-b/a) y producto (c/a).",
                        resolution = "x₁ = (7 + 5)/4 = 3   |   x₂ = (7 - 5)/4 = 2/4 = 1/2",
                        reasoning = "Comprobación: 3 + 0.5 = 3.5 = 7/2 = -b/a; y 3 · 0.5 = 1.5 = 3/2 = c/a. ¡Correcto!"
                    )
                ),
                finalAnswer = "x₁ = 3  y  x₂ = 0.5 (1/2)"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "El sueño del principiante: (a + b)² = a² + b²",
                    wrongThinking = "Distribuir el exponente sobre una suma como si fuera un producto.",
                    whyItFails = "Con a = 3 y b = 4: (3+4)² = 49, pero 3² + 4² = 25. Faltó 2ab = 24.",
                    correctApproach = "Expande siempre (a + b)(a + b) = a² + 2ab + b²."
                ),
                CommonMistake(
                    trapTitle = "Dividir ambos lados entre x y perder la solución x = 0",
                    wrongThinking = "En x² = 5x, dividir entre x para quedar solo con x = 5.",
                    whyItFails = "No puedes dividir entre x si x podría valer 0; al hacerlo borras una raíz válida.",
                    correctApproach = "Iguala a cero y factoriza: x² - 5x = 0 → x(x - 5) = 0 → x = 0 o x = 5."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_1_cinematica",
                    connectionTitle = "Tiro parabólico y ecuaciones cuadráticas",
                    explanation = "La altura de un proyectil y(t) = y₀ + v₀t - ½gt² es una ecuación cuadrática; sus raíces determinan el instante exacto de impacto."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_3_estequiometria",
                    connectionTitle = "Balanceo algebraico de reacciones",
                    explanation = "Los coeficientes estequiométricos de reacciones complejas forman sistemas de ecuaciones lineales."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica con tus propias palabras qué te dice el discriminante de una ecuación cuadrática y por qué factorizar ayuda a resolver ecuaciones.",
                expectedKeywords = listOf("discriminante", "raices", "cero", "factor", "soluciones", "real"),
                rubricChecks = listOf(
                    "Expliqué qué significa cuando A·B = 0 (propiedad del producto nulo)",
                    "Distinguí los tres casos del discriminante (positivo, cero y negativo)",
                    "Evité solo recitar la fórmula sin explicar qué representa"
                ),
                modelSummary = "Factorizar reescribe una suma igualada a cero como un producto: si el producto es cero, al menos un factor debe anularse, dividiendo un problema difícil en piezas simples. El discriminante (b² - 4ac) mide lo que queda dentro de la raíz cuadrada y predice si habrá dos soluciones reales, una doble o ninguna real."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_math1_1",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    front = "¿Qué indica un discriminante Δ = b² - 4ac igual a 0 en una ecuación cuadrática?",
                    back = "Existe exactamente una raíz real doble (x = -b / 2a). Gráficamente, el vértice de la parábola toca tangencialmente el eje X.",
                    hint = "Piensa en qué pasa con ±√Δ cuando Δ = 0.",
                    tags = listOf("cuadrática", "discriminante")
                ),
                StudyFlashcard(
                    id = "fc_math1_2",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuáles son las fórmulas de Vieta para la suma y el producto de las raíces de ax² + bx + c = 0?",
                    back = "Suma: x₁ + x₂ = -b/a\nProducto: x₁ · x₂ = c/a",
                    hint = "Recuerda dividir toda la ecuación entre a: x² + (b/a)x + (c/a) = 0.",
                    tags = listOf("Vieta", "raíces")
                ),
                StudyFlashcard(
                    id = "fc_math1_3",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    front = "¿Cómo se factoriza una diferencia de cuadrados a² - b² y por qué no aplica a a² + b² en los reales?",
                    back = "a² - b² = (a - b)(a + b). En cambio, a² + b² nunca se anula para reales no nulos, por lo que es irreducible en ℝ.",
                    hint = "Multiplica (a - b)(a + b) y observa qué ocurre con los términos cruzados.",
                    tags = listOf("factorización")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_math1_1",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuántas soluciones reales distintas tiene la ecuación 3x² - 6x + 3 = 0?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Dos soluciones reales distintas",
                            "Una única solución real doble (x = 1)",
                            "Ninguna solución real",
                            "Infinitas soluciones"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Para dos soluciones distintas necesitas Δ > 0, pero aquí Δ = (-6)² - 4(3)(3) = 36 - 36 = 0.",
                            "Exacto: 3(x² - 2x + 1) = 3(x - 1)² = 0, cuyo discriminante es 0 y su única raíz doble es x = 1.",
                            "Ninguna solución real ocurre solo cuando Δ < 0.",
                            "Una cuadrática no nula tiene a lo sumo 2 raíces."
                        )
                    ),
                    hint1 = "Calcula primero el discriminante Δ = b² - 4ac.",
                    hint2 = "También puedes sacar factor común 3 y verás un trinomio cuadrado perfecto.",
                    solutionExplanation = "Al factorizar 3(x - 1)² = 0 (o calcular Δ = 36 - 36 = 0) confirmamos que existe una sola solución real doble: x = 1.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_math1_2",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Resuelve el sistema:\n2x + y = 11\nx - y = 4\n¿Cuál es el valor de x?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Valor de x"
                    ),
                    hint1 = "Observa los coeficientes de y: +1 y -1.",
                    hint2 = "Suma directamente ambas ecuaciones para eliminar y: 3x = 15.",
                    solutionExplanation = "Sumando ambas ecuaciones: (2x + x) + (y - y) = 11 + 4 → 3x = 15 → x = 5 (y sustituyendo, y = 1).",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math1_3",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si las raíces de x² - 9x + k = 0 cumplen que una es el doble de la otra, ¿cuál es el valor de k?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 18.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Valor de k"
                    ),
                    hint1 = "Usa Vieta: x₁ + x₂ = -b/a = 9 y x₁ · x₂ = k.",
                    hint2 = "Si x₂ = 2x₁, entonces x₁ + 2x₁ = 9 → x₁ = 3 y x₂ = 6.",
                    solutionExplanation = "Por Vieta, r + 2r = 9 → r = 3, así las raíces son 3 y 6. Su producto es k = 3 × 6 = 18.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                ),
                PracticeQuestion(
                    id = "q_math1_4",
                    unitId = "math_1_algebra",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Ordena los pasos correctos para resolver x² - 5x = 6 sin perder soluciones.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Igualar la ecuación a cero: x² - 5x - 6 = 0",
                            "Factorizar el trinomio: (x - 6)(x + 1) = 0",
                            "Aplicar producto nulo: x - 6 = 0  o  x + 1 = 0",
                            "Obtener y comprobar ambas raíces: x = 6 y x = -1"
                        ),
                        instruction = "Ordena el procedimiento algebraico del paso 1 al 4"
                    ),
                    hint1 = "Toda cuadrática debe igualarse a cero antes de factorizar.",
                    hint2 = "Busca dos números que sumen -5 y multipliquen -6.",
                    solutionExplanation = "Siempre igualamos a 0, factorizamos en (x - 6)(x + 1) = 0, igualamos cada factor a cero y verificamos x = 6 y x = -1.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "math_2_funciones",
            subjectId = SubjectId.MATH,
            order = 2,
            title = "Funciones y Geometría Analítica",
            subtitle = "Dominio, rango, pendiente de la recta, parábola y vértice",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "Una función es una máquina determinista que transforma cada entrada x en exactamente una salida f(x). La geometría analítica traduce ecuaciones en dibujos en el plano para ver de golpe tendencias, máximos y cruces.",
            sections = listOf(
                LessonSection(
                    title = "Dominio, rango y prueba de la recta vertical",
                    body = "El dominio son los valores de x permitidos (donde la operación tiene sentido real: sin dividir entre cero ni sacar raíz par de negativos). El rango (o imagen) son las salidas y que realmente produce la función.",
                    formulaOrKey = "f(x) = 1/(x - 3) → Dom: ℝ \\ {3}   |   g(x) = √(x - 2) → Dom: [2, ∞)",
                    formulaExplanation = "Si una recta vertical corta la gráfica en más de un punto, es una relación, pero NO una función."
                ),
                LessonSection(
                    title = "La recta: pendiente, paralelismo y perpendicularidad",
                    body = "La pendiente m mide la tasa de cambio constante: cuánto sube o baja y por cada unidad que avanzas en x. Dos rectas paralelas comparten pendiente; dos perpendiculares tienen pendientes recíprocas opuestas.",
                    formulaOrKey = "m = (y₂ - y₁) / (x₂ - x₁)   |   y = mx + b   |   m₁ · m₂ = -1 (⊥)",
                    formulaExplanation = "b es la ordenada al origen (cruce con el eje Y cuando x = 0).",
                    highlightNote = "Prueba esto en el Laboratorio de Matemáticas graficando rectas con m positiva, negativa y cero."
                ),
                LessonSection(
                    title = "La parábola y optimización con el vértice",
                    body = "Una función cuadrática f(x) = ax² + bx + c dibuja una parábola que abre hacia arriba si a > 0 (tiene un mínimo) o hacia abajo si a < 0 (tiene un máximo). El vértice representa el valor extremo óptimo.",
                    formulaOrKey = "xᵥ = -b / (2a)   |   yᵥ = f(xᵥ)   |   Distancia: d = √((Δx)² + (Δy)²)",
                    formulaExplanation = "La recta vertical x = xᵥ es el eje de simetría de la parábola."
                )
            ),
            workedExample = WorkedExample(
                problem = "Halla la ecuación de la recta perpendicular a y = 2x - 5 que pasa por el punto (4, 1).",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica la pendiente original m₁ y calcula la pendiente perpendicular m₂.",
                        resolution = "m₁ = 2  →  m₂ = -1 / m₁ = -1/2",
                        reasoning = "Para que sean perpendiculares debe cumplirse m₁ · m₂ = -1."
                    ),
                    WorkedStep(
                        prompt = "Sustituye m₂ = -1/2 y el punto (4, 1) en y - y₁ = m(x - x₁).",
                        resolution = "y - 1 = -½(x - 4)  →  y - 1 = -½x + 2",
                        reasoning = "La forma punto-pendiente evita errores al buscar b."
                    ),
                    WorkedStep(
                        prompt = "Despeja y para obtener la forma pendiente-ordenada.",
                        resolution = "y = -½x + 3",
                        reasoning = "Verificación: en x = 4, y = -½(4) + 3 = -2 + 3 = 1. ¡Pasa por (4, 1)!"
                    )
                ),
                finalAnswer = "y = -0.5x + 3"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Invertir la fórmula de la pendiente como Δx / Δy",
                    wrongThinking = "Restar las x arriba y las y abajo.",
                    whyItFails = "La pendiente mide el cambio vertical por unidad horizontal ('elevación sobre avance').",
                    correctApproach = "Recuerda siempre: m = (y₂ - y₁) / (x₂ - x₁), manteniendo el mismo orden de puntos arriba y abajo."
                ),
                CommonMistake(
                    trapTitle = "Olvidar que el signo de a determina si el vértice es máximo o mínimo",
                    wrongThinking = "Asumir que todo vértice es un punto mínimo.",
                    whyItFails = "Cuando a < 0 (como en f(x) = -x² + 4x), la parábola abre hacia abajo y el vértice es el punto más alto (máximo).",
                    correctApproach = "Piensa en una sonrisa para a > 0 (mínimo) y una montaña para a < 0 (máximo)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_1_cinematica",
                    connectionTitle = "La pendiente es velocidad y aceleración",
                    explanation = "En una gráfica posición-tiempo la pendiente es la velocidad; en velocidad-tiempo la pendiente es la aceleración."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_1_cartografia_geosfera",
                    connectionTitle = "Coordenadas cartesianas y geográficas",
                    explanation = "El plano cartesiano (x, y) generaliza la idea de localizar cualquier punto mediante latitud y longitud."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre dominio y rango, y por qué la pendiente de una recta es mucho más que un número geométrico.",
                expectedKeywords = listOf("dominio", "rango", "entrada", "salida", "pendiente", "cambio"),
                rubricChecks = listOf(
                    "Definí dominio como entradas válidas y rango como salidas posibles",
                    "Expliqué la pendiente como tasa de cambio entre dos variables",
                    "Di un ejemplo práctico (precio, velocidad o temperatura)"
                ),
                modelSummary = "El dominio son todas las entradas x que la función puede aceptar sin romperse (como evitar dividir entre cero), y el rango son todos los resultados y que entrega. La pendiente mide la rapidez con la que cambia la salida por cada paso de entrada."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_math2_1",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuál es la coordenada x del vértice de f(x) = ax² + bx + c?",
                    back = "xᵥ = -b / (2a). Para hallar yᵥ se evalúa f(xᵥ).",
                    hint = "Es justo el punto medio entre las dos raíces de la fórmula general.",
                    tags = listOf("parábola", "vértice")
                ),
                StudyFlashcard(
                    id = "fc_math2_2",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    front = "¿Qué condición cumplen las pendientes de dos rectas perpendiculares (no verticales)?",
                    back = "Su producto es -1 (m₁ · m₂ = -1), es decir, m₂ = -1/m₁.",
                    hint = "Si una sube con pendiente 3, la perpendicular baja suavemente.",
                    tags = listOf("rectas", "pendiente")
                ),
                StudyFlashcard(
                    id = "fc_math2_3",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuál es el dominio real de f(x) = √(x - 5) / (x - 8)?",
                    back = "[5, 8) ∪ (8, ∞). Requiere x - 5 ≥ 0 (raíz par) y x - 8 ≠ 0 (denominador no nulo).",
                    hint = "Combina las dos restricciones: interior de raíz ≥ 0 y denominador ≠ 0.",
                    tags = listOf("dominio")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_math2_1",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál es la distancia entre los puntos A(1, 2) y B(4, 6) en el plano cartesiano?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5.0,
                        tolerance = 0.01,
                        unit = "unidades",
                        placeholder = "Distancia"
                    ),
                    hint1 = "Calcula Δx = 4 - 1 = 3 y Δy = 6 - 2 = 4.",
                    hint2 = "Aplica Pitágoras: √(3² + 4²).",
                    solutionExplanation = "d = √((4-1)² + (6-2)²) = √(9 + 16) = √25 = 5 unidades.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math2_2",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Los ingresos de un taller se modelan con I(x) = -2x² + 40x. ¿Con qué valor de x se logra el ingreso máximo?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 10.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Valor de x"
                    ),
                    hint1 = "Como a = -2 < 0, el máximo está en el vértice de la parábola.",
                    hint2 = "Usa xᵥ = -b / (2a) con b = 40 y a = -2.",
                    solutionExplanation = "xᵥ = -40 / (2 · (-2)) = -40 / -4 = 10. El ingreso máximo ocurre en x = 10 (y vale 200).",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_math2_3",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál de las siguientes funciones tiene dominio x ≥ 4?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "f(x) = 1 / (x - 4)",
                            "f(x) = √(x - 4)",
                            "f(x) = √(4 - x)",
                            "f(x) = x² - 4"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "1/(x - 4) admite todos los reales excepto x = 4.",
                            "Correcto: el radicando x - 4 debe ser ≥ 0, es decir, x ≥ 4.",
                            "4 - x ≥ 0 implica x ≤ 4, justo el lado contrario.",
                            "Un polinomio tiene dominio en todos los reales ℝ."
                        )
                    ),
                    hint1 = "Piensa qué operación prohíbe números negativos dentro.",
                    hint2 = "Resuelve la desigualdad radicando ≥ 0.",
                    solutionExplanation = "En √(x - 4), exigir x - 4 ≥ 0 produce x ≥ 4.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_math2_4",
                    unitId = "math_2_funciones",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena los pasos para hallar la ecuación de la recta que pasa por (2, 3) y (6, 11).",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Calcular la pendiente: m = (11 - 3) / (6 - 2) = 2",
                            "Elegir uno de los puntos, por ejemplo (2, 3)",
                            "Sustituir en y - 3 = 2(x - 2)",
                            "Despejar para obtener y = 2x - 1"
                        )
                    ),
                    hint1 = "Primero siempre necesitas la pendiente m.",
                    hint2 = "Con m y un punto aplicas la forma punto-pendiente.",
                    solutionExplanation = "m = 8/4 = 2; luego y - 3 = 2x - 4 → y = 2x - 1.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "math_3_trigonometria",
            subjectId = SubjectId.MATH,
            order = 3,
            title = "Trigonometría y Geometría Euclidiana",
            subtitle = "Razones trigonométricas, círculo unitario, ley de senos y cosenos",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 30,
            bigIdea = "La trigonometría conecta ángulos con longitudes mediante triángulos semejantes y el círculo unitario. Todo movimiento circular, onda o descomposición de fuerzas vive dentro de seno y coseno.",
            sections = listOf(
                LessonSection(
                    title = "Triángulo rectángulo y círculo unitario",
                    body = "En un triángulo rectángulo, las razones trigonométricas dependen solo del ángulo, no del tamaño del triángulo. En el círculo de radio 1, cualquier ángulo θ corresponde al punto (cos θ, sen θ), lo que extiende las razones más allá de 90°.",
                    formulaOrKey = "sen θ = CO/H  |  cos θ = CA/H  |  tan θ = CO/CA = sen θ / cos θ",
                    formulaExplanation = "Ángulos notables imprescindibles: 30° (sen=1/2), 45° (sen=cos=√2/2), 60° (cos=1/2).",
                    highlightNote = "Conversión a radianes: π rad = 180°. Un radian es el ángulo cuyo arco mide exactamente un radio."
                ),
                LessonSection(
                    title = "Identidad pitagórica fundamental",
                    body = "Dado que cualquier punto del círculo unitario cumple x² + y² = 1 y x = cos θ, y = sen θ, nace la identidad más importante de toda la trigonometría.",
                    formulaOrKey = "sen²θ + cos²θ = 1   |   1 + tan²θ = sec²θ",
                    formulaExplanation = "Si conoces sen θ y el cuadrante de θ, puedes hallar cos θ sin necesidad de calculadora."
                ),
                LessonSection(
                    title = "Triángulos oblicuángulos: Ley de Senos y Ley de Cosenos",
                    body = "Cuando un triángulo NO tiene ángulo de 90°, Pitágoras se generaliza en la Ley de Cosenos, y la proporcionalidad entre lados y ángulos opuestos se expresa con la Ley de Senos.",
                    formulaOrKey = "a/sen A = b/sen B = c/sen C   |   c² = a² + b² - 2ab·cos C",
                    formulaExplanation = "Usa Ley de Cosenos cuando conozcas LAL (dos lados y el ángulo entre ellos) o LLL; usa Ley de Senos cuando tengas un par lado-ángulo opuesto."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un poste proyecta una sombra de 12 m cuando el Sol tiene un ángulo de elevación de 30°. ¿Cuál es la altura del poste?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica qué lados del triángulo rectángulo conoces respecto al ángulo de 30°.",
                        resolution = "Sombra = Cateto Adyacente (12 m); Altura h = Cateto Opuesto.",
                        reasoning = "La razón que vincula cateto opuesto y adyacente es la tangente."
                    ),
                    WorkedStep(
                        prompt = "Plantea la ecuación con tan(30°).",
                        resolution = "tan(30°) = h / 12  →  h = 12 · tan(30°)",
                        reasoning = "Recuerda que tan(30°) = 1/√3 ≈ 0.577."
                    ),
                    WorkedStep(
                        prompt = "Calcula y racionaliza el resultado.",
                        resolution = "h = 12 / √3 = 4√3 ≈ 6.93 m",
                        reasoning = "Multiplicando arriba y abajo por √3 obtenemos (12√3)/3 = 4√3."
                    )
                ),
                finalAnswer = "4√3 m ≈ 6.93 m"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir grados y radianes",
                    wrongThinking = "Sustituir 90 en lugar de π/2 en fórmulas de arco s = r·θ.",
                    whyItFails = "La longitud de arco s = r·θ solo funciona si θ está en radianes.",
                    correctApproach = "Convierte siempre usando θ(rad) = θ(°) · π / 180."
                ),
                CommonMistake(
                    trapTitle = "Usar Pitágoras en triángulos no rectángulos",
                    wrongThinking = "Aplicar c² = a² + b² cuando el ángulo C mide 60° o 120°.",
                    whyItFails = "Pitágoras es solo el caso particular de la Ley de Cosenos cuando cos(90°) = 0.",
                    correctApproach = "Si el ángulo no es 90°, incluye siempre el término corrector -2ab·cos C."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_2_dinamica",
                    connectionTitle = "Descomposición de vectores y planos inclinados",
                    explanation = "El peso en una rampa se divide en mg·sen(θ) paralelo al plano y mg·cos(θ) perpendicular a él."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_4_electricidad_ondas",
                    connectionTitle = "Ondas armónicas senoidales",
                    explanation = "El sonido, la luz y la corriente alterna se modelan mediante funciones A·sen(ωt + φ)."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica cómo la Ley de Cosenos contiene al teorema de Pitágoras y cuándo eliges Ley de Senos frente a Ley de Cosenos.",
                expectedKeywords = listOf("pitagoras", "coseno", "90", "angulo", "opuesto", "lados"),
                rubricChecks = listOf(
                    "Expliqué que cuando C = 90°, cos(90°) = 0 y queda c² = a² + b²",
                    "Indiqué qué datos requieren Ley de Senos vs Ley de Cosenos",
                    "Mencioné la relación con el círculo unitario o triángulos oblicuángulos"
                ),
                modelSummary = "La Ley de Cosenos c² = a² + b² - 2ab·cos(C) corrige a Pitágoras cuando el ángulo no es recto; justo en 90° el coseno vale 0 y reaparece Pitágoras. Se usa cuando tienes dos lados y el ángulo entre ellos (o los tres lados), mientras la Ley de Senos sirve cuando conoces una pareja de lado y ángulo opuesto."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_math3_1",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuánto valen sen(30°), cos(60°) y sen(45°)?",
                    back = "sen(30°) = 1/2\ncos(60°) = 1/2\nsen(45°) = √2 / 2 ≈ 0.707",
                    hint = "30° y 60° son complementarios, por eso sen(30°) = cos(60°).",
                    tags = listOf("ángulos notables")
                ),
                StudyFlashcard(
                    id = "fc_math3_2",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    front = "¿A cuántos grados equivalen 2π/3 radianes?",
                    back = "120°. Porque π rad = 180°, así (2 × 180°) / 3 = 120°.",
                    hint = "Sustituye π por 180°.",
                    tags = listOf("radianes")
                ),
                StudyFlashcard(
                    id = "fc_math3_3",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    front = "En el segundo cuadrante (90° < θ < 180°), ¿qué signos tienen sen θ y cos θ?",
                    back = "sen θ > 0 (coordenada y positiva) y cos θ < 0 (coordenada x negativa); por tanto tan θ < 0.",
                    hint = "Visualiza el punto (x, y) arriba a la izquierda en el círculo unitario.",
                    tags = listOf("cuadrantes")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_math3_1",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Si sen(θ) = 3/5 y θ está en el primer cuadrante, ¿cuánto vale cos(θ)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 0.8,
                        tolerance = 0.01,
                        unit = "",
                        acceptedTextVariants = listOf("4/5", "0.8", "0,8"),
                        placeholder = "Ej. 4/5 o 0.8"
                    ),
                    hint1 = "Usa la identidad sen²θ + cos²θ = 1.",
                    hint2 = "cos²θ = 1 - 9/25 = 16/25.",
                    solutionExplanation = "cos(θ) = +√(1 - 9/25) = √(16/25) = 4/5 = 0.8 (positivo por estar en el primer cuadrante).",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math3_2",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.AVANZADO,
                    prompt = "En un triángulo con lados a = 6, b = 8 y ángulo comprendido C = 60°, ¿cuánto vale c² según la Ley de Cosenos?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 52.0,
                        tolerance = 0.1,
                        unit = "",
                        placeholder = "Valor de c²"
                    ),
                    hint1 = "Recuerda que cos(60°) = 1/2.",
                    hint2 = "c² = 6² + 8² - 2(6)(8)(0.5) = 36 + 64 - 48.",
                    solutionExplanation = "c² = 36 + 64 - 96·(1/2) = 100 - 48 = 52.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math3_3",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿A cuántos grados equivale 5π/6 radianes?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 150.0,
                        tolerance = 0.1,
                        unit = "°",
                        placeholder = "Grados"
                    ),
                    hint1 = "π rad equivale a 180°.",
                    hint2 = "Multiplica 5 × 180 y divide entre 6.",
                    solutionExplanation = "(5 × 180°) / 6 = 5 × 30° = 150°.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math3_4",
                    unitId = "math_3_trigonometria",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué afirmación sobre el círculo unitario es correcta?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "El seno siempre corresponde a la coordenada horizontal x",
                            "La tangente vale 0 cuando el ángulo es 90°",
                            "Cada punto (x, y) del círculo unitario cumple x = cos θ e y = sen θ",
                            "El coseno puede tomar valores mayores que 1"
                        ),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Es al revés: x = cos θ y la vertical y = sen θ.",
                            "En 90°, cos(90°) = 0, por lo que tan(90°) = sen/cos es indefinida.",
                            "Correcto: al ser radio 1, cos θ = x/1 = x y sen θ = y/1 = y.",
                            "Seno y coseno siempre permanecen acotados entre -1 y 1."
                        )
                    ),
                    hint1 = "Recuerda la definición de coseno como cateto adyacente (eje x) entre hipotenusa (radio 1).",
                    hint2 = "Comprueba los límites del radio del círculo unitario.",
                    solutionExplanation = "Sobre la circunferencia x² + y² = 1, todo punto en ángulo θ tiene coordenadas (cos θ, sen θ).",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "math_4_precalculo",
            subjectId = SubjectId.MATH,
            order = 4,
            title = "Logaritmos, Derivadas Básicas y Probabilidad",
            subtitle = "Escalas logarítmicas, noción de derivada y probabilidad condicionada",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 30,
            bigIdea = "Los logaritmos doman el crecimiento exponencial convirtiendo productos en sumas; la derivada mide el cambio instantáneo de cualquier curva; y la probabilidad cuantifica la incertidumbre con rigor.",
            sections = listOf(
                LessonSection(
                    title = "Logaritmos: el exponente despejado",
                    body = "Preguntar log_b(x) equivale a preguntar: '¿a qué potencia debo elevar b para obtener x?'. Por eso son la función inversa de la exponencial y transforman multiplicaciones en sumas.",
                    formulaOrKey = "log_b(x) = y ⇔ bʸ = x   |   log(A·B) = log A + log B   |   log(Aⁿ) = n·log A",
                    formulaExplanation = "Solo existen en los reales para argumentos estrictamente positivos (x > 0)."
                ),
                LessonSection(
                    title = "Límite y derivada como pendiente instantánea",
                    body = "Si acercas dos puntos de una curva hasta que su distancia h tienda a cero, la recta secante se convierte en la recta tangente. Su pendiente es la derivada f'(x). Cuando f'(x) = 0 hallas candidatos a máximos y mínimos.",
                    formulaOrKey = "f'(x) = lim(h→0) [f(x+h)-f(x)]/h   |   d/dx (xⁿ) = n·xⁿ⁻¹",
                    formulaExplanation = "Regla de la potencia: baja el exponente a multiplicar y réstale 1. La derivada de una constante siempre es 0."
                ),
                LessonSection(
                    title = "Probabilidad clásica, independencia y regla de Bayes intuitiva",
                    body = "La probabilidad de un evento A es casos favorables entre casos equiprobables totales (0 ≤ P(A) ≤ 1). Dos eventos son independientes si saber que ocurrió B no cambia la probabilidad de A: P(A∩B) = P(A)·P(B).",
                    formulaOrKey = "P(A∪B) = P(A) + P(B) - P(A∩B)   |   P(A|B) = P(A∩B) / P(B)",
                    formulaExplanation = "P(A|B) restringe tu universo muestral únicamente a los casos donde ocurrió B."
                )
            ),
            workedExample = WorkedExample(
                problem = "Encuentra la pendiente de la recta tangente a f(x) = x³ - 4x + 2 en el punto x = 2.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Deriva término a término usando la regla de la potencia.",
                        resolution = "f'(x) = 3x² - 4 + 0 = 3x² - 4",
                        reasoning = "La derivada de x³ es 3x², la de -4x es -4 y la de la constante 2 es 0."
                    ),
                    WorkedStep(
                        prompt = "Evalúa la derivada en x = 2.",
                        resolution = "f'(2) = 3(2)² - 4 = 3(4) - 4 = 8",
                        reasoning = "f'(2) nos da exactamente la pendiente m de la tangente en ese punto."
                    ),
                    WorkedStep(
                        prompt = "Interpreta geométricamente el signo obtenido.",
                        resolution = "Como f'(2) = +8 > 0, la función crece rápidamente en x = 2.",
                        reasoning = "Si hubiera resultado 0, estaríamos en un punto crítico (posible máximo o mínimo)."
                    )
                ),
                finalAnswer = "Pendiente instantánea m = 8"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que log(A + B) = log A + log B",
                    wrongThinking = "Separar una suma dentro de un logaritmo.",
                    whyItFails = "El logaritmo convierte PRODUCTOS en sumas, nunca sumas en sumas.",
                    correctApproach = "log(A·B) = log A + log B, pero log(A + B) no se puede expandir."
                ),
                CommonMistake(
                    trapTitle = "Falacia del jugador (olvidar independencia)",
                    wrongThinking = "Si salieron 5 caras seguidas en una moneda justa, la siguiente 'tiene' que ser cruz.",
                    whyItFails = "La moneda no tiene memoria; cada lanzamiento sigue teniendo probabilidad 0.5.",
                    correctApproach = "Solo ajusta probabilidades cuando exista dependencia (por ejemplo, sacar cartas sin reposición)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_4_acidos_organica",
                    connectionTitle = "Escala de pH logarítmica",
                    explanation = "pH = -log₁₀[H⁺]: cada punto de pH que baja significa una solución 10 veces más ácida."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_1_cartografia_geosfera",
                    connectionTitle = "Escala sísmica de magnitud",
                    explanation = "La escala de magnitud sísmica es logarítmica: subir 1 punto multiplica por 10 la amplitud de onda y ~31.6 la energía."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica qué pregunta responde un logaritmo y qué significa geométricamente que la derivada de una función valga cero en un punto.",
                expectedKeywords = listOf("exponente", "base", "pendiente", "tangente", "maximo", "minimo"),
                rubricChecks = listOf(
                    "Expliqué que el logaritmo busca el exponente al que elevar la base",
                    "Relacioné derivada con pendiente instantánea / recta tangente",
                    "Expliqué que derivada cero significa recta horizontal (posible máximo o mínimo)"
                ),
                modelSummary = "Un logaritmo pregunta qué exponente necesita una base para producir cierto número. La derivada mide la inclinación exacta de una curva en un punto; cuando esa derivada vale cero, la tangente es totalmente horizontal, señalando un punto crítico como la cima de un máximo o el fondo de un mínimo."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_math4_1",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuánto vale log₂(32) y log₁₀(0.01)?",
                    back = "log₂(32) = 5 (porque 2⁵ = 32)\nlog₁₀(0.01) = -2 (porque 10⁻² = 1/100)",
                    hint = "Pregúntate: ¿qué exponente transforma la base en el número?",
                    tags = listOf("logaritmos")
                ),
                StudyFlashcard(
                    id = "fc_math4_2",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuál es la derivada de f(x) = 5x⁴ - 3x + 9?",
                    back = "f'(x) = 20x³ - 3",
                    hint = "Aplica n·xⁿ⁻¹ a cada término; la constante desaparece.",
                    tags = listOf("derivada")
                ),
                StudyFlashcard(
                    id = "fc_math4_3",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    front = "¿Cuál es la diferencia entre eventos mutuamente excluyentes e independientes?",
                    back = "Excluyentes: no pueden ocurrir juntos (P(A∩B)=0). Independientes: uno no altera la probabilidad del otro (P(A∩B)=P(A)·P(B)).",
                    hint = "Si dos eventos posibles son excluyentes, ¡son fuertemente dependientes!",
                    tags = listOf("probabilidad")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_math4_1",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Calcula el valor de log₃(81) + log₁₀(1000).",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 7.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Resultado"
                    ),
                    hint1 = "3⁴ = 81 y 10³ = 1000.",
                    hint2 = "Suma ambos exponentes.",
                    solutionExplanation = "log₃(81) = 4 y log₁₀(1000) = 3, por lo tanto 4 + 3 = 7.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_math4_2",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "Dada f(x) = x² - 6x + 5, ¿en qué valor de x se anula su derivada f'(x) = 0?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 3.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Valor de x"
                    ),
                    hint1 = "Calcula f'(x) = 2x - 6.",
                    hint2 = "Iguala 2x - 6 = 0 y despeja x.",
                    solutionExplanation = "f'(x) = 2x - 6 = 0 → x = 3, que coincide exactamente con el vértice xᵥ = -(-6)/2 = 3.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                ),
                PracticeQuestion(
                    id = "q_math4_3",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "En una urna hay 3 bolas rojas y 5 azules. Se extrae una bola roja y NO se devuelve. ¿Cuál es la probabilidad de que la segunda bola también sea roja?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("3/8", "2/7", "2/8", "3/7"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "3/8 era la probabilidad inicial antes de extraer la primera bola.",
                            "Correcto: quedan 2 bolas rojas de un total de 7 bolas restantes.",
                            "Al no devolver la bola, el total bajó de 8 a 7.",
                            "Ya salió una bola roja, así que solo quedan 2 rojas."
                        )
                    ),
                    hint1 = "Actualiza tanto las bolas rojas restantes como el total de bolas.",
                    hint2 = "Había 3 rojas y 8 totales; resta 1 a ambos.",
                    solutionExplanation = "Es probabilidad condicionada sin reposición: quedan 2 rojas de 7 totales → P = 2/7.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_math4_4",
                    unitId = "math_4_precalculo",
                    subjectId = SubjectId.MATH,
                    difficulty = DifficultyLevel.AVANZADO,
                    prompt = "Ordena los pasos para resolver la ecuación exponencial 2^(x+1) = 32.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Expresar 32 como potencia de base 2: 32 = 2⁵",
                            "Igualar exponentes por inyectividad: x + 1 = 5",
                            "Despejar la incógnita: x = 4",
                            "Comprobar sustituyendo: 2^(4+1) = 2⁵ = 32"
                        )
                    ),
                    hint1 = "Busca escribir ambos lados con la misma base (o aplica log₂).",
                    hint2 = "2⁵ = 32.",
                    solutionExplanation = "Igualando bases: 2^(x+1) = 2⁵ → x + 1 = 5 → x = 4.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        )
    )
}
