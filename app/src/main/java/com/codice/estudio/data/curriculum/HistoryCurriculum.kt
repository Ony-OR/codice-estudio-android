package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object HistoryCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "hist_1_antiguedad",
            subjectId = SubjectId.HISTORY,
            order = 1,
            title = "Civilizaciones Antiguas y Mundo Clásico",
            subtitle = "Revolución neolítica, civilizaciones fluviales, Grecia, Roma y Mesoamérica",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La historia no es una lista de fechas aisladas, sino una cadena de causas y estructuras: domesticar la agricultura generó excedentes, los excedentes crearon ciudades, leyes, escritura y Estados complejos en varios continentes.",
            sections = listOf(
                LessonSection(
                    title = "Del Neolítico a las civilizaciones hidráulicas",
                    body = "Hace ~10,000 años, la Revolución Neolítica (agricultura y ganadería) permitió el sedentarismo. Junto a grandes ríos fértiles nacieron los primeros Estados urbanos: Mesopotamia (Tigris y Éufrates, escritura cuneiforme y Código de Hammurabi), Egipto (Nilo), Valle del Indo y China (río Amarillo).",
                    formulaOrKey = "Agricultura → Excedentes → Especialización del trabajo → Ciudades, Escritura y Estado",
                    formulaExplanation = "La invención de la escritura (~3200 a.C.) marca convencionalmente el paso de la Prehistoria a la Historia."
                ),
                LessonSection(
                    title = "Grecia y Roma: pilares institucionales de Occidente",
                    body = "Las polis griegas (especialmente Atenas en el siglo V a.C.) desarrollaron la democracia directa (aunque limitada a varones ciudadanos libres), la filosofía racional y el teatro. Roma evolucionó de Monarquía a República (Senado, derecho civil) y luego Imperio, unificando el Mediterráneo mediante calzadas, latín y el Derecho Romano hasta la caída de Occidente en 476 d.C.",
                    formulaOrKey = "Grecia: polis, democracia y filosofía  |  Roma: República, Derecho Romano y latín (476 d.C.)",
                    formulaExplanation = "Las lenguas romances (español, francés, italiano, portugués) y gran parte de los códigos civiles actuales derivan de Roma."
                ),
                LessonSection(
                    title = "Grandes civilizaciones originarias de América",
                    body = "De forma completamente independiente, América desarrolló núcleos urbanos sobresalientes: en Mesoamérica los Olmecas ('cultura madre'), Teotihuacán, los Mayas (matemática con cero posicional y astronomía) y Mexicas/Aztecas (Tenochtitlán y chinampas); en los Andes, Chavín y el Tahuantinsuyo Inca (caminos Qhapaq Ñan, quipus y terrazas agrícolas).",
                    formulaOrKey = "Mesoamérica (Olmeca → Teotihuacán/Maya → Mexica)  |  Andes (Chavín → Inca)",
                    formulaExplanation = "Compara la sincronía entre Eurasia y América en el Laboratorio de Historia."
                )
            ),
            workedExample = WorkedExample(
                problem = "Explica causalmente cómo la aparición de la agricultura en el Neolítico condujo al surgimiento de la escritura y las leyes.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica el primer cambio económico que produjo la agricultura.",
                        resolution = "Permitió producir excedentes de alimentos y sostener poblaciones sedentarias crecientes.",
                        reasoning = "Antes, las bandas cazadoras-recolectoras eran nómadas y pequeñas."
                    ),
                    WorkedStep(
                        prompt = "Deduce la transformación social resultante de los excedentes.",
                        resolution = "No todos debían cultivar: surgieron artesanos, sacerdotes, guerreros y gobernantes (estratificación).",
                        reasoning = "Aparecieron ciudades y recaudación de tributos."
                    ),
                    WorkedStep(
                        prompt = "Conecta la administración estatal con la escritura y el derecho.",
                        resolution = "Registrar cosechas, impuestos y comercio exigió escritura (cuneiforme); regular conflictos exigió códigos escritos (Hammurabi).",
                        reasoning = "La escritura nació primero como herramienta contable antes que literaria."
                    )
                ),
                finalAnswer = "Agricultura → Excedentes → Ciudades/Tributos → Contabilidad escrita y Códigos legales."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que la democracia ateniense incluía a toda la población",
                    wrongThinking = "En Atenas todos votaban como en una democracia moderna.",
                    whyItFails = "Quedaban excluidos las mujeres, los extranjeros residentes (metecos) y los esclavos.",
                    correctApproach = "Fue una democracia directa innovadora pero restringida a varones ciudadanos libres."
                ),
                CommonMistake(
                    trapTitle = "Olvidar que los siglos van 'un número adelante' de los años",
                    wrongThinking = "Ubicar el año 476 d.C. en el siglo IV.",
                    whyItFails = "El siglo I abarca los años 1 al 100; por tanto 401-500 es el siglo V.",
                    correctApproach = "Toma las centenas y suma 1: 476 → 4 + 1 = siglo V; 1492 → siglo XV."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_3_demografia",
                    connectionTitle = "Ríos fértiles y primeras densidades urbanas",
                    explanation = "La disponibilidad hídrica y suelos aluviales explican dónde florecieron las primeras ciudades humanas."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_3_trigonometria",
                    connectionTitle = "Geometría griega y matemática maya",
                    explanation = "Euclides sistematizó la geometría deductiva mientras los mayas dominaban el cero posicional y ciclos astronómicos."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué los primeros grandes imperios de la Antigüedad nacieron junto a grandes ríos y qué diferencias había entre la democracia ateniense y la actual.",
                expectedKeywords = listOf("rios", "agricultura", "excedentes", "atenas", "ciudadanos", "excluidos"),
                rubricChecks = listOf(
                    "Expliqué el papel de los ríos en riego, fertilidad y transporte",
                    "Conecté excedentes agrícolas con crecimiento de ciudades y Estados",
                    "Aclaré que Atenas era democracia directa pero excluía mujeres, esclavos y extranjeros"
                ),
                modelSummary = "Los grandes ríos como el Nilo o el Éufrates fertilizaban los suelos y permitían riego organizado, generando excedentes agrícolas capaces de mantener ciudades, ejércitos y gobiernos. En cuanto a Atenas, aunque inventó la democracia directa en asamblea, solo participaban varones ciudadanos libres, excluyendo a mujeres, esclavos y extranjeros."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_hist1_1",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué hecho histórico convencional marca el fin de la Edad Antigua en Europa?",
                    back = "La caída del Imperio Romano de Occidente en el año 476 d.C. (siglo V).",
                    hint = "El Imperio Romano de Oriente (Bizancio) sobrevivió mil años más, hasta 1453.",
                    tags = listOf("Roma", "periodización")
                ),
                StudyFlashcard(
                    id = "fc_hist1_2",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué gran aporte matemático compartieron de forma independiente los mayas y la India antigua?",
                    back = "El concepto y símbolo del CERO dentro de un sistema de numeración posicional (vigesimal en los mayas).",
                    hint = "Permitió cálculos calendáricos y astronómicos extraordinariamente precisos.",
                    tags = listOf("Mesoamérica")
                ),
                StudyFlashcard(
                    id = "fc_hist1_3",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué sistema utilizaban los incas para llevar registros contables y administrativos sin escritura alfabética?",
                    back = "Los quipus: sistemas de cuerdas anudadas de distintos colores y posiciones.",
                    hint = "Manejados por especialistas llamados quipucamayocs.",
                    tags = listOf("Andes", "Incas")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_hist1_1",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿En qué año ocurrió la caída del Imperio Romano de Occidente, hito tradicional del fin de la Edad Antigua?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 476.0,
                        tolerance = 0.01,
                        unit = "d.C.",
                        placeholder = "Año (ej. 476)"
                    ),
                    hint1 = "Fue en la segunda mitad del siglo V d.C.",
                    hint2 = "Rómulo Augústulo fue depuesto en el 47_.",
                    solutionExplanation = "En el año 476 d.C. Odoacro depuso al último emperador romano de Occidente.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist1_2",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Qué cambio económico y social define principalmente a la Revolución Neolítica?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "La invención de la máquina de vapor",
                            "El paso de caza-recolección nómada a agricultura y ganadería sedentarias",
                            "La caída de las polis griegas",
                            "La expansión marítima europea"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Eso corresponde a la Revolución Industrial del siglo XVIII.",
                            "Correcto: domesticar plantas y animales permitió aldeas estables, excedentes y luego ciudades.",
                            "Ocurrió milenios después.",
                            "Corresponde a la Edad Moderna (siglos XV-XVI)."
                        )
                    ),
                    hint1 = "Neo-lítico significa 'piedra nueva', hace unos 10,000 años.",
                    hint2 = "Cambió el modo de obtener alimentos.",
                    solutionExplanation = "La agricultura y ganadería sedentarias transformaron por completo la organización humana.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist1_3",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál de las siguientes parejas vincula CORRECTAMENTE una civilización con su aporte?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Mesopotamia — Democracia ateniense",
                            "Incas — Escritura cuneiforme",
                            "Mayas — Sistema vigesimal con uso del cero",
                            "Egipto — Derecho Romano"
                        ),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "La democracia fue griega; Mesopotamia aportó escritura cuneiforme y el Código de Hammurabi.",
                            "Los incas usaban quipus; la cuneiforme es mesopotámica.",
                            "Correcto: la matemática maya dominó el valor posicional y el cero.",
                            "El Derecho Romano es romano."
                        )
                    ),
                    hint1 = "Revisa qué cultura americana destacó por su calendario y matemática posicional.",
                    hint2 = "Descarta cruces entre culturas de distintos continentes.",
                    solutionExplanation = "Los mayas desarrollaron uno de los primeros usos posicionales del cero en la historia humana.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist1_4",
                    unitId = "hist_1_antiguedad",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena cronológicamente estas etapas de la historia antigua.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Revolución Neolítica (~8000 a.C.)",
                            "Primeras ciudades y escritura en Mesopotamia (~3200 a.C.)",
                            "Auge de la Atenas clásica (siglo V a.C.)",
                            "Caída del Imperio Romano de Occidente (476 d.C.)"
                        )
                    ),
                    hint1 = "Recuerda que en años a.C. el número mayor es el más antiguo.",
                    hint2 = "Termina en el siglo V después de Cristo.",
                    solutionExplanation = "Neolítico → Mesopotamia → Grecia clásica → Caída de Roma occidental.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "hist_2_medieval_renacimiento",
            subjectId = SubjectId.HISTORY,
            order = 2,
            title = "Edad Media, Renacimiento y Mundo Virreinal",
            subtitle = "Feudalismo, imprenta, Humanismo, expansión ultramarina y mestizaje",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "Entre los siglos XV y XVI el mundo se conectó globalmente por primera vez: la imprenta democratizó el saber, el Humanismo puso la razón y la observación en el centro, y el encuentro entre Europa, América y África reconfiguró economía, demografía y cultura para siempre.",
            sections = listOf(
                LessonSection(
                    title = "Feudalismo, mundo islámico y renacer urbano",
                    body = "En Europa occidental medieval el poder se fragmentó en feudos (relaciones de vasallaje entre señores y trabajo de siervos en la tierra), con la Iglesia como eje cultural. Simultáneamente, el mundo islámico (Bagdad, Córdoba) preservó y amplió la ciencia griega, el álgebra y la medicina. Desde el siglo XII crecieron ciudades (burgos), universidades y comercio.",
                    formulaOrKey = "Estamentos feudales: Nobleza (guerra) · Clero (fe/saber) · Campesinado/Siervos (trabajo)",
                    formulaExplanation = "La crisis del siglo XIV (Peste Negra) debilitó la servidumbre y aceleró el ascenso de monarquías centralizadas y la burguesía."
                ),
                LessonSection(
                    title = "Renacimiento, Humanismo e Imprenta (1450)",
                    body = "En 1453 cayó Constantinopla, cerrando rutas terrestres hacia Asia. El Humanismo pasó del teocentrismo al antropocentrismo (valorar la razón, la ciencia experimental y los clásicos grecolatinos). La imprenta de tipos móviles de Gutenberg multiplicó los libros y permitió tanto la Reforma Protestante como la Revolución Científica (Copérnico, Galileo).",
                    formulaOrKey = "Imprenta (~1450) + Caída de Constantinopla (1453) + Humanismo = Inicio de la Edad Moderna",
                    formulaExplanation = "Sin la imprenta, las ideas de Lutero, Copérnico o Galileo difícilmente habrían cruzado Europa en meses."
                ),
                LessonSection(
                    title = "Expansión ultramarina, Conquista y Orden Virreinal",
                    body = "Buscando rutas alternas hacia Asia, Portugal bordeó África y España financió el viaje de Colón en 1492. La conquista de los imperios Mexica (1521) e Inca (1532) combinó alianzas con pueblos indígenas rivales, tecnología militar y el colapso demográfico por epidemias euroasiáticas (viruela). El intercambio colombino transformó la dieta mundial (maíz, papa, cacao, tomate hacia Eurasia; trigo, caballos y ganado hacia América) y dio origen a los virreinatos y al mestizaje cultural.",
                    formulaOrKey = "1492 (Llegada a América) → 1521 (Tenochtitlán) → Virreinatos de Nueva España y Perú",
                    formulaExplanation = "La economía colonial se articuló en torno a la minería de plata (Potosí, Zacatecas) y el comercio monopólico."
                )
            ),
            workedExample = WorkedExample(
                problem = "Analiza los tres factores multicausales que explican la rápida caída de Tenochtitlán en 1521 pese a la superioridad numérica mexica.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Evalúa el factor político-diplomático dentro de Mesoamérica.",
                        resolution = "Alianzas estratégicas con pueblos sometidos al tributo mexica (como tlaxcaltecas y totonacas), que aportaron decenas de miles de guerreros.",
                        reasoning = "Sin esos aliados indígenas, unos cientos de expedicionarios no habrían podido sitiar la ciudad."
                    ),
                    WorkedStep(
                        prompt = "Evalúa el factor biológico-epidemiológico.",
                        resolution = "La viruela (enfermedad sin inmunidad previa en América) diezmó a la población y liderazgo mexica durante el asedio.",
                        reasoning = "Las epidemias causaron la mayor catástrofe demográfica del siglo XVI."
                    ),
                    WorkedStep(
                        prompt = "Evalúa el factor militar y estratégico.",
                        resolution = "Armas de acero, caballos, bergantines en el lago y una doctrina de guerra de aniquilación distinta a la captura ritual mesoamericana.",
                        reasoning = "En historia, los grandes quiebres siempre son multicausales, nunca producto de un solo factor."
                    )
                ),
                finalAnswer = "Multicausalidad: alianzas indígenas + epidemias (viruela) + ventaja táctica/tecnológica."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que en la Edad Media la gente pensaba que la Tierra era plana",
                    wrongThinking = "Colón demostró que la Tierra era redonda contra sabios que la creían plana.",
                    whyItFails = "Desde los griegos (Eratóstenes), las universidades medievales sabían que la Tierra era esférica; el debate real con Colón era sobre su TAMAÑO (Colón la subestimó drásticamente).",
                    correctApproach = "El error de cálculo de Colón le hizo creer que Asia estaba mucho más cerca hacia el oeste."
                ),
                CommonMistake(
                    trapTitle = "Reducir el Renacimiento solo a pintura",
                    wrongThinking = "Pensar que el Renacimiento fue únicamente un estilo artístico.",
                    whyItFails = "Fue un cambio integral de mentalidad (Humanismo), política, economía mercantil y ciencia experimental.",
                    correctApproach = "Conecta arte (Leonardo, Miguel Ángel) con ciencia (Copérnico, Vesalio) e imprenta."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.LANGUAGE,
                    targetUnitId = "lang_4_literatura",
                    connectionTitle = "Siglo de Oro y cultura virreinal",
                    explanation = "La expansión del español y el auge cultural produjeron a Cervantes y Sor Juana Inés de la Cruz."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_4_evolucion_sistemas",
                    connectionTitle = "Inmunidad y colapso demográfico",
                    explanation = "El aislamiento evolutivo de América respecto a patógenos euroasiáticos explica la letalidad de la viruela y el sarampión."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica qué fue el 'Intercambio Colombino' y por qué la imprenta de Gutenberg provocó una revolución comparable a internet.",
                expectedKeywords = listOf("intercambio", "cultivos", "epidemias", "imprenta", "libros", "ideas"),
                rubricChecks = listOf(
                    "Mencioné el intercambio bidireccional de cultivos, animales y patógenos entre América y Eurasia",
                    "Expliqué que la imprenta abarató y aceleró la difusión masiva del conocimiento",
                    "Conecté la imprenta con el Humanismo, la Reforma o la ciencia"
                ),
                modelSummary = "El Intercambio Colombino fue la circulación masiva entre continentes tras 1492: América aportó papa, maíz, tomate y cacao al mundo, mientras Europa y África introdujeron trigo, ganado, café y también epidemias devastadoras. Al mismo tiempo, la imprenta abarató radicalmente los libros, permitiendo que ideas científicas y religiosas se propagaran en meses por toda Europa."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_hist2_1",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué evento económico-geopolítico de 1453 impulsó a Europa a buscar rutas marítimas alternas hacia Asia?",
                    back = "La toma de Constantinopla por el Imperio Otomano, que encareció y dificultó las rutas comerciales terrestres de especias y seda.",
                    hint = "Marcó también el fin definitivo del Imperio Bizantino.",
                    tags = listOf("Edad Moderna")
                ),
                StudyFlashcard(
                    id = "fc_hist2_2",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué diferencia esencial existe entre el teocentrismo medieval y el antropocentrismo humanista?",
                    back = "El teocentrismo explicaba el mundo centrándose exclusivamente en Dios y la autoridad dogmática; el antropocentrismo revalorizó la dignidad humana, la razón crítica y la observación de la naturaleza.",
                    hint = "Antropos = ser humano.",
                    tags = listOf("Humanismo")
                ),
                StudyFlashcard(
                    id = "fc_hist2_3",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    front = "Nombra 3 cultivos originarios de América que transformaron la alimentación mundial tras 1492.",
                    back = "Papa (patata), maíz, tomate, cacao, frijol, calabaza o chile/ají.",
                    hint = "Imagina la cocina italiana sin tomate o la europea sin papa.",
                    tags = listOf("Intercambio Colombino")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_hist2_1",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿En qué año ocurrió la llegada de la expedición de Cristóbal Colón a América?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 1492.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Año"
                    ),
                    hint1 = "Finales del siglo XV.",
                    hint2 = "El mismo año en que concluyó la Reconquista en Granada y Nebrija publicó la primera gramática castellana.",
                    solutionExplanation = "El 12 de octubre de 1492 la expedición arribó al Caribe.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist2_2",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál fue una consecuencia directa de la invención de la imprenta de tipos móviles en Europa (siglo XV)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "El fortalecimiento exclusivo del feudalismo rural",
                            "La rápida difusión del Humanismo, la Reforma Protestante y textos científicos",
                            "La desaparición del latín en la Antigüedad",
                            "El cierre definitivo de las universidades"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Ocurrió en el auge urbano y debilitó el monopolio tradicional del conocimiento.",
                            "Correcto: permitió tiradas económicas y masivas que aceleraron el debate intelectual y científico.",
                            "El latín ya convivía con lenguas vernáculas en la Edad Moderna.",
                            "Las universidades al contrario se multiplicaron y enriquecieron."
                        )
                    ),
                    hint1 = "Piensa en el costo y velocidad de copiar un libro a mano vs imprimir cientos.",
                    hint2 = "Conectó a lectores y científicos en toda Europa.",
                    solutionExplanation = "La imprenta multiplicó la circulación de ideas humanistas, religiosas y científicas.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist2_3",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué factor explica con mayor precisión la rapidez de la conquista de los imperios Mexica e Inca?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Únicamente la presencia de caballos",
                            "Una combinación de alianzas con pueblos indígenas rivales, epidemias letales y tácticas militares",
                            "La ausencia total de ciudades y ejércitos en América",
                            "El uso de barcos de vapor"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Es monocausal e insuficiente frente a ejércitos de decenas de miles.",
                            "Correcto: la multicausalidad política, biológica y militar fue determinante.",
                            "Tenochtitlán y Cusco eran metrópolis altamente organizadas.",
                            "El barco de vapor no existió hasta el siglo XIX."
                        )
                    ),
                    hint1 = "Desconfía en historia de las explicaciones de una sola causa.",
                    hint2 = "Incluye tanto a los aliados indígenas como a las epidemias.",
                    solutionExplanation = "Alianzas indígenas, epidemias como la viruela y ventajas tácticas operaron simultáneamente.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_hist2_4",
                    unitId = "hist_2_medieval_renacimiento",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena cronológicamente estos procesos del paso del mundo medieval al moderno.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Consolidación del feudalismo en Europa occidental (siglos IX-XI)",
                            "Imprenta de Gutenberg y caída de Constantinopla (1450-1453)",
                            "Llegada europea a América (1492)",
                            "Establecimiento de los Virreinatos de Nueva España y del Perú (1535-1542)"
                        )
                    ),
                    hint1 = "El feudalismo es anterior a la imprenta y a 1492.",
                    hint2 = "Los virreinatos se crean tras las conquistas de 1521 y 1532.",
                    solutionExplanation = "Feudalismo → Imprenta/1453 → 1492 → Virreinatos (siglo XVI).",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "hist_3_revoluciones",
            subjectId = SubjectId.HISTORY,
            order = 3,
            title = "Ilustración, Revoluciones y Siglo XIX",
            subtitle = "Soberanía popular, Revolución Francesa, Industrial e Independencias Americanas",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 30,
            bigIdea = "Entre 1776 y 1830 se derrumbó el Antiguo Régimen absolutista y nació el mundo político y económico moderno: constituciones, división de poderes, fábricas industriales y repúblicas independientes en América.",
            sections = listOf(
                LessonSection(
                    title = "La Ilustración: ideas que encendieron revoluciones",
                    body = "Pensadores del siglo XVIII cuestionaron el poder absoluto de los reyes: Montesquieu propuso la división de poderes (Ejecutivo, Legislativo, Judicial); Rousseau planteó la soberanía popular y el contrato social; Voltaire defendió la tolerancia y libertad de expresión; Adam Smith analizó la economía de mercado.",
                    formulaOrKey = "División de poderes (Montesquieu) + Soberanía popular (Rousseau) = Estado Constitucional",
                    formulaExplanation = "Estas ideas inspiraron directamente la Independencia de EE.UU. (1776), la Revolución Francesa (1789) y las Independencias Hispanoamericanas."
                ),
                LessonSection(
                    title = "Revolución Francesa (1789) e Independencias de América (1810-1825)",
                    body = "En 1789 cayó la Bastilla y se proclamó la Declaración de los Derechos del Hombre y del Ciudadano (igualdad ante la ley). Años después, la invasión napoleónica de España en 1808 provocó un vacío de poder que detonó los movimientos independentistas en América (Hidalgo, Morelos, Bolívar, San Martín), sumado al descontento criollo por las Reformas Borbónicas.",
                    formulaOrKey = "Invasión napoleónica a España (1808) → Juntas de 1810 → Repúblicas independientes (1821-1825)",
                    formulaExplanation = "Nota la conexión directa: un evento en Europa (Napoleón) aceleró el proceso emancipador en toda Hispanoamérica."
                ),
                LessonSection(
                    title = "Revolución Industrial y transformaciones del siglo XIX",
                    body = "Iniciada en Gran Bretaña (~1760) con la máquina de vapor, el carbón y la industria textil, sustituyó talleres artesanales por fábricas mecanizadas y ferrocarriles. Produjo urbanización masiva, ascenso de la burguesía industrial y surgimiento del proletariado obrero, originando el sindicalismo, el liberalismo económico y el socialismo.",
                    formulaOrKey = "1ª Rev. Industrial (vapor, carbón, textil)  →  2ª Rev. Industrial (electricidad, petróleo, acero)",
                    formulaExplanation = "La búsqueda de materias primas y mercados para estas industrias impulsó el Imperialismo del siglo XIX en África y Asia."
                )
            ),
            workedExample = WorkedExample(
                problem = "Traza la cadena causal entre las ideas ilustradas, la invasión napoleónica de 1808 y las Independencias Hispanoamericanas.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica las causas estructurales internas en los virreinatos.",
                        resolution = "Exclusión política de los criollos por las Reformas Borbónicas, monopolio comercial español y desigualdad estamental.",
                        reasoning = "El malestar llevaba décadas acumulándose antes de 1810."
                    ),
                    WorkedStep(
                        prompt = "Identifica las causas ideológicas externas.",
                        resolution = "Ilustración, Constitución de EE.UU. (1776) y Revolución Francesa (1789) ofrecieron el vocabulario de derechos y república.",
                        reasoning = "Demostraron que las colonias podían autogobernarse sin monarquía absoluta."
                    ),
                    WorkedStep(
                        prompt = "Identifica el detonante coyuntural de 1808.",
                        resolution = "Napoleón obligó a abdicar al rey Fernando VII en España, desatando una crisis de legitimidad y juntas de autogobierno en 1810.",
                        reasoning = "Distingue siempre entre causas estructurales (largo plazo) y detonantes (corto plazo)."
                    )
                ),
                finalAnswer = "Causas estructurales (criollos/reformas) + Ideología ilustrada + Detonante (1808) = Independencias."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir las ideas de Montesquieu con las de Rousseau",
                    wrongThinking = "Atribuir la división de poderes a Rousseau.",
                    whyItFails = "Cada filósofo ilustrado tuvo un aporte distintivo muy preguntado en exámenes.",
                    correctApproach = "Montesquieu = División de poderes (El espíritu de las leyes); Rousseau = Contrato social y soberanía popular."
                ),
                CommonMistake(
                    trapTitle = "Creer que las independencias de 1810 resolvieron de inmediato la estabilidad política",
                    wrongThinking = "Tras la independencia todos los países americanos fueron democracias estables de golpe.",
                    whyItFails = "El siglo XIX latinoamericano vivió décadas de guerras civiles entre liberales y conservadores, caudillismo y deuda externa.",
                    correctApproach = "La independencia política fue solo el inicio de la construcción de los Estados nacionales."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_3_energia",
                    connectionTitle = "Termodinámica y máquina de vapor",
                    explanation = "La eficiencia de los motores de vapor de Watt revolucionó el transporte (ferrocarril) y fundó la termodinámica."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_3_demografia",
                    connectionTitle = "Éxodo rural y explosión urbana industrial",
                    explanation = "La Revolución Industrial disparó la transición demográfica y el crecimiento acelerado de ciudades."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre causas estructurales y detonante en las Independencias Hispanoamericanas, e indica qué propuso Montesquieu para evitar abusos de poder.",
                expectedKeywords = listOf("division", "poderes", "criollos", "napoleon", "ilustracion", "detonante"),
                rubricChecks = listOf(
                    "Expliqué la división de poderes (Ejecutivo, Legislativo, Judicial) de Montesquieu",
                    "Distinguí causas profundas (malestar criollo, Ilustración) del detonante (invasión napoleónica 1808)",
                    "Evité reducir el proceso a un solo evento aislado"
                ),
                modelSummary = "Montesquieu propuso dividir el Estado en Ejecutivo, Legislativo y Judicial para que ningún gobernante concentre poder absoluto. En Hispanoamérica, las causas profundas de la independencia fueron las ideas ilustradas y la exclusión política y comercial de los criollos, pero el detonante inmediato fue la invasión de Napoleón a España en 1808, que dejó al trono sin autoridad."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_hist3_1",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué pensador ilustrado formuló la separación de los poderes Ejecutivo, Legislativo y Judicial?",
                    back = "Charles-Louis de Secondat, barón de Montesquieu, en 'El espíritu de las leyes' (1748).",
                    hint = "Tres poderes que se frenan mutuamente.",
                    tags = listOf("Ilustración")
                ),
                StudyFlashcard(
                    id = "fc_hist3_2",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué dos clases sociales nuevas pasaron al centro del conflicto económico durante la Revolución Industrial?",
                    back = "La burguesía industrial (propietaria de fábricas y capital) y el proletariado obrero (trabajadores asalariados en condiciones precarias).",
                    hint = "Sustituyeron al eje feudal señor-siervo.",
                    tags = listOf("Revolución Industrial")
                ),
                StudyFlashcard(
                    id = "fc_hist3_3",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    front = "¿En qué año estalló la Revolución Francesa y qué documento fundamental aprobó ese mismo año?",
                    back = "En 1789; aprobó la Declaración de los Derechos del Hombre y del Ciudadano (libertad, propiedad, seguridad e igualdad ante la ley).",
                    hint = "Toma de la Bastilla, 14 de julio.",
                    tags = listOf("Revolución Francesa")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_hist3_1",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿En qué año inició la Revolución Francesa con la toma de la Bastilla?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 1789.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Año"
                    ),
                    hint1 = "Finales del siglo XVIII, trece años después de 1776.",
                    hint2 = "178_.",
                    solutionExplanation = "El 14 de julio de 1789 marcó el estallido simbólico de la Revolución Francesa.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist3_2",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué acontecimiento europeo actuó como detonante inmediato de las juntas independentistas americanas de 1810?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "La caída del Muro de Berlín",
                            "La invasión napoleónica a España y la abdicación de Fernando VII (1808)",
                            "La Primera Guerra Mundial",
                            "La Guerra de Secesión estadounidense"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Ocurrió en 1989.",
                            "Correcto: generó un vacío de legitimidad monárquica que impulsó juntas de autogobierno en América.",
                            "Ocurrió en 1914-1918.",
                            "Ocurrió en 1861-1865."
                        )
                    ),
                    hint1 = "Ocurrió apenas dos años antes de 1810 en la península ibérica.",
                    hint2 = "Involucra a Napoleón Bonaparte.",
                    solutionExplanation = "La crisis monárquica española de 1808 precipitó las juntas de 1810 desde México hasta el Río de la Plata.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist3_3",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué fuente de energía y máquina caracterizaron a la PRIMERA Revolución Industrial (siglo XVIII)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Electricidad y motor de combustión interna",
                            "Carbón mineral y máquina de vapor",
                            "Energía nuclear y semiconductores",
                            "Petróleo y aviación"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Corresponden a la Segunda Revolución Industrial (finales del siglo XIX).",
                            "Correcto: el vapor alimentado con carbón impulsó telares mecánicos y ferrocarriles.",
                            "Corresponden a la segunda mitad del siglo XX.",
                            "El petróleo y la aviación pertenecen al siglo XIX tardío y XX."
                        )
                    ),
                    hint1 = "Piensa en James Watt y los primeros ferrocarriles en Inglaterra.",
                    hint2 = "Carbón y vapor precedieron a la electricidad y el petróleo.",
                    solutionExplanation = "La Primera Revolución Industrial se basó en carbón, hierro, industria textil y máquina de vapor.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist3_4",
                    unitId = "hist_3_revoluciones",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena cronológicamente estas revoluciones y procesos modernos.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Independencia de las Trece Colonias / EE.UU. (1776)",
                            "Revolución Francesa (1789)",
                            "Invasión napoleónica de España (1808)",
                            "Inicio de las Independencias Hispanoamericanas (1810)"
                        )
                    ),
                    hint1 = "Estados Unidos fue la primera república constitucional moderna de América.",
                    hint2 = "1776 → 1789 → 1808 → 1810.",
                    solutionExplanation = "Cada proceso influyó directamente en el siguiente en cadena.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "hist_4_siglo_xx",
            subjectId = SubjectId.HISTORY,
            order = 4,
            title = "Siglo XX y Mundo Contemporáneo",
            subtitle = "Guerras Mundiales, Crisis de 1929, Guerra Fría, descolonización y globalización",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 30,
            bigIdea = "El siglo XX aceleró el cambio histórico como nunca: dos guerras globales reordenaron el planeta en dos superpotencias nucleares durante la Guerra Fría, mientras nacían la ONU, los derechos humanos universales, la descolonización y la era digital.",
            sections = listOf(
                LessonSection(
                    title = "Primera Guerra Mundial (1914-1918), Crisis del 29 y Totalitarismos",
                    body = "La competencia imperialista, el nacionalismo extremo y el sistema de alianzas (Triple Entente vs Triple Alianza) detonaron en 1914 tras el asesinato en Sarajevo. El duro Tratado de Versalles (1919), sumado a la Gran Depresión de 1929, favoreció el ascenso del fascismo en Italia y el nazismo en Alemania, mientras en Rusia triunfaba la Revolución Bolchevique (1917) fundando la URSS.",
                    formulaOrKey = "1914-1918 (1ª GM) → 1917 (Rev. Rusa) → 1929 (Gran Depresión) → Fascismo y Nazismo",
                    formulaExplanation = "Los términos punitivos de 1919 y el colapso económico de 1929 sembraron el terreno de la Segunda Guerra Mundial."
                ),
                LessonSection(
                    title = "Segunda Guerra Mundial (1939-1945) y nacimiento de la ONU",
                    body = "El expansionismo del Eje (Alemania, Italia, Japón) frente a los Aliados (Reino Unido, URSS, EE.UU., Francia Libre) culminó en la tragedia del Holocausto y las bombas atómicas sobre Hiroshima y Nagasaki (1945). Como respuesta se fundó la ONU (1945) y se aprobó la Declaración Universal de los Derechos Humanos (1948).",
                    formulaOrKey = "1939 (Invasión de Polonia) → 1945 (Fin de la 2ª GM y creación de la ONU) → 1948 (DD.HH.)",
                    formulaExplanation = "El nuevo orden internacional intentó impedir otra guerra total mediante derecho internacional e instituciones multilaterales."
                ),
                LessonSection(
                    title = "Guerra Fría (1947-1991), Descolonización y Globalización",
                    body = "EE.UU. (bloque capitalista, OTAN, Plan Marshall) y la URSS (bloque socialista, Pacto de Varsovia) compitieron ideológica, tecnológica (carrera espacial) y militarmente en conflictos indirectos (Corea, Vietnam, Crisis de los Misiles en Cuba 1962) sin enfrentamiento nuclear directo. Al mismo tiempo Asia y África se descolonizaron. La caída del Muro de Berlín (1989) y la disolución de la URSS (1991) abrieron paso a la globalización digital multipolar.",
                    formulaOrKey = "Mundo Bipolar: EE.UU. (OTAN) vs URSS (Pacto de Varsovia)  |  1989 Muro de Berlín  |  1991 Fin URSS",
                    formulaExplanation = "En América Latina la Guerra Fría influyó tanto en la Revolución Cubana (1959) como en dictaduras militares apoyadas bajo la Doctrina de Seguridad Nacional."
                )
            ),
            workedExample = WorkedExample(
                problem = "Explica por qué se llamó 'Guerra Fría' al periodo 1947-1991 y señala dos mecanismos mediante los cuales se libró realmente el conflicto.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Aclara el significado de 'Fría'.",
                        resolution = "EE.UU. y la URSS evitaron una guerra directa entre sí por la disuasión nuclear ('destrucción mutua asegurada').",
                        reasoning = "Un combate directo habría significado un holocausto nuclear global."
                    ),
                    WorkedStep(
                        prompt = "Identifica conflictos indirectos ('guerras por delegación').",
                        resolution = "Corea (1950-53), Vietnam, Afganistán y crisis regionales en América Latina y África.",
                        reasoning = "Aunque fue 'fría' entre superpotencias, resultó sumamente sangrienta en países del Tercer Mundo."
                    ),
                    WorkedStep(
                        prompt = "Identifica frentes no militares de competencia.",
                        resolution = "Carrera espacial (Sputnik 1957 vs Apolo 11 1969), propaganda cultural, espionaje y ayuda económica (Plan Marshall).",
                        reasoning = "Cada bloque buscaba demostrar la superioridad integral de su modelo económico y político."
                    )
                ),
                finalAnswer = "Sin guerra directa por disuasión nuclear, pero librada mediante conflictos indirectos, espionaje y carrera espacial."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir las alianzas de la 1ª y 2ª Guerra Mundial",
                    wrongThinking = "Colocar a Japón e Italia como enemigos de los Aliados en la 1ª Guerra Mundial.",
                    whyItFails = "En la 1ª GM Italia y Japón lucharon del lado de la Entente (Aliados); fue en la 2ª GM cuando formaron el Eje junto a la Alemania nazi.",
                    correctApproach = "1ª GM: Entente vs Imperios Centrales (Alemania, Austria-Hungría, Otomano). 2ª GM: Aliados vs Eje (Alemania, Italia, Japón)."
                ),
                CommonMistake(
                    trapTitle = "Creer que el Muro de Berlín cayó al terminar la Segunda Guerra Mundial",
                    wrongThinking = "Ubicar la caída del Muro de Berlín en 1945.",
                    whyItFails = "El Muro se construyó en 1961 durante la Guerra Fría y cayó el 9 de noviembre de 1989.",
                    correctApproach = "1945 = fin 2ª GM y división de Alemania; 1961 = construcción del Muro; 1989 = caída del Muro."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_4_geopolitica",
                    connectionTitle = "De la Guerra Fría a los bloques geopolíticos actuales",
                    explanation = "La ONU, la OTAN, la Unión Europea y los bloques comerciales contemporáneos nacieron del reacomodo posterior a 1945 y 1991."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_3_energia",
                    connectionTitle = "Física nuclear y carrera espacial",
                    explanation = "El siglo XX trasladó la física moderna directamente al tablero geopolítico (energía nuclear, satélites y cohetes)."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica cómo se encadenaron la Primera Guerra Mundial, el Tratado de Versalles y la Crisis de 1929 para desembocar en la Segunda Guerra Mundial.",
                expectedKeywords = listOf("versalles", "crisis", "1929", "nazismo", "economia", "guerra"),
                rubricChecks = listOf(
                    "Mencioné las reparaciones y humillación percibida en el Tratado de Versalles",
                    "Expliqué cómo el desempleo y pánico de 1929 debilitaron democracias y elevaron extremismos",
                    "Conecté esto con la expansión agresiva del nazismo/Eje en 1939"
                ),
                modelSummary = "El Tratado de Versalles impuso duras reparaciones y recortes territoriales a Alemania, generando resentimiento e inestabilidad. Cuando estalló la Crisis de 1929, el desempleo masivo hundió la economía alemana y permitió al partido nazi capitalizar la desesperación, destruir la democracia, rearmarse e invadir Polonia en 1939."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_hist4_1",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué fue el Plan Marshall (1947)?",
                    back = "Un masivo programa de ayuda económica de Estados Unidos para reconstruir Europa Occidental tras la 2ª Guerra Mundial y contener la influencia soviética.",
                    hint = "Reconstrucción económica + contención política.",
                    tags = listOf("Guerra Fría")
                ),
                StudyFlashcard(
                    id = "fc_hist4_2",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    front = "¿En qué año ocurrió la Crisis de los Misiles en Cuba y por qué fue el punto más tenso de la Guerra Fría?",
                    back = "En octubre de 1962: la instalación de misiles nucleares soviéticos en Cuba y el bloqueo naval de EE.UU. pusieron al mundo al borde de una guerra nuclear directa.",
                    hint = "Se resolvió mediante negociación secreta Kennedy-Jrushchov.",
                    tags = listOf("Guerra Fría", "América Latina")
                ),
                StudyFlashcard(
                    id = "fc_hist4_3",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    front = "¿Qué organismo internacional se fundó en 1945 para reemplazar a la fallida Sociedad de Naciones?",
                    back = "La Organización de las Naciones Unidas (ONU), con sede en Nueva York y una Carta orientada a la paz y los derechos humanos.",
                    hint = "Tres años después aprobó la Declaración Universal de los Derechos Humanos (1948).",
                    tags = listOf("ONU")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_hist4_1",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿En qué año cayó el Muro de Berlín, simbolizando el fin inminente de la Guerra Fría?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 1989.0,
                        tolerance = 0.01,
                        unit = "",
                        placeholder = "Año"
                    ),
                    hint1 = "Dos años antes de la disolución de la URSS (1991).",
                    hint2 = "Noviembre de 198_.",
                    solutionExplanation = "El Muro de Berlín cayó el 9 de noviembre de 1989.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist4_2",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál fue la principal consecuencia del proceso de Descolonización entre 1945 y 1975?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "La expansión de nuevos imperios europeos en América",
                            "La independencia política de decenas de naciones en Asia y África frente a potencias europeas",
                            "La fusión de todos los países asiáticos en un solo Estado",
                            "La desaparición de la ONU"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Al contrario, marcó el fin de los imperios coloniales europeos clásicos.",
                            "Correcto: surgieron Estados independientes como India (1947), Argelia, Ghana, Indonesia y gran parte de África.",
                            "Surgieron múltiples Estados nacionales independientes.",
                            "La ONU creció drásticamente con el ingreso de estos nuevos países."
                        )
                    ),
                    hint1 = "Piensa en el movimiento de Gandhi en India y las independencias africanas tras la 2ª GM.",
                    hint2 = "Europa quedó debilitada tras 1945 y no pudo sostener sus colonias.",
                    solutionExplanation = "Debilitadas tras la 2ª GM y frente a movimientos nacionalistas, las potencias europeas perdieron sus imperios en Asia y África.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist4_3",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "¿Qué par de alianzas militares representó a los dos bloques opuestos durante la Guerra Fría?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Triple Entente y Triple Alianza",
                            "OTAN y Pacto de Varsovia",
                            "Aliados y Potencias del Eje",
                            "Santa Alianza y Liga Hanseática"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Corresponden a la Primera Guerra Mundial.",
                            "Correcto: OTAN (1949, liderada por EE.UU.) frente al Pacto de Varsovia (1955, liderado por la URSS).",
                            "Corresponden a la Segunda Guerra Mundial.",
                            "Son alianzas de siglos anteriores."
                        )
                    ),
                    hint1 = "Una sigue existiendo hoy en el Atlántico Norte; la otra desapareció con el bloque soviético.",
                    hint2 = "OTAN vs Varsovia.",
                    solutionExplanation = "La OTAN agrupó al bloque occidental y el Pacto de Varsovia al bloque socialista liderado por la URSS.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_hist4_4",
                    unitId = "hist_4_siglo_xx",
                    subjectId = SubjectId.HISTORY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena cronológicamente estos hitos clave del siglo XX.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Inicio de la Primera Guerra Mundial (1914)",
                            "Crack bursátil y Gran Depresión (1929)",
                            "Fin de la Segunda Guerra Mundial y creación de la ONU (1945)",
                            "Caída del Muro de Berlín (1989)"
                        )
                    ),
                    hint1 = "La Crisis del 29 ocurrió entre ambas guerras mundiales.",
                    hint2 = "1914 → 1929 → 1945 → 1989.",
                    solutionExplanation = "1914 → 1929 → 1945 → 1989 articulan la columna vertebral cronológica del siglo XX.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        )
    )
}
