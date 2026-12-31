package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object ChemistryCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "chem_1_atomo_periodica",
            subjectId = SubjectId.CHEMISTRY,
            order = 1,
            title = "Estructura Atómica y Tabla Periódica",
            subtitle = "Protones, isótopos, configuración electrónica y tendencias periódicas",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La tabla periódica no es una lista para memorizar: es un mapa predictivo. La columna (grupo) revela los electrones de valencia, y ellos dictan casi toda la personalidad química de un elemento.",
            sections = listOf(
                LessonSection(
                    title = "Identidad del átomo: Z, A, isótopos e iones",
                    body = "El número atómico Z (protones) define de qué elemento se trata: cambiar protones cambia de elemento. El número másico A = protones + neutrones. Los isótopos tienen igual Z pero distinto número de neutrones; los iones ganan electrones (aniones, carga -) o los pierden (cationes, carga +).",
                    formulaOrKey = "Z = p⁺   |   A = p⁺ + n⁰   |   Carga = p⁺ - e⁻",
                    formulaExplanation = "Ejemplo: el ion Mg²⁺ (Z = 12) tiene 12 protones y 10 electrones."
                ),
                LessonSection(
                    title = "Configuración electrónica y regla de Aufbau",
                    body = "Los electrones ocupan orbitales (s: 2e⁻, p: 6e⁻, d: 10e⁻, f: 14e⁻) desde la menor energía hacia arriba siguiendo la regla de las diagonales: 1s, 2s, 2p, 3s, 3p, 4s, 3d, 4p...",
                    formulaOrKey = "Ejemplo O (Z=8): 1s² 2s² 2p⁴  →  6 electrones de valencia (Grupo 16)",
                    formulaExplanation = "Los electrones de valencia son los de la capa más externa (mayor nivel n); participan en los enlaces químicos."
                ),
                LessonSection(
                    title = "Tendencias periódicas: radio, ionización y electronegatividad",
                    body = "Al avanzar hacia la derecha en un periodo aumenta la carga nuclear efectiva y los electrones se atraen más fuerte: el radio atómico DISMINUYE, mientras la energía de ionización y la electronegatividad AUMENTAN. Al bajar en un grupo se añaden capas nuevas: el radio AUMENTA y la electronegatividad DISMINUYE.",
                    formulaOrKey = "Electronegatividad crece ↗ (Flúor es el más electronegativo: 3.98)",
                    formulaExplanation = "Explora los elementos y sus capas de Bohr en el Laboratorio de Química."
                )
            ),
            workedExample = WorkedExample(
                problem = "Determina protones, neutrones, electrones y configuración electrónica del ion ²³₁₁Na⁺.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica Z (protones) y A (masa) a partir de la notación ²³₁₁Na⁺.",
                        resolution = "Z = 11 protones   |   A = 23",
                        reasoning = "El subíndice indica protones y el superíndice izquierdo indica p⁺ + n⁰."
                    ),
                    WorkedStep(
                        prompt = "Calcula neutrones (A - Z) y electrones considerando la carga +1.",
                        resolution = "Neutrones = 23 - 11 = 12   |   Electrones = 11 - 1 = 10",
                        reasoning = "Carga +1 significa que perdió 1 electrón negativo."
                    ),
                    WorkedStep(
                        prompt = "Escribe la configuración electrónica de esos 10 electrones.",
                        resolution = "1s² 2s² 2p⁶ (idéntica a la del gas noble Neón)",
                        reasoning = "Por eso el sodio cede tan fácilmente 1 electrón: alcanza octeto estable."
                    )
                ),
                finalAnswer = "11 p⁺, 12 n⁰, 10 e⁻  |  1s² 2s² 2p⁶"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que un catión (+) ganó electrones",
                    wrongThinking = "Ver el signo '+' en Ca²⁺ y sumar 2 electrones.",
                    whyItFails = "Los electrones tienen carga NEGATIVA; perder negativos deja exceso positivo.",
                    correctApproach = "Catión (+) = perdió electrones; Anión (-) = ganó electrones."
                ),
                CommonMistake(
                    trapTitle = "Pensar que el radio atómico crece hacia la derecha",
                    wrongThinking = "Más protones y electrones en el mismo periodo implica un átomo más grande.",
                    whyItFails = "Se agregan en la MISMA capa, pero el núcleo tiene más protones jalando más fuerte hacia adentro.",
                    correctApproach = "El radio crece hacia abajo y hacia la izquierda (el Francio/Cesio son enormes)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_4_electricidad_ondas",
                    connectionTitle = "Fuerza electrostática y espectros",
                    explanation = "La atracción entre protones y electrones obedece la ley eléctrica y las transiciones entre niveles emiten luz."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_1_celula",
                    connectionTitle = "CHONPS: los elementos de la vida",
                    explanation = "Carbono, Hidrógeno, Oxígeno, Nitrógeno, Fósforo y Azufre dominan la biología por su valencia y versatilidad."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué los elementos del mismo grupo (columna) reaccionan de forma parecida y por qué el tamaño del átomo disminuye al moverse a la derecha.",
                expectedKeywords = listOf("valencia", "grupo", "protones", "nucleo", "radio", "capa"),
                rubricChecks = listOf(
                    "Conecté grupo con igual número de electrones de valencia",
                    "Expliqué que en un mismo periodo no se añaden capas nuevas, pero sí más protones",
                    "Mencioné la mayor atracción del núcleo encogiendo el radio"
                ),
                modelSummary = "Los elementos de un mismo grupo tienen la misma cantidad de electrones en su última capa (valencia), que son los que participan en reacciones químicas. Al avanzar a la derecha en una fila, los electrones entran en la misma capa pero el núcleo suma más protones, atrayendo la nube electrónica con más fuerza y reduciendo el radio."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_chem1_1",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Qué son los isótopos de un elemento?",
                    back = "Átomos del mismo elemento (igual número de protones Z) pero distinto número de neutrones (y por tanto distinto número másico A). Ej: Carbono-12 y Carbono-14.",
                    hint = "Iso = igual; mismo lugar en la tabla periódica.",
                    tags = listOf("átomo", "isótopos")
                ),
                StudyFlashcard(
                    id = "fc_chem1_2",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Cuántos electrones caben como máximo en los subniveles s, p, d y f?",
                    back = "s: 2  |  p: 6  |  d: 10  |  f: 14",
                    hint = "Cada orbital admite 2 electrones; hay 1, 3, 5 y 7 orbitales respectivamente.",
                    tags = listOf("orbitales")
                ),
                StudyFlashcard(
                    id = "fc_chem1_3",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Por qué los gases nobles (Grupo 18) son tan estables y poco reactivos?",
                    back = "Porque tienen su última capa electrónica completa (octeto, o dueto en el Helio), con mínima tendencia a ganar o perder electrones.",
                    hint = "Configuración ns² np⁶.",
                    tags = listOf("tabla periódica")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_chem1_1",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Un átomo de fósforo tiene Z = 15 y A = 31. ¿Cuántos neutrones tiene en su núcleo?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 16.0,
                        tolerance = 0.01,
                        unit = "neutrones",
                        placeholder = "Número de neutrones"
                    ),
                    hint1 = "Recuerda que A = protones + neutrones.",
                    hint2 = "Resta 31 - 15.",
                    solutionExplanation = "n⁰ = A - Z = 31 - 15 = 16 neutrones.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem1_2",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuántos electrones tiene el anión óxido O²⁻ si el oxígeno tiene Z = 8?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 10.0,
                        tolerance = 0.01,
                        unit = "electrones",
                        placeholder = "Electrones"
                    ),
                    hint1 = "Una carga -2 indica exceso de 2 cargas negativas.",
                    hint2 = "8 + 2 = 10.",
                    solutionExplanation = "El oxígeno neutro tiene 8 electrones; al ganar 2 electrones forma O²⁻ con 10 electrones.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_chem1_3",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál de los siguientes elementos tiene MAYOR electronegatividad?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Sodio (Na)", "Carbono (C)", "Flúor (F)", "Cloro (Cl)"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "El sodio es un metal alcalino con muy baja electronegatividad (cede electrones).",
                            "El carbono tiene electronegatividad intermedia (2.55).",
                            "Correcto: el Flúor está arriba a la derecha (sin contar gases nobles) y es el elemento más electronegativo (3.98).",
                            "El cloro está debajo del flúor; tiene una capa más y menor electronegatividad (3.16)."
                        )
                    ),
                    hint1 = "La electronegatividad crece hacia arriba y hacia la derecha.",
                    hint2 = "Excluye los gases nobles.",
                    solutionExplanation = "El Flúor (Grupo 17, Periodo 2) tiene la mayor atracción por electrones de enlace en toda la tabla periódica.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_chem1_4",
                    unitId = "chem_1_atomo_periodica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Ordena los subniveles en el orden correcto de llenado electrónico (Aufbau).",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf("1s", "2s", "2p", "3s", "3p", "4s")
                    ),
                    hint1 = "Llena primero nivel 1, luego nivel 2, luego 3s y 3p.",
                    hint2 = "El 4s tiene ligeramente menor energía que el 3d.",
                    solutionExplanation = "El orden de Aufbau para los primeros 20 electrones es 1s → 2s → 2p → 3s → 3p → 4s.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "chem_2_enlaces",
            subjectId = SubjectId.CHEMISTRY,
            order = 2,
            title = "Enlace Químico y Nomenclatura",
            subtitle = "Iónico, covalente polar/apolar, fuerzas intermoleculares e IUPAC",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "Los átomos se enlazan para bajar su energía potencial y completar su capa de valencia. El tipo de enlace explica por qué la sal forma cristales quebradizos, el agua es líquida y el cobre conduce electricidad.",
            sections = listOf(
                LessonSection(
                    title = "Iónico vs Covalente vs Metálico",
                    body = "Enlace IÓNICO (metal + no metal, ΔEN ≥ 1.7): transferencia de electrones creando cationes y aniones en redes cristalinas; conducen electricidad fundidos o disueltos. Enlace COVALENTE (no metal + no metal): comparten pares de electrones (polar si ΔEN ≠ 0 asimétrico, apolar si se reparten igual). Enlace METÁLICO: 'mar de electrones' deslocalizados que explica brillo, ductilidad y conductividad.",
                    formulaOrKey = "NaCl (iónico)  |  H₂O (covalente polar)  |  O₂ (covalente apolar)  |  Fe (metálico)",
                    formulaExplanation = "Los puentes de hidrógeno (H unido a F, O o N) explican el altísimo punto de ebullición del agua y la doble hélice del ADN."
                ),
                LessonSection(
                    title = "Números de oxidación y nomenclatura básica",
                    body = "En todo compuesto neutro, la suma de los estados de oxidación es cero. Reglas rápidas: O suele ser -2 (salvo peróxidos -1), H es +1 con no metales, metales alcalinos +1 y alcalinotérreos +2.",
                    formulaOrKey = "Óxido: metal/no metal + O | Hidróxido: metal + OH⁻ | Ácido: H + anión | Sal: catión + anión",
                    formulaExplanation = "En nomenclatura Stock se indica la valencia variable entre paréntesis romanos: Fe₂O₃ es óxido de hierro (III)."
                ),
                LessonSection(
                    title = "Polaridad molecular y regla 'lo semejante disuelve a lo semejante'",
                    body = "Una molécula puede tener enlaces polares y ser globalmente APOLAR si es simétrica (como CO₂, lineal: los dipolos se cancelan). El agua (angular) es muy polar, por eso disuelve sales y azúcares, pero repele aceites apolares.",
                    formulaOrKey = "CO₂ (lineal → apolar)   vs   H₂O (angular → polar)",
                    formulaExplanation = "Los pares solitarios sobre el oxígeno doblan la molécula de agua (~104.5°)."
                )
            ),
            workedExample = WorkedExample(
                problem = "Determina el número de oxidación del azufre (S) en el ácido sulfúrico H₂SO₄.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Asigna los estados de oxidación conocidos a H y O.",
                        resolution = "H = +1   |   O = -2",
                        reasoning = "Son los valores estándar en oxoácidos."
                    ),
                    WorkedStep(
                        prompt = "Plantea la suma neutra igualada a cero.",
                        resolution = "2(+1) + S + 4(-2) = 0  →  2 + S - 8 = 0",
                        reasoning = "La molécula H₂SO₄ no tiene carga neta."
                    ),
                    WorkedStep(
                        prompt = "Despeja el estado de oxidación del azufre.",
                        resolution = "S = +6",
                        reasoning = "Por eso se llama ácido sulfúrICO (estado máximo +6 del grupo 16)."
                    )
                ),
                finalAnswer = "Estado de oxidación de S = +6"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que un compuesto iónico conduce electricidad en estado sólido",
                    wrongThinking = "Como NaCl tiene iones, un cristal seco de sal conduce corriente.",
                    whyItFails = "En estado sólido los iones están atrapados rígidamente en la red y no pueden desplazarse.",
                    correctApproach = "Los compuestos iónicos solo conducen cuando sus iones quedan libres (disueltos en agua o fundidos)."
                ),
                CommonMistake(
                    trapTitle = "Asumir que todo enlace polar produce una molécula polar",
                    wrongThinking = "Como C=O es polar, el CO₂ debe ser polar.",
                    whyItFails = "En O=C=O los dos vectores dipolo tiran igual en sentidos opuestos y se anulan.",
                    correctApproach = "Evalúa siempre la geometría molecular además de la polaridad de cada enlace."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_3_genetica",
                    connectionTitle = "Puentes de hidrógeno en el ADN",
                    explanation = "Las dos hebras del ADN se unen por puentes de hidrógeno: suficientemente fuertes para estabilidad, pero débiles para abrirse al replicarse."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_2_climas_biomas",
                    connectionTitle = "El agua como regulador climático",
                    explanation = "Los puentes de hidrógeno dan al agua su enorme calor específico, moderando las temperaturas costeras del planeta."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué el agua y el aceite no se mezclan y por qué la sal de mesa se disuelve en agua pero no en aceite.",
                expectedKeywords = listOf("polar", "apolar", "agua", "iones", "enlaces", "disuelve"),
                rubricChecks = listOf(
                    "Expliqué que el agua es una molécula polar (dipolo) y el aceite es apolar",
                    "Relacioné la atracción entre el agua polar y los iones Na⁺/Cl⁻",
                    "Mencioné la regla de que lo semejante disuelve a lo semejante"
                ),
                modelSummary = "El agua es polar (tiene polo parcialmente positivo y negativo), lo que le permite rodear y separar los iones positivos y negativos de la sal. El aceite es apolar y no puede interactuar eléctricamente con el agua, por lo que las moléculas de agua se atraen entre sí y excluyen al aceite."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_chem2_1",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Entre qué átomos se forman los puentes de hidrógeno más fuertes?",
                    back = "Cuando el Hidrógeno está unido covalentemente a Flúor (F), Oxígeno (O) o Nitrógeno (N).",
                    hint = "Regla mnemotécnica: FON.",
                    tags = listOf("intermoleculares")
                ),
                StudyFlashcard(
                    id = "fc_chem2_2",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Cómo se nombra Fe₂O₃ en nomenclatura Stock?",
                    back = "Óxido de hierro (III), porque 2·Fe + 3(-2) = 0 → Fe = +3.",
                    hint = "Calcula primero el estado de oxidación del hierro.",
                    tags = listOf("nomenclatura")
                ),
                StudyFlashcard(
                    id = "fc_chem2_3",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Por qué el CO₂ es apolar aunque sus enlaces C=O son polares?",
                    back = "Por su geometría lineal simétrica (180°): los dos momentos dipolares iguales apuntan en sentidos opuestos y se cancelan.",
                    hint = "Piensa en dos personas con igual fuerza jalando una cuerda en direcciones opuestas.",
                    tags = listOf("geometría", "polaridad")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_chem2_1",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál es el número de oxidación del nitrógeno (N) en el ácido nítrico HNO₃?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5.0,
                        tolerance = 0.01,
                        unit = "",
                        acceptedTextVariants = listOf("+5", "5"),
                        placeholder = "Estado de oxidación"
                    ),
                    hint1 = "Usa H = +1 y O = -2.",
                    hint2 = "+1 + N + 3(-2) = 0.",
                    solutionExplanation = "1 + N - 6 = 0 → N = +5.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem2_2",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Qué tipo de enlace predomina en el cloruro de magnesio (MgCl₂)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Covalente apolar", "Covalente polar", "Iónico", "Metálico"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "El covalente apolar ocurre entre no metales iguales o de electronegatividad casi idéntica.",
                            "Aquí tenemos un metal alcalinotérreo (Mg) y un halógeno no metal (Cl).",
                            "Correcto: el Mg cede 2 electrones a dos átomos de Cl formando Mg²⁺ y 2 Cl⁻.",
                            "El enlace metálico ocurre únicamente entre átomos metálicos."
                        )
                    ),
                    hint1 = "Identifica si Mg y Cl son metales o no metales.",
                    hint2 = "Metal + no metal suele formar enlace iónico.",
                    solutionExplanation = "Mg (metal) transfiere electrones a Cl (no metal) creando un compuesto iónico cristalino.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_chem2_3",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Por qué el agua (H₂O, masa molar 18 g/mol) hierve a 100 °C mientras el metano (CH₄, 16 g/mol) es gas a temperatura ambiente?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Porque el agua tiene enlaces iónicos",
                            "Por la presencia de puentes de hidrógeno entre moléculas de agua",
                            "Porque el metano es más pesado",
                            "Porque el oxígeno es un metal"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Los enlaces internos del agua son covalentes polares.",
                            "Correcto: los puentes de hidrógeno requieren mucha energía térmica para separarse.",
                            "De hecho tienen masas molares muy parecidas (18 vs 16 g/mol).",
                            "El oxígeno es un no metal."
                        )
                    ),
                    hint1 = "Compara las fuerzas intermoleculares de H₂O frente a CH₄ (apolar).",
                    hint2 = "Recuerda la regla F, O, N con hidrógeno.",
                    solutionExplanation = "Los puentes de hidrógeno mantienen fuertemente cohesionadas las moléculas de agua, elevando su punto de ebullición.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_chem2_4",
                    unitId = "chem_2_enlaces",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena estos enlaces/interacciones del MÁS DÉBIL al MÁS FUERTE.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Fuerzas de dispersión de London (entre moléculas apolares)",
                            "Puente de hidrógeno (intermolecular)",
                            "Enlace covalente o iónico (intramolecular)"
                        ),
                        instruction = "Ordena de menor fuerza a mayor fuerza"
                    ),
                    hint1 = "Las interacciones entre moléculas son más débiles que los enlaces dentro de la molécula.",
                    hint2 = "El puente de hidrógeno es más fuerte que London pero más débil que un enlace covalente.",
                    solutionExplanation = "London < Puente de hidrógeno < Enlace covalente/iónico.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "chem_3_estequiometria",
            subjectId = SubjectId.CHEMISTRY,
            order = 3,
            title = "El Mol, Balanceo y Estequiometría",
            subtitle = "Conservación de la masa, reactivo limitante y concentraciones",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 30,
            bigIdea = "La estequiometría es la receta exacta de la química: como los átomos no se comparan en gramos sino en cantidades contables, el MOL es el puente entre el mundo microscópico y la balanza del laboratorio.",
            sections = listOf(
                LessonSection(
                    title = "El Mol y la Masa Molar",
                    body = "Un mol es simplemente una 'docena gigante': 6.022 × 10²³ partículas (número de Avogadro). La masa de 1 mol de una sustancia en gramos (g/mol) coincide numéricamente con su masa molecular en uma.",
                    formulaOrKey = "n = m / M   |   N_partículas = n · N_A   |   N_A = 6.022 × 10²³",
                    formulaExplanation = "Usa la Calculadora de Masa Molar en el Laboratorio de Química para verificar cualquier fórmula al instante."
                ),
                LessonSection(
                    title = "Balanceo de ecuaciones (Ley de Lavoisier)",
                    body = "La materia no se crea ni se destruye: debe haber el mismo número de átomos de cada elemento en reactivos y productos. Solo puedes modificar COEFICIENTES (delante de la fórmula), jamás los subíndices.",
                    formulaOrKey = "2 H₂ + O₂ → 2 H₂O   (2 moles H₂ reaccionan con 1 mol O₂)",
                    formulaExplanation = "Truco de tanteo: balancea primero metales, luego no metales, después hidrógeno y al final oxígeno."
                ),
                LessonSection(
                    title = "Reactivo limitante y Molaridad (M)",
                    body = "El reactivo limitante es el ingrediente que se acaba primero y fija el tope máximo de producto (como tener 10 rebanadas de pan y 2 de queso: solo haces 2 sándwiches). En disoluciones, la molaridad mide moles de soluto por litro de disolución.",
                    formulaOrKey = "M = n_soluto / V_disolución (L)   |   C₁·V₁ = C₂·V₂ (dilución)",
                    formulaExplanation = "Para hallar el limitante, divide los moles disponibles de cada reactivo entre su coeficiente estequiométrico; el menor es el limitante."
                )
            ),
            workedExample = WorkedExample(
                problem = "En la reacción 2 H₂ + O₂ → 2 H₂O, ¿cuántos gramos de agua (M = 18 g/mol) se producen a partir de 6 g de H₂ (M = 2 g/mol) con exceso de O₂?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Convierte los gramos de H₂ a moles usando n = m / M.",
                        resolution = "n(H₂) = 6 g / (2 g/mol) = 3 moles de H₂",
                        reasoning = "Nunca pases directamente de gramos de una sustancia a gramos de otra sin cruzar el puente de los moles."
                    ),
                    WorkedStep(
                        prompt = "Usa la proporción estequiométrica de la ecuación balanceada.",
                        resolution = "2 mol H₂ → 2 mol H₂O (relación 1:1)  ⇒  3 mol H₂ producen 3 mol H₂O",
                        reasoning = "Los coeficientes indican proporciones molares, no de masa."
                    ),
                    WorkedStep(
                        prompt = "Convierte los moles de agua a gramos multiplicando por su masa molar (18 g/mol).",
                        resolution = "m(H₂O) = 3 mol × 18 g/mol = 54 g de H₂O",
                        reasoning = "Además se consumieron 1.5 mol de O₂ = 48 g; nota que 6 g + 48 g = 54 g (Lavoisier cumplido)."
                    )
                ),
                finalAnswer = "54 g de H₂O"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Cambiar los subíndices al balancear",
                    wrongThinking = "Escribir H₂ + O₂ → H₂O₂ para que cuadren los oxígenos.",
                    whyItFails = "Cambiaste agua (H₂O) por agua oxigenada (H₂O₂), ¡una sustancia totalmente distinta!",
                    correctApproach = "Ajusta únicamente coeficientes delante de cada compuesto: 2 H₂ + O₂ → 2 H₂O."
                ),
                CommonMistake(
                    trapTitle = "Elegir como reactivo limitante al que tiene menor masa en gramos",
                    wrongThinking = "Si hay 10 g de A y 20 g de B, A es el limitante.",
                    whyItFails = "B podría tener una masa molar enorme y representar muchos menos moles que A.",
                    correctApproach = "Convierte siempre a moles y divide entre el coeficiente balanceado."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_1_algebra",
                    connectionTitle = "Proporcionalidad y sistemas lineales",
                    explanation = "Cada ecuación química balanceada es un sistema de conservación de átomos resoluble algebraicamente."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_2_metabolismo_mitosis",
                    connectionTitle = "Estequiometría de la respiración celular",
                    explanation = "C₆H₁₂O₆ + 6 O₂ → 6 CO₂ + 6 H₂O muestra exactamente cuántos moles de oxígeno requiere tu cuerpo por mol de glucosa."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué los químicos inventaron el concepto de 'mol' en lugar de hacer cálculos directamente en gramos.",
                expectedKeywords = listOf("mol", "atomos", "masa", "proporcion", "reaccion", "contar"),
                rubricChecks = listOf(
                    "Expliqué que átomos distintos pesan distinto (ej. un átomo de O pesa 16 veces uno de H)",
                    "Aclaré que las reacciones ocurren átomo por átomo (en conteos), no gramo por gramo",
                    "Definí el mol como un paquete fijo de partículas que conecta conteo con balanza"
                ),
                modelSummary = "Las reacciones químicas combinan átomos en proporciones numéricas (como 2 H por 1 O), pero los átomos de distintos elementos tienen masas muy diferentes. El mol actúa como una 'docena gigante' que permite contar cantidades exactas de moléculas simplemente pesándolas en una balanza."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_chem3_1",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Cuál es la masa molar del CO₂? (C = 12, O = 16)",
                    back = "12 + 2(16) = 44 g/mol.",
                    hint = "Suma la masa atómica de 1 carbono y 2 oxígenos.",
                    tags = listOf("masa molar")
                ),
                StudyFlashcard(
                    id = "fc_chem3_2",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Cómo se define la molaridad (M) de una disolución?",
                    back = "M = moles de soluto / litros de disolución (mol/L).",
                    hint = "Recuerda convertir mililitros a litros dividiendo entre 1000.",
                    tags = listOf("disoluciones")
                ),
                StudyFlashcard(
                    id = "fc_chem3_3",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Qué es el reactivo limitante?",
                    back = "El reactivo que se consume por completo primero durante una reacción, deteniendo la formación de más producto.",
                    hint = "Es el cuello de botella de la receta química.",
                    tags = listOf("reactivo limitante")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_chem3_1",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuántos moles hay en 90 gramos de agua (H₂O, M = 18 g/mol)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 5.0,
                        tolerance = 0.05,
                        unit = "mol",
                        placeholder = "Moles"
                    ),
                    hint1 = "Usa n = masa / masa molar.",
                    hint2 = "90 / 18.",
                    solutionExplanation = "n = 90 g / 18 g/mol = 5 moles.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem3_2",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si disuelves 2 moles de NaCl en agua hasta completar 500 mL de disolución, ¿cuál es su molaridad (en mol/L)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 4.0,
                        tolerance = 0.05,
                        unit = "M",
                        placeholder = "Molaridad"
                    ),
                    hint1 = "Convierte 500 mL a litros: 0.5 L.",
                    hint2 = "M = 2 mol / 0.5 L.",
                    solutionExplanation = "M = 2 / 0.5 = 4 M.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem3_3",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.AVANZADO,
                    prompt = "Para N₂ + 3 H₂ → 2 NH₃, si tienes 2 moles de N₂ y 3 moles de H₂, ¿cuántos moles de amoniaco (NH₃) se forman como máximo?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 2.0,
                        tolerance = 0.01,
                        unit = "mol",
                        placeholder = "Moles de NH₃"
                    ),
                    hint1 = "Identifica el reactivo limitante: 2 mol N₂ necesitarían 6 mol H₂, pero solo tienes 3 mol H₂.",
                    hint2 = "H₂ es limitante: 3 mol H₂ producen exactamente 2 mol NH₃.",
                    solutionExplanation = "El hidrógeno se agota primero (3/3 = 1 ciclo vs 2/1 = 2 ciclos de N₂), produciendo máximo 2 moles de NH₃.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                ),
                PracticeQuestion(
                    id = "q_chem3_4",
                    unitId = "chem_3_estequiometria",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena la ruta estándar para resolver un problema estequiométrico masa-masa (A → B).",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Balancear correctamente la ecuación química",
                            "Convertir los gramos del reactivo A a moles usando su masa molar",
                            "Aplicar la razón molar (coeficientes) para hallar moles del producto B",
                            "Convertir los moles de B a gramos usando la masa molar de B"
                        )
                    ),
                    hint1 = "Primero verifica la ecuación balanceada.",
                    hint2 = "Gramos A → Moles A → Moles B → Gramos B.",
                    solutionExplanation = "Ese puente de 4 pasos (Balanceo → Moles A → Razón molar → Gramos B) resuelve toda estequiometría clásica.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "chem_4_acidos_organica",
            subjectId = SubjectId.CHEMISTRY,
            order = 4,
            title = "Ácidos, Bases y Química del Carbono",
            subtitle = "Escala pH, neutralización, hidrocarburos y grupos funcionales",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 25,
            bigIdea = "Los ácidos donan protones (H⁺) y las bases los aceptan en una escala logarítmica de pH. Mientras tanto, la capacidad del carbono para formar 4 enlaces covalentes crea el armazón de toda la química orgánica y biológica.",
            sections = listOf(
                LessonSection(
                    title = "Teoría de Brønsted-Lowry y escala de pH",
                    body = "Un ácido dona protones H⁺ y una base los acepta. En agua a 25 °C, pH < 7 es ácido, pH = 7 es neutro y pH > 7 es básico (alcalino). Al mezclar un ácido con una base ocurre una neutralización: Ácido + Base → Sal + Agua.",
                    formulaOrKey = "pH = -log₁₀[H⁺]   |   pH + pOH = 14   |   HCl + NaOH → NaCl + H₂O",
                    formulaExplanation = "Una solución con pH 3 es 100 veces más ácida que una de pH 5 (10² = 100), no solo 'un poco más'."
                ),
                LessonSection(
                    title = "Tetravalencia del carbono e hidrocarburos",
                    body = "El carbono tiene 4 electrones de valencia y forma 4 enlaces covalentes (simples, dobles o triples), pudiendo crear cadenas largas y anillos. Alcanos (enlaces simples, CₙH₂ₙ₊₂), Alquenos (doble enlace, CₙH₂ₙ) y Alquinos (triple enlace, CₙH₂ₙ₋₂).",
                    formulaOrKey = "Prefijos: met-(1), et-(2), prop-(3), but-(4), pent-(5), hex-(6)",
                    formulaExplanation = "Los isómeros tienen la misma fórmula molecular pero distinta estructura y propiedades."
                ),
                LessonSection(
                    title = "Grupos funcionales clave",
                    body = "Son los 'accesorios reactivos' pegados al esqueleto de carbono que definen el comportamiento de una molécula orgánica: alcoholes (-OH), aldehídos (-CHO), cetonas (-CO-), ácidos carboxílicos (-COOH), aminas (-NH₂) y ésteres (-COO-).",
                    formulaOrKey = "Alcohol (-OH) | Ácido carboxílico (-COOH) | Amina (-NH₂) | Cetona (R-CO-R')",
                    formulaExplanation = "Los aminoácidos que forman tus proteínas contienen justamente un grupo amino (-NH₂) y un ácido carboxílico (-COOH)."
                )
            ),
            workedExample = WorkedExample(
                problem = "Calcula el pH de una disolución de ácido clorhídrico (ácido fuerte) con concentración [H⁺] = 0.001 M.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Expresa la concentración en notación científica base 10.",
                        resolution = "[H⁺] = 0.001 M = 1 × 10⁻³ M",
                        reasoning = "Escribir potencias de 10 hace trivial el logaritmo base 10."
                    ),
                    WorkedStep(
                        prompt = "Aplica pH = -log₁₀[H⁺].",
                        resolution = "pH = -log₁₀(10⁻³) = -(-3) = 3",
                        reasoning = "El logaritmo base 10 de 10⁻³ es -3, y el signo menos inicial lo vuelve positivo."
                    ),
                    WorkedStep(
                        prompt = "Clasifica la solución y halla su pOH.",
                        resolution = "pH = 3 (< 7, fuertemente ácido)  |  pOH = 14 - 3 = 11",
                        reasoning = "A 25 °C siempre se cumple pH + pOH = 14."
                    )
                ),
                finalAnswer = "pH = 3 (ácido)  |  pOH = 11"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Pensar que pH 2 es solo el doble de ácido que pH 4",
                    wrongThinking = "Tratar el pH como una escala lineal.",
                    whyItFails = "El pH es logarítmico base 10: cada unidad representa un factor de 10.",
                    correctApproach = "De pH 4 a pH 2 hay 2 unidades → 10² = 100 veces mayor concentración de H⁺."
                ),
                CommonMistake(
                    trapTitle = "Poner 5 enlaces a un carbono en fórmulas orgánicas",
                    wrongThinking = "Escribir CH₃=CH₂ en lugar de CH₂=CH₂.",
                    whyItFails = "El carbono es tetravalente: la suma de enlaces (simples + 2×dobles) en cada C debe ser exactamente 4.",
                    correctApproach = "Cuenta siempre 4 rayitas alrededor de cada átomo de carbono."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_4_precalculo",
                    connectionTitle = "Logaritmos en el pH",
                    explanation = "La definición pH = -log₁₀[H⁺] aplica directamente las leyes logarítmicas."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_1_celula",
                    connectionTitle = "Biomoléculas orgánicas",
                    explanation = "Carbohidratos, lípidos, proteínas y ADN son polímeros construidos sobre esqueletos de carbono y grupos funcionales."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica qué pasa cuando baja el pH de un océano o lago en 1 unidad y por qué el carbono es tan especial para formar moléculas complejas.",
                expectedKeywords = listOf("logaritmica", "diez", "acido", "carbono", "cuatro", "enlaces"),
                rubricChecks = listOf(
                    "Expliqué que bajar 1 punto de pH multiplica por 10 la acidez ([H⁺])",
                    "Destacué la tetravalencia del carbono (4 enlaces covalentes estables)",
                    "Mencioné que permite cadenas, ramificaciones, anillos y enlaces múltiples"
                ),
                modelSummary = "Como el pH es logarítmico, bajar 1 unidad significa multiplicar por 10 la concentración de iones H⁺ ácidos, un cambio drástico para la vida acuática. Por su parte, el carbono forma 4 enlaces covalentes fuertes consigo mismo y otros átomos, permitiendo diseñar una variedad casi infinita de moléculas orgánicas."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_chem4_1",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Cuántas veces más concentración de H⁺ tiene un jugo de pH 3 que un café de pH 5?",
                    back = "100 veces más (10^(5-3) = 10² = 100).",
                    hint = "Cada unidad de pH es un factor de 10.",
                    tags = listOf("pH")
                ),
                StudyFlashcard(
                    id = "fc_chem4_2",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Qué grupo funcional identifica a un ácido carboxílico (como el ácido acético del vinagre)?",
                    back = "El grupo carboxilo: -COOH.",
                    hint = "Combina un carbonilo (=O) y un hidroxilo (-OH) en el mismo carbono.",
                    tags = listOf("orgánica")
                ),
                StudyFlashcard(
                    id = "fc_chem4_3",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    front = "¿Qué productos se forman en una reacción clásica de neutralización ácido-base?",
                    back = "Una sal y agua (H₂O).",
                    hint = "El H⁺ del ácido se junta con el OH⁻ de la base.",
                    tags = listOf("neutralización")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_chem4_1",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si una solución acuosa a 25 °C tiene [H⁺] = 1 × 10⁻⁴ M, ¿cuál es su pH?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 4.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Valor de pH"
                    ),
                    hint1 = "Usa pH = -log₁₀[H⁺].",
                    hint2 = "El exponente es -4.",
                    solutionExplanation = "pH = -log₁₀(10⁻⁴) = 4.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem4_2",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuántos átomos de hidrógeno tiene el alcano butano (4 carbonos, fórmula CₙH₂ₙ₊₂)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 10.0,
                        tolerance = 0.01,
                        unit = "hidrógenos",
                        placeholder = "Número de H"
                    ),
                    hint1 = "Sustituye n = 4 en 2n + 2.",
                    hint2 = "2(4) + 2 = 10.",
                    solutionExplanation = "El butano es C₄H₁₀: 2(4) + 2 = 10 átomos de hidrógeno.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_chem4_3",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "¿A qué familia orgánica pertenece la molécula CH₃-CH₂-OH (etanol)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Aldehído", "Alcohol", "Ácido carboxílico", "Alquino"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Los aldehídos terminan en -CHO.",
                            "Correcto: el grupo hidroxilo -OH unido a un carbono saturado define a los alcoholes.",
                            "Los ácidos carboxílicos llevan -COOH.",
                            "Los alquinos tienen un triple enlace carbono-carbono."
                        )
                    ),
                    hint1 = "Fíjate en el grupo funcional del extremo derecho (-OH).",
                    hint2 = "Su nombre termina en '-ol'.",
                    solutionExplanation = "El grupo -OH unido a cadena alquílica identifica a un alcohol.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_chem4_4",
                    unitId = "chem_4_acidos_organica",
                    subjectId = SubjectId.CHEMISTRY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena estas sustancias de la MÁS ÁCIDA a la MÁS BÁSICA (menor a mayor pH).",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Jugo gástrico (pH ≈ 2)",
                            "Café negro (pH ≈ 5)",
                            "Agua pura (pH = 7)",
                            "Jabón / bicarbonato (pH ≈ 9-10)"
                        )
                    ),
                    hint1 = "Recuerda que menor pH = más ácido.",
                    hint2 = "El agua pura está justo en medio (7).",
                    solutionExplanation = "pH 2 < pH 5 < pH 7 < pH 9-10.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        )
    )
}
