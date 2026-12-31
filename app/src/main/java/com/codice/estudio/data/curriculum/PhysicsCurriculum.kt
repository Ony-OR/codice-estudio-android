package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object PhysicsCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "phys_1_cinematica",
            subjectId = SubjectId.PHYSICS,
            order = 1,
            title = "Cinemática y Tiro Parabólico",
            subtitle = "MRU, MRUA, caída libre, gráficas v-t y movimiento en 2 dimensiones",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La cinemática describe cómo se mueven los cuerpos sin preguntar aún qué los empuja. Su secreto más elegante: el movimiento horizontal y el vertical son completamente independientes.",
            sections = listOf(
                LessonSection(
                    title = "Velocidad, aceleración y lectura de gráficas",
                    body = "La velocidad indica cambio de posición por unidad de tiempo (es un vector: tiene magnitud y dirección). La aceleración mide qué tan rápido cambia la velocidad. En una gráfica v(t), la pendiente es la aceleración y el área bajo la curva es el desplazamiento.",
                    formulaOrKey = "v = v₀ + a·t   |   Δx = v₀·t + ½a·t²   |   v² = v₀² + 2a·Δx",
                    formulaExplanation = "Todas las magnitudes deben estar en el Sistema Internacional (m, s, m/s, m/s²). Para pasar de km/h a m/s divide entre 3.6.",
                    highlightNote = "Frenar no significa tener velocidad negativa, sino aceleración con signo opuesto al de la velocidad."
                ),
                LessonSection(
                    title = "Caída libre y tiro vertical",
                    body = "Sin resistencia del aire, todos los cuerpos caen con la misma aceleración gravitatoria g ≈ 9.8 m/s² sin importar su masa. En el punto más alto de un tiro vertical, la velocidad instantánea vale 0, ¡pero la aceleración sigue siendo g hacia abajo!",
                    formulaOrKey = "h_max = v₀² / (2g)   |   t_subida = v₀ / g",
                    formulaExplanation = "Si se lanza y regresa al mismo nivel, el tiempo total de vuelo es 2·t_subida."
                ),
                LessonSection(
                    title = "Principio de independencia en el tiro parabólico",
                    body = "Al lanzar un proyectil con velocidad v₀ y ángulo θ, en el eje X se mueve con velocidad constante (v₀·cos θ) y en el eje Y sufre caída libre (v₀·sen θ inicial con gravedad -g). Ambos ejes comparten el mismo reloj t.",
                    formulaOrKey = "x(t) = (v₀ cos θ)·t   |   y(t) = (v₀ sen θ)·t - ½gt²   |   R = v₀²·sen(2θ) / g",
                    formulaExplanation = "En terreno plano sin aire, el alcance máximo R se logra siempre a θ = 45°. Experimenta esto en el Laboratorio de Física."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un proyectil se lanza a 20 m/s con un ángulo de 30° sobre suelo horizontal (usa g = 10 m/s²). Calcula su altura máxima y su alcance horizontal.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Descompón v₀ en sus componentes horizontal (v₀x) y vertical (v₀y).",
                        resolution = "v₀x = 20·cos(30°) ≈ 17.32 m/s   |   v₀y = 20·sen(30°) = 10 m/s",
                        reasoning = "Separar los ejes convierte un problema 2D en dos problemas 1D muy simples."
                    ),
                    WorkedStep(
                        prompt = "Calcula el tiempo de subida (cuando vy = 0) y la altura máxima.",
                        resolution = "t_sub = 10 / 10 = 1 s   |   h_max = 10(1) - ½(10)(1)² = 5 m",
                        reasoning = "En la cima la componente vertical se anula, aunque la horizontal sigue siendo 17.32 m/s."
                    ),
                    WorkedStep(
                        prompt = "Obtén el tiempo total de vuelo y el alcance R = v₀x · t_total.",
                        resolution = "t_total = 2·t_sub = 2 s   |   R = 17.32 × 2 ≈ 34.64 m",
                        reasoning = "Como cae a la misma altura de salida, tarda lo mismo en subir que en bajar."
                    )
                ),
                finalAnswer = "Altura máxima = 5 m  |  Alcance = 34.64 m"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que en el punto más alto la aceleración es cero",
                    wrongThinking = "Como el objeto se detiene un instante arriba, su aceleración también es 0.",
                    whyItFails = "Si la aceleración fuera 0 cuando v = 0, el objeto se quedaría flotando en el cielo para siempre.",
                    correctApproach = "En la cima vy = 0, pero a = -9.8 m/s² actúa constantemente."
                ),
                CommonMistake(
                    trapTitle = "Mezclar km/h con segundos y metros",
                    wrongThinking = "Sustituir 72 km/h directamente junto con t = 5 s.",
                    whyItFails = "Las unidades no se cancelan y el resultado queda 3.6 veces distorsionado.",
                    correctApproach = "Convierte primero: 72 km/h ÷ 3.6 = 20 m/s."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_1_algebra",
                    connectionTitle = "Ecuación cuadrática de la trayectoria",
                    explanation = "Despejar el tiempo de impacto en y(t) = y₀ + v₀yt - ½gt² es una aplicación directa de la fórmula general."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_3_trigonometria",
                    connectionTitle = "Componentes con seno y coseno",
                    explanation = "La descomposición vectorial del lanzamiento depende enteramente de cos θ y sen θ."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué una bala disparada horizontalmente y otra que se deja caer desde la misma altura tocan el suelo al mismo tiempo (sin aire).",
                expectedKeywords = listOf("independiente", "vertical", "horizontal", "gravedad", "tiempo", "misma"),
                rubricChecks = listOf(
                    "Expliqué la independencia entre eje X y eje Y",
                    "Señalé que ambas tienen velocidad vertical inicial cero",
                    "Aclaré que la gravedad solo acelera en la vertical"
                ),
                modelSummary = "El movimiento horizontal no afecta la caída vertical. Ambas balas empiezan con velocidad vertical cero y sufren exactamente la misma aceleración gravitatoria hacia abajo, por lo que recorren la misma altura vertical en el mismo tiempo, aunque la disparada avance lejos horizontalmente."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_phys1_1",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Qué representa el área bajo la curva en una gráfica velocidad-tiempo v(t)?",
                    back = "El desplazamiento Δx recorrido durante ese intervalo de tiempo.",
                    hint = "Multiplica las unidades de los ejes: (m/s) × s = m.",
                    tags = listOf("gráficas", "cinemática")
                ),
                StudyFlashcard(
                    id = "fc_phys1_2",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Cómo conviertes rápidamente km/h a m/s?",
                    back = "Dividiendo entre 3.6 (porque 1000 m / 3600 s = 1/3.6). Ejemplo: 90 km/h = 25 m/s.",
                    hint = "3600 segundos en una hora y 1000 metros en un kilómetro.",
                    tags = listOf("unidades")
                ),
                StudyFlashcard(
                    id = "fc_phys1_3",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    front = "En el tiro parabólico ideal, ¿qué ángulo produce el máximo alcance horizontal y qué ángulos producen el mismo alcance?",
                    back = "45° da el máximo alcance. Dos ángulos complementarios (θ y 90° - θ, como 30° y 60°) producen el mismo alcance.",
                    hint = "Observa sen(2θ) en la fórmula del alcance.",
                    tags = listOf("tiro parabólico")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_phys1_1",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Un automóvil parte del reposo y acelera uniformemente a 3 m/s² durante 4 segundos. ¿Qué distancia (en metros) recorrió?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 24.0,
                        tolerance = 0.1,
                        unit = "m",
                        placeholder = "Distancia en metros"
                    ),
                    hint1 = "Al partir del reposo, v₀ = 0.",
                    hint2 = "Usa Δx = ½ · a · t² = ½ · 3 · 4².",
                    solutionExplanation = "Δx = 0 + ½(3)(16) = 24 metros.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys1_2",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Se lanza una pelota verticalmente hacia arriba a 30 m/s (usa g = 10 m/s²). ¿Cuál es su aceleración justo en el punto más alto?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "0 m/s² porque se detiene",
                            "10 m/s² hacia abajo",
                            "10 m/s² hacia arriba",
                            "Depende de la masa de la pelota"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Lo que vale 0 en la cima es la velocidad, no la aceleración.",
                            "Correcto: la gravedad actúa de forma constante hacia abajo durante todo el vuelo.",
                            "La gravedad siempre apunta hacia el centro de la Tierra (hacia abajo).",
                            "En ausencia de aire, la aceleración gravitatoria es independiente de la masa."
                        )
                    ),
                    hint1 = "Distingue entre velocidad instantánea y cambio de velocidad.",
                    hint2 = "¿Deja la Tierra de atraer la pelota en la cima?",
                    solutionExplanation = "Aunque v = 0 en el instante más alto, la fuerza de gravedad sigue actuando, manteniendo a = 10 m/s² hacia abajo.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_phys1_3",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Convierte una rapidez de 108 km/h a m/s.",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 30.0,
                        tolerance = 0.05,
                        unit = "m/s",
                        placeholder = "Velocidad en m/s"
                    ),
                    hint1 = "Divide entre 3.6.",
                    hint2 = "108 / 3.6 = 1080 / 36.",
                    solutionExplanation = "108 km/h ÷ 3.6 = 30 m/s.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys1_4",
                    unitId = "phys_1_cinematica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena los pasos para resolver un problema de tiro parabólico desde el suelo.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Descomponer v₀ en v₀x = v₀·cos(θ) y v₀y = v₀·sen(θ)",
                            "Hallar el tiempo total de vuelo usando el eje vertical Y",
                            "Multiplicar v₀x por el tiempo total para obtener el alcance horizontal",
                            "Verificar unidades en metros y segundos"
                        )
                    ),
                    hint1 = "Antes de aplicar fórmulas 1D debes separar la velocidad inicial en X e Y.",
                    hint2 = "El tiempo de vuelo siempre lo controla el eje vertical.",
                    solutionExplanation = "Primero descomponemos v₀, luego el eje Y determina el tiempo en el aire y finalmente X da el alcance.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "phys_2_dinamica",
            subjectId = SubjectId.PHYSICS,
            order = 2,
            title = "Dinámica y Leyes de Newton",
            subtitle = "Inercia, fuerza neta, diagramas de cuerpo libre, fricción y momento",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "Las fuerzas NO producen velocidad, producen cambios de velocidad (aceleración). Un objeto moviéndose a velocidad constante tiene fuerza neta igual a cero.",
            sections = listOf(
                LessonSection(
                    title = "Las Tres Leyes de Newton sin mitos",
                    body = "1ª Ley (Inercia): si la suma de fuerzas es cero, el cuerpo mantiene su velocidad (reposo o MRU). 2ª Ley: la fuerza neta determina la aceleración (ΣF = m·a). 3ª Ley: acción y reacción tienen igual magnitud y dirección opuesta, pero actúan sobre CUERPOS DISTINTOS, por eso nunca se cancelan entre sí.",
                    formulaOrKey = "ΣF = m · a   |   Peso: P = m · g   |   Fricción: f_k = μ_k · N",
                    formulaExplanation = "N es la fuerza normal (perpendicular a la superficie), que NO siempre es igual al peso (por ejemplo, en un plano inclinado N = m·g·cos θ)."
                ),
                LessonSection(
                    title = "El Diagrama de Cuerpo Libre (DCL)",
                    body = "El 80% de los problemas de dinámica se resuelven dibujando correctamente todas las fuerzas sobre un solo objeto aislado: peso (siempre vertical hacia abajo), normal (perpendicular al contacto), tensión (tirando a lo largo de cuerdas) y fricción (opuesta al deslizamiento relativo).",
                    formulaOrKey = "Plano inclinado ángulo θ:  P_x = m·g·sen θ  |  P_y = m·g·cos θ",
                    formulaExplanation = "Inclina tus ejes X-Y alineando X con la rampa para simplificar las ecuaciones."
                ),
                LessonSection(
                    title = "Impulso y conservación del momento lineal",
                    body = "El momento lineal p = m·v mide 'cuán difícil es detener un cuerpo'. En choques donde no actúan fuerzas externas netas, el momento total del sistema antes y después del choque se conserva exactamente.",
                    formulaOrKey = "p = m · v   |   J = F · Δt = Δp   |   Σp_inicial = Σp_final",
                    formulaExplanation = "Por eso los airbags salvan vidas: alargan Δt para reducir la fuerza F de impacto manteniendo el mismo cambio de momento Δp."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un bloque de 10 kg es empujado horizontalmente con 50 N sobre un piso con coeficiente de fricción cinética μ = 0.2 (g = 10 m/s²). Halla su aceleración.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Calcula la fuerza normal N en el eje vertical.",
                        resolution = "ΣF_y = 0 → N = m·g = 10 × 10 = 100 N",
                        reasoning = "No hay movimiento vertical, así que la normal equilibra al peso."
                    ),
                    WorkedStep(
                        prompt = "Calcula la fuerza de fricción f_k = μ · N.",
                        resolution = "f_k = 0.2 × 100 N = 20 N (opuesta al movimiento)",
                        reasoning = "La fricción cinética siempre se opone a la dirección de deslizamiento."
                    ),
                    WorkedStep(
                        prompt = "Aplica la 2ª Ley de Newton en el eje horizontal.",
                        resolution = "ΣF_x = 50 - 20 = 30 N  →  a = 30 / 10 = 3 m/s²",
                        reasoning = "Usamos la fuerza NETA (30 N), nunca la fuerza aplicada aislada."
                    )
                ),
                finalAnswer = "a = 3 m/s²"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Pensar que velocidad constante requiere fuerza neta constante",
                    wrongThinking = "Si un auto va a 80 km/h constantes, la fuerza del motor supera a la fricción.",
                    whyItFails = "Si la fuerza del motor superara a la fricción, el auto estaría acelerando cada segundo más.",
                    correctApproach = "A velocidad constante (a = 0), la fuerza del motor empata exactamente con la fricción y el aire (ΣF = 0)."
                ),
                CommonMistake(
                    trapTitle = "Creer que acción y reacción se anulan",
                    wrongThinking = "Si empujo una caja con 50 N y ella me devuelve 50 N, la suma es 0 y nada se mueve.",
                    whyItFails = "Una fuerza actúa sobre la caja y la otra sobre tus manos; solo se suman fuerzas aplicadas al MISMO cuerpo.",
                    correctApproach = "Aísla un solo cuerpo en tu DCL para sumar sus fuerzas."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_3_trigonometria",
                    connectionTitle = "Proyección de fuerzas en rampas",
                    explanation = "Descomponer el peso en m·g·sen θ y m·g·cos θ es pura trigonometría de triángulos rectángulos."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_3_revoluciones",
                    connectionTitle = "Newton y la Revolución Científica",
                    explanation = "Los Principia (1687) de Newton fueron el pilar intelectual de la Ilustración y la ingeniería moderna."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué los airbags de un coche reducen el daño en un choque usando la relación entre fuerza, tiempo y cambio de momento.",
                expectedKeywords = listOf("momento", "tiempo", "fuerza", "impulso", "impacto"),
                rubricChecks = listOf(
                    "Expliqué que el cambio de momento Δp hasta frenar es el mismo con o sin airbag",
                    "Relacioné F · Δt = Δp: al aumentar el tiempo de frenado disminuye la fuerza pico",
                    "Evité decir que el airbag reduce el cambio total de velocidad"
                ),
                modelSummary = "Al chocar, tu cuerpo debe perder toda su velocidad hasta llegar a cero, así que el cambio de momento (impulso = F·Δt) es inevitable. El airbag aumenta el tiempo Δt en que te detienes, lo cual reduce drásticamente la fuerza máxima F que recibe tu cuerpo."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_phys2_1",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Por qué el par acción-reacción de la 3ª Ley de Newton nunca se cancela?",
                    back = "Porque las dos fuerzas actúan sobre cuerpos diferentes, nunca sobre el mismo objeto.",
                    hint = "Fuerza de A sobre B vs Fuerza de B sobre A.",
                    tags = listOf("Newton")
                ),
                StudyFlashcard(
                    id = "fc_phys2_2",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Diferencia entre masa y peso?",
                    back = "La masa (kg) es la cantidad de materia/inercia y no cambia de lugar; el peso (N = m·g) es la fuerza gravitatoria y cambia según el planeta.",
                    hint = "En la Luna tienes la misma masa pero 1/6 de tu peso.",
                    tags = listOf("masa", "peso")
                ),
                StudyFlashcard(
                    id = "fc_phys2_3",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Cuál es la expresión de la fuerza normal en un plano inclinado sin otras fuerzas verticales?",
                    back = "N = m · g · cos(θ)",
                    hint = "Al inclinar la rampa (θ crece), la superficie soporta menos peso.",
                    tags = listOf("plano inclinado")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_phys2_1",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Un elevador asciende con velocidad constante de 2 m/s. Si su masa total es 500 kg (g = 10 m/s²), ¿cuál es la tensión del cable en Newtons?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5000.0,
                        tolerance = 1.0,
                        unit = "N",
                        placeholder = "Tensión en N"
                    ),
                    hint1 = "Velocidad constante significa aceleración a = 0.",
                    hint2 = "Si a = 0, entonces T - P = 0 → T = m·g.",
                    solutionExplanation = "Al subir a velocidad constante, ΣF = 0, por lo que la tensión iguala al peso: T = 500 × 10 = 5000 N.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_phys2_2",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Un patinador de 60 kg empuja a otro de 40 kg en hielo sin fricción. ¿Cómo se comparan las fuerzas que siente cada uno?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "El de 60 kg ejerce mayor fuerza sobre el de 40 kg",
                            "Ambos experimentan fuerzas de igual magnitud y sentidos opuestos",
                            "Ambos adquieren la misma aceleración",
                            "Solo el de 40 kg experimenta una fuerza neta"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Viola la 3ª Ley de Newton: las fuerzas de interacción son siempre iguales en magnitud.",
                            "Exacto: misma fuerza, aunque el de 40 kg acelerará más porque tiene menor masa (a = F/m).",
                            "Tienen igual fuerza pero masas distintas, así que a = F/m será mayor para el de 40 kg.",
                            "Ambos reciben fuerza y ambos se desplazan en direcciones opuestas."
                        )
                    ),
                    hint1 = "Recuerda la Tercera Ley de Newton.",
                    hint2 = "Distingue entre fuerza igual y aceleración igual.",
                    solutionExplanation = "Por la 3ª Ley, F₁₂ = -F₂₁ (igual magnitud). Luego, por la 2ª Ley, el de menor masa sufre mayor aceleración.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_phys2_3",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Una fuerza neta de 24 N actúa sobre una caja de 6 kg. ¿Qué aceleración produce (en m/s²)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 4.0,
                        tolerance = 0.01,
                        unit = "m/s²",
                        placeholder = "Aceleración"
                    ),
                    hint1 = "Usa ΣF = m · a.",
                    hint2 = "a = 24 / 6.",
                    solutionExplanation = "a = F / m = 24 N / 6 kg = 4 m/s².",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys2_4",
                    unitId = "phys_2_dinamica",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena el método correcto para resolver cualquier problema de dinámica.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Aislar el cuerpo y dibujar su Diagrama de Cuerpo Libre",
                            "Elegir ejes coordenados (uno alineado con la aceleración)",
                            "Plantear ΣF_x = m·a_x y ΣF_y = m·a_y",
                            "Resolver el sistema y comprobar unidades en Newtons y m/s²"
                        )
                    ),
                    hint1 = "Nunca escribas ecuaciones sin visualizar primero todas las fuerzas.",
                    hint2 = "Alinear un eje con el movimiento evita descomponer la aceleración.",
                    solutionExplanation = "DCL → ejes → ecuaciones de Newton por eje → resolución y verificación.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "phys_3_energia",
            subjectId = SubjectId.PHYSICS,
            order = 3,
            title = "Trabajo, Energía y Termodinámica",
            subtitle = "Conservación de la energía mecánica, potencia, calor y entropía",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 25,
            bigIdea = "La energía es la moneda contable del universo: nunca se crea ni desaparece, solo cambia de bolsillo (cinética, potencial, térmica) y la termodinámica dicta en qué dirección fluye espontáneamente.",
            sections = listOf(
                LessonSection(
                    title = "Trabajo mecánico y teorema trabajo-energía",
                    body = "En física, hacer trabajo requiere desplazar un cuerpo en la dirección de la fuerza. Si cargas una mochila caminando horizontalmente a altura constante, la gravedad no realiza trabajo porque es perpendicular al desplazamiento (cos 90° = 0).",
                    formulaOrKey = "W = F · d · cos θ   |   E_c = ½ m v²   |   E_p = m g h   |   P = W / t",
                    formulaExplanation = "1 Joule (J) = 1 N·m. La potencia se mide en Watts (1 W = 1 J/s)."
                ),
                LessonSection(
                    title = "Conservación de la energía mecánica",
                    body = "Sin fricción, la suma E_c + E_p permanece constante a lo largo de toda una montaña rusa o péndulo. Si hay fricción, la energía mecánica que 'falta' se transformó exactamente en calor: E_inicial = E_final + |W_fricción|.",
                    formulaOrKey = "½mv₁² + mgh₁ = ½mv₂² + mgh₂   (sin rozamiento)",
                    formulaExplanation = "Nota clave: la masa m se cancela en caída o deslizamiento sin fricción; la rapidez al fondo depende solo de la altura h."
                ),
                LessonSection(
                    title = "Calor, temperatura y leyes de la termodinámica",
                    body = "Temperatura mide la energía cinética promedio de las partículas; calor es energía en tránsito por diferencia de temperatura. 1ª Ley: ΔU = Q - W (conservación de energía). 2ª Ley: el calor fluye espontáneamente de caliente a frío y la entropía total de un sistema aislado nunca disminuye (ninguna máquina térmica tiene 100% de eficiencia).",
                    formulaOrKey = "Q = m · c · ΔT   |   ΔU = Q - W   |   η_Carnot = 1 - (T_f / T_c)  [en Kelvin]",
                    formulaExplanation = "En las fórmulas de gases y Carnot usa SIEMPRE Kelvin: K = °C + 273.15."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un carrito de montaña rusa parte del reposo a 20 m de altura sin fricción (g = 10 m/s²). ¿Qué rapidez alcanza al llegar a la base (h = 0)?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica la energía mecánica arriba (reposo) y abajo (h = 0).",
                        resolution = "Arriba: E = m·g·h   |   Abajo: E = ½·m·v²",
                        reasoning = "Toda la energía potencial gravitatoria se convierte en cinética."
                    ),
                    WorkedStep(
                        prompt = "Iguala ambas expresiones y simplifica la masa m.",
                        resolution = "m·g·h = ½·m·v²  →  v = √(2·g·h)",
                        reasoning = "Observa que no necesitamos conocer la masa del carrito."
                    ),
                    WorkedStep(
                        prompt = "Sustituye g = 10 y h = 20.",
                        resolution = "v = √(2 × 10 × 20) = √400 = 20 m/s",
                        reasoning = "Equivale a 72 km/h sin haber necesitado la forma exacta de la pista."
                    )
                ),
                finalAnswer = "v = 20 m/s"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir calor con temperatura",
                    wrongThinking = "Una chispa a 1000 °C tiene más calor que una bañera de agua a 40 °C.",
                    whyItFails = "La temperatura es un promedio por partícula, mientras la energía térmica total depende también de la masa y el calor específico.",
                    correctApproach = "Temperatura (°C/K) indica nivel térmico; calor (J) es energía transferida."
                ),
                CommonMistake(
                    trapTitle = "Usar grados Celsius en la eficiencia de Carnot",
                    wrongThinking = "Calcular 1 - (27/127) en Celsius en vez de convertir a Kelvin.",
                    whyItFails = "Las escalas relativas tienen cero arbitrario y arruinan los cocientes.",
                    correctApproach = "Convierte siempre: 27 °C = 300 K y 127 °C = 400 K → η = 1 - 300/400 = 25%."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_2_metabolismo_mitosis",
                    connectionTitle = "Termodinámica en la célula (ATP)",
                    explanation = "Los seres vivos no violan la 2ª Ley: mantienen orden interno liberando calor al entorno al degradar glucosa y ATP."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_3_revoluciones",
                    connectionTitle = "Máquina de vapor y Revolución Industrial",
                    explanation = "La termodinámica nació literalmente intentando maximizar la eficiencia de las máquinas de vapor del siglo XIX."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre calor y temperatura y por qué una máquina térmica jamás puede alcanzar el 100% de eficiencia.",
                expectedKeywords = listOf("temperatura", "calor", "energia", "entropia", "frio", "eficiencia"),
                rubricChecks = listOf(
                    "Distinguí temperatura (agitación promedio) de calor (energía en tránsito)",
                    "Expliqué que siempre se debe ceder parte del calor a un foco frío",
                    "Mencioné la 2ª Ley de la Termodinámica o el aumento de entropía"
                ),
                modelSummary = "La temperatura mide qué tan rápido vibran en promedio las moléculas, mientras el calor es la energía que fluye de un cuerpo caliente a uno frío. Por la 2ª Ley (entropía), una máquina térmica necesita una diferencia de temperaturas y siempre desperdicia parte de la energía hacia el foco frío, impidiendo el 100% de eficiencia."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_phys3_1",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    front = "Si duplicas la velocidad de un auto, ¿por cuánto se multiplica su energía cinética (y su distancia de frenado)?",
                    back = "Por 4 (cuádruple), porque E_c = ½ m v² depende del CUADRADO de la velocidad.",
                    hint = "Observa el exponente de v en E_c.",
                    tags = listOf("energía cinética")
                ),
                StudyFlashcard(
                    id = "fc_phys3_2",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Cuánto trabajo hace una fuerza perpendicular al desplazamiento?",
                    back = "Cero (W = F·d·cos 90° = 0). Por ejemplo, la fuerza normal sobre una superficie horizontal.",
                    hint = "Recuerda cos(90°).",
                    tags = listOf("trabajo")
                ),
                StudyFlashcard(
                    id = "fc_phys3_3",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Cuál es el enunciado esencial de la Primera Ley de la Termodinámica?",
                    back = "ΔU = Q - W: el cambio en energía interna de un sistema iguala al calor absorbido menos el trabajo realizado por el sistema.",
                    hint = "Es la conservación de la energía aplicada a sistemas térmicos.",
                    tags = listOf("termodinámica")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_phys3_1",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál es la energía cinética (en Joules) de un objeto de 4 kg que se mueve a 5 m/s?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 50.0,
                        tolerance = 0.1,
                        unit = "J",
                        placeholder = "Energía en J"
                    ),
                    hint1 = "Usa E_c = ½ · m · v².",
                    hint2 = "½ × 4 × 25.",
                    solutionExplanation = "E_c = 0.5 × 4 × 5² = 2 × 25 = 50 J.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys3_2",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.AVANZADO,
                    prompt = "Una máquina de Carnot opera entre un foco caliente de 600 K y un foco frío de 300 K. ¿Cuál es su eficiencia máxima en porcentaje?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 50.0,
                        tolerance = 0.5,
                        unit = "%",
                        placeholder = "Porcentaje"
                    ),
                    hint1 = "Usa η = 1 - (T_f / T_c).",
                    hint2 = "1 - 300/600 = 0.5 → multiplica por 100.",
                    solutionExplanation = "η = 1 - (300 / 600) = 0.50 = 50%.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys3_3",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Una grúa levanta un bloque de 200 N una altura de 15 m en 10 segundos. ¿Qué potencia media desarrolla (en Watts)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 300.0,
                        tolerance = 1.0,
                        unit = "W",
                        placeholder = "Potencia en W"
                    ),
                    hint1 = "Calcula primero el trabajo W = F · d.",
                    hint2 = "Luego divide el trabajo entre el tiempo: P = W / t.",
                    solutionExplanation = "W = 200 N × 15 m = 3000 J; P = 3000 J / 10 s = 300 W.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                ),
                PracticeQuestion(
                    id = "q_phys3_4",
                    unitId = "phys_3_energia",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Durante el cambio de estado de hielo a 0 °C a agua líquida a 0 °C, ¿qué ocurre con el calor absorbido?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Aumenta la temperatura del hielo inmediatamente",
                            "Se emplea en romper enlaces intermoleculares (calor latente) sin cambiar la temperatura",
                            "Se destruye por la segunda ley",
                            "Disminuye la entropía del agua"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Durante un cambio de fase a presión constante la temperatura permanece fija.",
                            "Correcto: el calor latente de fusión reorganiza la estructura molecular sin elevar la temperatura.",
                            "La energía nunca se destruye.",
                            "Al pasar de sólido ordenado a líquido desordenado, la entropía aumenta."
                        )
                    ),
                    hint1 = "Recuerda la diferencia entre calor sensible (mcΔT) y calor latente (mL).",
                    hint2 = "¿Cambia el termómetro mientras se derrite el hielo?",
                    solutionExplanation = "El calor latente rompe la red cristalina del hielo manteniendo constante la temperatura en 0 °C hasta fundirlo por completo.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "phys_4_electricidad_ondas",
            subjectId = SubjectId.PHYSICS,
            order = 4,
            title = "Electricidad, Circuitos y Ondas",
            subtitle = "Ley de Ohm, circuitos serie/paralelo, potencia eléctrica y espectro ondulatorio",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 25,
            bigIdea = "Una corriente eléctrica es flujo de carga impulsado por una diferencia de potencial (voltaje) y frenado por resistencia. Y una onda transporta energía e información SIN transportar materia.",
            sections = listOf(
                LessonSection(
                    title = "Ley de Ohm y potencia eléctrica",
                    body = "Piensa en el voltaje V (Volts) como la presión que empuja las cargas, la corriente I (Amperes) como el caudal de electrones y la resistencia R (Ohms Ω) como la estrechez del conducto.",
                    formulaOrKey = "V = I · R   |   P = V · I = I² · R = V² / R",
                    formulaExplanation = "Si duplicas la resistencia manteniendo el mismo voltaje, la corriente cae a la mitad."
                ),
                LessonSection(
                    title = "Circuitos en serie vs en paralelo",
                    body = "En SERIE hay un solo camino: la corriente I es idéntica en todas las resistencias y el voltaje se reparte; si una se abre, todo se apaga. En PARALELO hay varios caminos: el voltaje V es igual en todas las ramas y la corriente se reparte; agregar resistencias en paralelo DISMINUYE la resistencia equivalente.",
                    formulaOrKey = "Serie: R_eq = R₁ + R₂   |   Paralelo: 1/R_eq = 1/R₁ + 1/R₂",
                    formulaExplanation = "Las instalaciones eléctricas de una casa van en paralelo para que cada aparato reciba el mismo voltaje y funcione independientemente."
                ),
                LessonSection(
                    title = "Ondas mecánicas y electromagnéticas",
                    body = "Las ondas mecánicas (sonido, sísmicas) necesitan un medio material; las electromagnéticas (luz, radio, rayos X) viajan incluso en el vacío a c ≈ 3×10⁸ m/s. La rapidez de toda onda relaciona su longitud de onda λ y su frecuencia f.",
                    formulaOrKey = "v = λ · f   |   f = 1 / T",
                    formulaExplanation = "A mayor frecuencia f, menor longitud de onda λ (para igual rapidez) y mayor energía en el caso de fotones (E = h·f)."
                )
            ),
            workedExample = WorkedExample(
                problem = "Dos resistencias de 6 Ω y 3 Ω se conectan en paralelo a una batería de 12 V. Calcula la resistencia equivalente y la corriente total.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Calcula 1/R_eq = 1/R₁ + 1/R₂.",
                        resolution = "1/R_eq = 1/6 + 1/3 = 1/6 + 2/6 = 3/6 = 1/2",
                        reasoning = "Atención: 1/2 es el recíproco, todavía debes invertirlo."
                    ),
                    WorkedStep(
                        prompt = "Invierte la fracción para hallar R_eq.",
                        resolution = "R_eq = 2 Ω",
                        reasoning = "Comprobación rápida: en paralelo, R_eq siempre es menor que la resistencia más pequeña (2 < 3)."
                    ),
                    WorkedStep(
                        prompt = "Aplica la Ley de Ohm para obtener la corriente total.",
                        resolution = "I = V / R_eq = 12 V / 2 Ω = 6 A",
                        reasoning = "Por la rama de 6 Ω pasan 2 A y por la de 3 Ω pasan 4 A; suma = 6 A."
                    )
                ),
                finalAnswer = "R_eq = 2 Ω  |  I_total = 6 A"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Olvidar invertir el resultado en resistencias en paralelo",
                    wrongThinking = "Dejar R_eq = 1/6 + 1/3 = 0.5 Ω.",
                    whyItFails = "Lo que sumaste fueron conductancias (1/R), no resistencias.",
                    correctApproach = "Para dos resistencias usa el atajo R_eq = (R₁·R₂)/(R₁ + R₂) = 18/9 = 2 Ω."
                ),
                CommonMistake(
                    trapTitle = "Creer que las ondas arrastran materia de un extremo a otro",
                    wrongThinking = "Las moléculas de agua viajan con la ola hasta la playa.",
                    whyItFails = "Las partículas solo oscilan alrededor de su equilibrio; lo que viaja es la perturbación y energía.",
                    correctApproach = "Piensa en una boya en el mar: sube y baja en su sitio mientras la onda avanza."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_1_atomo_periodica",
                    connectionTitle = "Espectro electromagnético y saltos cuánticos",
                    explanation = "Los electrones emiten o absorben fotones de frecuencia específica (E = h·f) al cambiar de nivel de energía."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_4_evolucion_sistemas",
                    connectionTitle = "Bioelectricidad en neuronas",
                    explanation = "Los impulsos nerviosos son diferencias de potencial eléctrico (voltaje) generadas por flujos de iones Na⁺ y K⁺."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica con una analogía cotidiana por qué conectar más aparatos en paralelo reduce la resistencia total y aumenta la corriente que sale del enchufe.",
                expectedKeywords = listOf("paralelo", "camino", "corriente", "resistencia", "voltaje"),
                rubricChecks = listOf(
                    "Expliqué que cada rama nueva abre un camino adicional para el paso de carga",
                    "Señalé que el voltaje se mantiene igual en cada rama",
                    "Conecté esto con la sobrecarga de un enchufe si conectas demasiados aparatos"
                ),
                modelSummary = "Agregar resistencias en paralelo es como abrir más carriles en una caseta de peaje: el voltaje (empuje) es el mismo en cada carril, pero al haber más caminos simultáneos disminuye la resistencia total y circula más corriente total desde la fuente."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_phys4_1",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Qué magnitud es igual en todos los componentes conectados en serie vs en paralelo?",
                    back = "En SERIE: misma corriente (I).\nEn PARALELO: mismo voltaje (V).",
                    hint = "Un solo tubo comparte caudal; ramas conectadas a los mismos dos nodos comparten presión.",
                    tags = listOf("circuitos")
                ),
                StudyFlashcard(
                    id = "fc_phys4_2",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    front = "¿Por qué el sonido no se propaga en el espacio exterior pero la luz sí?",
                    back = "El sonido es una onda mecánica longitudinal que requiere un medio material con partículas; la luz es una onda electromagnética que se propaga en el vacío.",
                    hint = "Compara ondas mecánicas con electromagnéticas.",
                    tags = listOf("ondas")
                ),
                StudyFlashcard(
                    id = "fc_phys4_3",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    front = "Si una onda de sonido viaja a 340 m/s con frecuencia 170 Hz, ¿cuál es su longitud de onda λ?",
                    back = "λ = v / f = 340 / 170 = 2 metros.",
                    hint = "Despeja λ de v = λ · f.",
                    tags = listOf("ondas", "frecuencia")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_phys4_1",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Un foco tiene una resistencia de 24 Ω y se conecta a 12 V. ¿Qué corriente (en Amperes) circula por él?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 0.5,
                        tolerance = 0.01,
                        unit = "A",
                        acceptedTextVariants = listOf("1/2", "0.5", "0,5"),
                        placeholder = "Corriente en A"
                    ),
                    hint1 = "Usa la Ley de Ohm: I = V / R.",
                    hint2 = "12 / 24 = 0.5.",
                    solutionExplanation = "I = 12 V / 24 Ω = 0.5 A.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys4_2",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Dos resistencias iguales de 10 Ω se conectan en paralelo. ¿Cuál es su resistencia equivalente (en Ω)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5.0,
                        tolerance = 0.05,
                        unit = "Ω",
                        placeholder = "Resistencia en Ω"
                    ),
                    hint1 = "Dos resistencias idénticas en paralelo reducen la resistencia a la mitad.",
                    hint2 = "1/R = 1/10 + 1/10 = 2/10 → R = 5 Ω.",
                    solutionExplanation = "R_eq = (10 × 10) / (10 + 10) = 100 / 20 = 5 Ω.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_phys4_3",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "¿Qué onda electromagnética tiene MAYOR frecuencia (y por tanto mayor energía por fotón)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Ondas de radio", "Microondas", "Luz infrarroja", "Rayos ultravioleta (UV)"),
                        correctIndex = 3,
                        distractorExplanations = listOf(
                            "Las ondas de radio tienen la longitud de onda más larga y menor frecuencia.",
                            "Microondas tienen menor frecuencia que la luz visible y el UV.",
                            "El infrarrojo tiene menor frecuencia que la luz visible.",
                            "Correcto: el orden creciente de frecuencia es Radio < Microondas < IR < Visible < UV < Rayos X < Gamma."
                        )
                    ),
                    hint1 = "Recuerda qué radiación puede causar quemaduras solares por su mayor energía.",
                    hint2 = "Ultravioleta está más allá del violeta (mayor frecuencia que la luz visible).",
                    solutionExplanation = "Los rayos UV tienen mayor frecuencia y menor longitud de onda que el infrarrojo, microondas y radio.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_phys4_4",
                    unitId = "phys_4_electricidad_ondas",
                    subjectId = SubjectId.PHYSICS,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena estas ondas electromagnéticas de MENOR a MAYOR frecuencia.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Ondas de radio",
                            "Luz infrarroja",
                            "Luz visible",
                            "Rayos X"
                        ),
                        instruction = "Ordena de menor energía/frecuencia a mayor energía/frecuencia"
                    ),
                    hint1 = "Empieza por las de longitud de onda más larga (telecomunicaciones).",
                    hint2 = "Los rayos X son radiación ionizante de muy alta frecuencia.",
                    solutionExplanation = "El espectro en orden creciente de frecuencia es: Radio → Infrarrojo → Visible → Rayos X.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        )
    )
}
