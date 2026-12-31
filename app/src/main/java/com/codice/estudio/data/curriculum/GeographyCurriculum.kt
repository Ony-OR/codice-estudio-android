package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object GeographyCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "geo_1_cartografia_geosfera",
            subjectId = SubjectId.GEOGRAPHY,
            order = 1,
            title = "Cartografía, Movimientos Terrestres y Geosfera",
            subtitle = "Latitud, longitud, husos horarios, estaciones y tectónica de placas",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La Tierra es un sistema dinámico: su rotación crea el día y los husos horarios, su inclinación axial (23.5°) crea las estaciones del año, y el calor interno mueve placas tectónicas levantando cordilleras y provocando sismos.",
            sections = listOf(
                LessonSection(
                    title = "Coordenadas geográficas y husos horarios",
                    body = "La LATITUD mide distancia angular al norte o sur del Ecuador (0° a 90° N/S) y determina las zonas térmicas. La LONGITUD mide distancia angular al este u oeste del Meridiano de Greenwich (0° a 180° E/O) y define la hora local: como la Tierra gira 360° en 24 horas, cada 15° de longitud equivalen a 1 hora.",
                    formulaOrKey = "360° / 24 h = 15° por hora   |   Hacia el ESTE se suman horas (+)  |  Hacia el OESTE se restan (-)",
                    formulaExplanation = "Latitud = paralelos horizontales (clima); Longitud = meridianos verticales (husos horarios)."
                ),
                LessonSection(
                    title = "Rotación, traslación y el verdadero origen de las estaciones",
                    body = "Las estaciones NO ocurren porque la Tierra se acerque o aleje del Sol (en enero la Tierra está más cerca del Sol y es invierno en el norte). Ocurren por la INCLINACIÓN del eje terrestre (23.5°) durante la traslación, que cambia el ángulo de incidencia solar y la duración del día en cada hemisferio (por eso junio es verano en el norte e invierno en el sur).",
                    formulaOrKey = "Inclinación axial = 23.5°   |   Trópicos: Cáncer (23.5° N) y Capricornio (23.5° S)",
                    formulaExplanation = "En los equinoccios (marzo y septiembre) el día y la noche duran prácticamente 12 horas en todo el planeta."
                ),
                LessonSection(
                    title = "Tectónica de placas: bordes y relieve",
                    body = "La litosfera está fragmentada en placas que flotan sobre la astenosfera movidas por corrientes de convección del manto. Bordes DIVERGENTES: se separan creando dorsales oceánicas. CONVERGENTES: chocan formando fosas, volcanes (subducción, como los Andes y el Cinturón de Fuego del Pacífico) o cordilleras (Himalaya). TRANSFORMANTES: se deslizan lateralmente causando grandes sismos (Falla de San Andrés).",
                    formulaOrKey = "Divergente (← →) | Convergente (→ ←) | Transformante (⇅)",
                    formulaExplanation = "La mayoría de los volcanes y terremotos del planeta se concentran a lo largo de estos bordes de placa."
                )
            ),
            workedExample = WorkedExample(
                problem = "Si en Londres (0° longitud, UTC 0) son las 18:00 horas, ¿qué hora solar teórica es en una ciudad ubicada a 90° Oeste (como Ciudad de México / Centroamérica)?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Calcula cuántas horas de diferencia equivalen a 90° de longitud.",
                        resolution = "90° ÷ 15°/hora = 6 horas de diferencia",
                        reasoning = "Cada huso horario abarca 15° de longitud."
                    ),
                    WorkedStep(
                        prompt = "Determina si debes sumar o restar las 6 horas según el hemisferio.",
                        resolution = "Al ir hacia el OESTE (América respecto a Europa) se RESTAN horas (UTC -6).",
                        reasoning = "El Sol amanece primero en el Este y llega horas después al Oeste."
                    ),
                    WorkedStep(
                        prompt = "Calcula la hora final.",
                        resolution = "18:00 - 6 horas = 12:00 del mediodía.",
                        reasoning = "Mientras en Londres cae la tarde, en 90° O es mediodía."
                    )
                ),
                finalAnswer = "12:00 horas (mediodía)"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que el verano ocurre porque la Tierra está más cerca del Sol",
                    wrongThinking = "En verano estamos más cerca del Sol y en invierno más lejos.",
                    whyItFails = "Si fuera por distancia, ambos hemisferios tendrían verano a la vez, ¡y ocurre exactamente lo opuesto!",
                    correctApproach = "La causa real es la inclinación de 23.5° del eje terrestre durante su órbita."
                ),
                CommonMistake(
                    trapTitle = "Confundir latitud con longitud",
                    wrongThinking = "Usar la longitud para explicar por qué hace más frío en los polos.",
                    whyItFails = "La longitud (meridianos) solo marca la hora; el clima solar depende de la LATITUD (distancia al Ecuador).",
                    correctApproach = "Asociación fácil: Latitud → Clima/Ecuador (N-S); Longitud → Reloj/Greenwich (E-O)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_2_funciones",
                    connectionTitle = "Sistema de coordenadas en la esfera",
                    explanation = "Latitud y longitud funcionan como un plano cartesiano curvado sobre la superficie terrestre."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_3_energia",
                    connectionTitle = "Convección térmica en el manto",
                    explanation = "El movimiento de placas tectónicas es impulsado por corrientes térmicas de convección desde el interior terrestre."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica a un amigo por qué es invierno en Argentina cuando es verano en México o España, desmontando el mito de la distancia al Sol.",
                expectedKeywords = listOf("inclinacion", "eje", "hemisferio", "sol", "rayos", "estaciones"),
                rubricChecks = listOf(
                    "Desmentí que la causa sea la distancia al Sol",
                    "Expliqué el papel de la inclinación del eje terrestre (23.5°)",
                    "Mostré que cuando un hemisferio recibe rayos más directos el otro los recibe más inclinados"
                ),
                modelSummary = "Las estaciones existen porque el eje de la Tierra está inclinado 23.5°. En junio, el hemisferio norte se inclina hacia el Sol recibiendo rayos más perpendiculares y días más largos (verano), mientras el hemisferio sur queda inclinado en sentido opuesto recibiendo rayos oblicuos y menos horas de luz (invierno)."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_geo1_1",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Cuántos grados de longitud abarca cada huso horario y hacia qué dirección se adelanta el reloj?",
                    back = "15° por hora (360° / 24). Se suma 1 hora por cada 15° hacia el ESTE y se resta hacia el OESTE.",
                    hint = "La Tierra rota de oeste a este, por eso amanece primero en Japón que en América.",
                    tags = listOf("husos horarios")
                ),
                StudyFlashcard(
                    id = "fc_geo1_2",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué tipo de borde tectónico formó la Cordillera de los Andes y el Cinturón de Fuego del Pacífico?",
                    back = "Borde CONVERGENTE con subducción: una placa oceánica más densa (como Nazca) se hunde bajo una continental (Sudamericana), generando volcanes, cordilleras y megaterremotos.",
                    hint = "Las placas chocan de frente.",
                    tags = listOf("tectónica")
                ),
                StudyFlashcard(
                    id = "fc_geo1_3",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Por qué la proyección de Mercator hace que Groenlandia parezca tan grande como África?",
                    back = "Porque proyectar una esfera sobre un cilindro conserva ángulos (útil para navegar) pero distorsiona enormemente las áreas cerca de los polos (África es en realidad 14 veces mayor que Groenlandia).",
                    hint = "Ningún mapa plano puede conservar forma y área a la vez sin distorsión.",
                    tags = listOf("cartografía")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_geo1_1",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Si en el meridiano 0° son las 14:00 horas, ¿qué hora (en formato 24h) corresponde al meridiano 45° Este?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 17.0,
                        tolerance = 0.01,
                        unit = "h",
                        acceptedTextVariants = listOf("17:00", "17"),
                        placeholder = "Hora (ej. 17)"
                    ),
                    hint1 = "45° ÷ 15° = 3 horas de diferencia.",
                    hint2 = "Como es hacia el ESTE, se suman 3 horas a las 14:00.",
                    solutionExplanation = "45° E equivale a UTC +3 → 14:00 + 3 = 17:00 horas.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_geo1_2",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál es la causa principal de las estaciones del año en la Tierra?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "La distancia variable entre la Tierra y el Sol",
                            "La inclinación de 23.5° del eje terrestre combinada con el movimiento de traslación",
                            "La rotación de 24 horas sobre su eje",
                            "Las fases de la Luna"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "La excentricidad orbital es muy pequeña y causaría el mismo clima en ambos hemisferios.",
                            "Correcto: altera la inclinación de los rayos solares y la duración del día a lo largo del año.",
                            "La rotación causa el día y la noche, no las estaciones.",
                            "La Luna influye en las mareas, no en las estaciones."
                        )
                    ),
                    hint1 = "Piensa por qué julio es verano en el norte e invierno en el sur.",
                    hint2 = "Busca la inclinación axial.",
                    solutionExplanation = "La inclinación de 23.5° del eje durante la traslación produce las estaciones opuestas entre hemisferios.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo1_3",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué tipo de límite de placas caracteriza a la Falla de San Andrés en California?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Divergente", "Convergente de subducción", "Transformante (deslizamiento lateral)", "Intraplaca volcánica"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "En bordes divergentes las placas se separan.",
                            "En subducción una placa se hunde bajo otra.",
                            "Correcto: la placa del Pacífico y la Norteamericana rozan lateralmente acumulando tensión sísmica.",
                            "Está exactamente sobre un límite activo de placas."
                        )
                    ),
                    hint1 = "Las dos placas se deslizan de costado una junto a la otra.",
                    hint2 = "Genera fuertes terremotos sin formar grandes volcanes.",
                    solutionExplanation = "Es un borde transformante de desplazamiento lateral.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo1_4",
                    unitId = "geo_1_cartografia_geosfera",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Ordena las capas internas de la Tierra desde la superficie hacia el centro.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Corteza (oceánica y continental)",
                            "Manto (silicatos y corrientes de convección)",
                            "Núcleo externo (hierro y níquel líquidos; campo magnético)",
                            "Núcleo interno (hierro y níquel sólidos por presión extrema)"
                        )
                    ),
                    hint1 = "Empieza por la capa delgada donde vivimos.",
                    hint2 = "El núcleo externo es líquido y el interno es sólido.",
                    solutionExplanation = "Corteza → Manto → Núcleo externo → Núcleo interno.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "geo_2_climas_biomas",
            subjectId = SubjectId.GEOGRAPHY,
            order = 2,
            title = "Atmósfera, Climas Köppen y Biomas",
            subtitle = "Tiempo vs clima, factores climáticos, clasificación Köppen y ecosistemas",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "El clima de cualquier lugar del mundo se puede predecir combinando 4 palancas físicas: latitud, altitud, cercanía al mar y corrientes oceánicas. A partir de temperatura y lluvia nacen los grandes biomas de la Tierra.",
            sections = listOf(
                LessonSection(
                    title = "Tiempo atmosférico vs Clima y factores modificadores",
                    body = "El TIEMPO es el estado pasajero de la atmósfera hoy ('llueve esta tarde'); el CLIMA es el patrón estadístico durante al menos 30 años. Factores clave: (1) Latitud (más lejos del Ecuador, más frío), (2) Altitud (baja ~6.5 °C por cada 1,000 metros subidos: ¡por eso hay nieve en el Ecuador en los Andes!), (3) Continentalidad (el mar modera extremos térmicos) y (4) Corrientes marinas (corrientes frías como Humboldt generan desiertos costeros como Atacama).",
                    formulaOrKey = "Gradiente térmico vertical: -6.5 °C por cada 1,000 m de altitud",
                    formulaExplanation = "Experimenta en vivo con latitud y altitud en el Atlas Climático del Laboratorio de Geografía."
                ),
                LessonSection(
                    title = "Los 5 grandes grupos climáticos de Köppen",
                    body = "A — Tropicales (cálidos todo el año, >18 °C cada mes: selva y sabana).\nB — Secos (evaporación supera precipitación: desierto y estepa).\nC — Templados (estaciones marcadas, mediterráneo, oceánico, subtropical).\nD — Continentales (inviernos muy fríos bajo cero, grandes bosques boreales/taiga).\nE — Polares (todos los meses <10 °C: tundra y hielos perpetuos).",
                    formulaOrKey = "A Tropical | B Seco | C Templado | D Continental | E Polar",
                    formulaExplanation = "Los grandes desiertos (Sahara, Sonora, Atacama, Australia) se alinean cerca de los 25°-30° de latitud por aire seco descendente (célula de Hadley)."
                ),
                LessonSection(
                    title = "Relación clima-bioma y ciclo hidrológico",
                    body = "Cada combinación de calor y lluvia sostiene un bioma: Selva tropical (alta biodiversidad, lluvia constante), Sabana (estación seca/húmeda), Desierto (xerófitas), Bosque templado (caducifolios), Taiga (coníferas) y Tundra (permafrost sin árboles). Todo se alimenta del ciclo del agua (evaporación → condensación → precipitación → escorrentía/infiltración).",
                    formulaOrKey = "Sombra orográfica: ladera de barlovento húmeda | ladera de sotavento seca",
                    formulaExplanation = "Cuando aire húmedo sube una montaña se enfría y llueve; al bajar al otro lado desciende seco formando desiertos."
                )
            ),
            workedExample = WorkedExample(
                problem = "Una ciudad ecuatorial al nivel del mar tiene una temperatura media de 28 °C. Estima la temperatura en una ciudad andina a la misma latitud pero a 3,000 metros de altitud.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Aplica el gradiente térmico vertical estándar (-6.5 °C por cada 1,000 m).",
                        resolution = "Descenso térmico = 3 × 6.5 °C = 19.5 °C",
                        reasoning = "Al subir disminuye la presión atmosférica y el aire se expande y enfría."
                    ),
                    WorkedStep(
                        prompt = "Resta el descenso a la temperatura al nivel del mar.",
                        resolution = "T = 28 °C - 19.5 °C = 8.5 °C",
                        reasoning = "Pese a estar en el Ecuador, tiene clima frío de alta montaña."
                    ),
                    WorkedStep(
                        prompt = "Relaciona esto con los pisos térmicos.",
                        resolution = "A 3,000 m pasamos de piso cálido (selva) a piso frío/páramo andino.",
                        reasoning = "Por eso Quito o Bogotá tienen clima fresco todo el año pese a su baja latitud."
                    )
                ),
                finalAnswer = "Aproximadamente 8.5 °C (clima de montaña/frío)."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir tiempo meteorológico con clima",
                    wrongThinking = "'Hoy nevó fuerte, así que el calentamiento global no existe'.",
                    whyItFails = "Una nevada puntual es tiempo atmosférico (días); el cambio climático mide tendencias promedio globales de décadas.",
                    correctApproach = "Analogía: el clima es tu guardarropa anual; el tiempo es la ropa que eliges hoy."
                ),
                CommonMistake(
                    trapTitle = "Pensar que todos los desiertos están en el Ecuador",
                    wrongThinking = "Como el Ecuador es lo más caliente, allí están los grandes desiertos.",
                    whyItFails = "El Ecuador es húmedo (selvas del Amazonas y Congo) porque el aire cálido asciende y llueve. Los desiertos se concentran cerca de los trópicos (~30° N/S), donde el aire seco desciende.",
                    correctApproach = "0° = selvas lluviosas; ~30° = franja subtropical de grandes desiertos."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_4_evolucion_sistemas",
                    connectionTitle = "Biomas y adaptaciones evolutivas",
                    explanation = "Cactus con espinas en clima B o árboles con hojas anchas en clima A son adaptaciones directas a los factores climáticos."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_2_enlaces",
                    connectionTitle = "Efecto regulador térmico del océano",
                    explanation = "El alto calor específico del agua (por puentes de hidrógeno) hace que las costas tengan climas mucho más suaves que el interior continental."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre tiempo y clima y por qué los grandes desiertos del planeta suelen ubicarse cerca de los 30° de latitud y no en el Ecuador.",
                expectedKeywords = listOf("tiempo", "clima", "ecuador", "selva", "tropicos", "aire"),
                rubricChecks = listOf(
                    "Distinguí tiempo (corto plazo) de clima (promedio de décadas)",
                    "Expliqué que en el Ecuador el aire caliente húmedo sube formando lluvias y selvas",
                    "Expliqué que cerca de los 30° el aire desciende seco generando desiertos"
                ),
                modelSummary = "El tiempo es la condición momentánea de hoy y el clima es el patrón promedio de décadas. En el Ecuador el calor hace subir aire húmedo que se enfría y provoca lluvias diarias (selvas); ese mismo aire ya seco viaja y desciende alrededor de los 30° norte y sur, impidiendo nubes y creando los grandes desiertos como el Sahara o Sonora."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_geo2_1",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Cuáles son las 5 letras principales de la clasificación climática de Köppen?",
                    back = "A: Tropical\nB: Seco\nC: Templado\nD: Continental (frío con bosque)\nE: Polar",
                    hint = "Van de menor a mayor frío (con B intercalado para sequedad).",
                    tags = listOf("Köppen")
                ),
                StudyFlashcard(
                    id = "fc_geo2_2",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué efecto tiene la corriente marina fría de Humboldt sobre la costa occidental de Sudamérica?",
                    back = "Enfría el aire superficial impidiendo evaporación y lluvias, lo que produce el desierto costero hiperárido de Atacama y costas peruanas, a la vez que aporta enorme riqueza pesquera.",
                    hint = "Corriente fría = poca evaporación = costa seca.",
                    tags = listOf("corrientes")
                ),
                StudyFlashcard(
                    id = "fc_geo2_3",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué bioma se caracteriza por permafrost (suelo permanentemente congelado), musgos, líquenes y ausencia de árboles?",
                    back = "La Tundra (clima polar ET en altas latitudes o alta montaña).",
                    hint = "Está aún más al norte que la Taiga (bosque de coníferas).",
                    tags = listOf("biomas")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_geo2_1",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si la temperatura al nivel del mar es de 26 °C y el gradiente térmico es -6.5 °C cada 1,000 m, ¿qué temperatura estimada (en °C) habrá a 2,000 m de altitud?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 13.0,
                        tolerance = 0.2,
                        unit = "°C",
                        placeholder = "Temperatura en °C"
                    ),
                    hint1 = "2,000 m equivalen a 2 tramos de 1,000 m.",
                    hint2 = "26 - (2 × 6.5) = 26 - 13.",
                    solutionExplanation = "Baja 13 °C en total: 26 °C - 13 °C = 13 °C.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_geo2_2",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "En la clasificación de Köppen, ¿qué letra identifica a los climas SECOS (desierto y estepa)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Grupo A", "Grupo B", "Grupo C", "Grupo E"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "A corresponde a climas tropicales húmedos.",
                            "Correcto: B agrupa climas áridos (BW desierto) y semiáridos (BS estepa).",
                            "C corresponde a climas templados.",
                            "E corresponde a climas polares."
                        )
                    ),
                    hint1 = "Es el único grupo definido principalmente por escasez de precipitación y no solo por temperatura.",
                    hint2 = "BW y BS.",
                    solutionExplanation = "El grupo B de Köppen reúne los climas secos donde la evaporación supera la lluvia.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo2_3",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Por qué una ciudad en el centro de Asia o Norteamérica tiene veranos muy calurosos e inviernos gélidos frente a una ciudad costera a la misma latitud?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Por el factor de continentalidad (lejanía del efecto moderador térmico del océano)",
                            "Porque la Tierra gira más rápido en los continentes",
                            "Porque las costas no tienen atmósfera",
                            "Por mayor cercanía al Sol"
                        ),
                        correctIndex = 0,
                        distractorExplanations = listOf(
                            "Correcto: la tierra firme se calienta y enfría mucho más rápido que el agua oceánica, aumentando la amplitud térmica.",
                            "La rotación angular es idéntica.",
                            "Toda la superficie terrestre tiene atmósfera.",
                            "La latitud es la misma."
                        )
                    ),
                    hint1 = "Piensa en cuán rápido se calienta la arena de la playa vs el agua del mar.",
                    hint2 = "El mar amortigua los cambios bruscos de temperatura.",
                    solutionExplanation = "La continentalidad aumenta la amplitud térmica anual al faltar la inercia térmica del océano.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo2_4",
                    unitId = "geo_2_climas_biomas",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena estos biomas desde el Ecuador (0°) hacia los polos (90°).",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Selva ecuatorial (0°)",
                            "Desierto subtropical (~25°-30°)",
                            "Bosque templado (~40°-50°)",
                            "Taiga y Tundra polar (~60°-80°)"
                        )
                    ),
                    hint1 = "Recuerda la franja desértica cerca de los trópicos.",
                    hint2 = "Al final quedan los bosques boreales y la tundra helada.",
                    solutionExplanation = "La secuencia latitudinal típica es Selva → Desierto subtropical → Bosque templado → Taiga/Tundra.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "geo_3_demografia",
            subjectId = SubjectId.GEOGRAPHY,
            order = 3,
            title = "Geografía Humana, Demografía y Urbanización",
            subtitle = "Pirámides poblacionales, transición demográfica, migración e IDH",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 25,
            bigIdea = "Una pirámide poblacional es la radiografía del pasado y el futuro de un país: revela si habrá bono demográfico para crecer o envejecimiento acelerado que tensionará las pensiones y la salud.",
            sections = listOf(
                LessonSection(
                    title = "Indicadores demográficos y lectura de pirámides",
                    body = "El crecimiento natural es Natalidad menos Mortalidad; el crecimiento total incluye el saldo migratorio (inmigrantes menos emigrantes). Pirámide PROGRESIVA (base ancha, cima estrecha): población muy joven y alta natalidad. ESTACIONARIA (campana): equilibrio. REGRESIVA (base angosta, centro/cima anchos): baja natalidad y envejecimiento (ej. Japón, España).",
                    formulaOrKey = "Densidad = Población / Superficie (hab/km²)  |  Crec. Total = (Nac. - Def.) + (Inmig. - Emig.)",
                    formulaExplanation = "Una alta densidad no implica pobreza ni riqueza por sí sola (ej. Países Bajos y Japón son muy densos y altamente desarrollados)."
                ),
                LessonSection(
                    title = "Modelo de Transición Demográfica",
                    body = "Explica cómo pasan las sociedades de altas tasas de natalidad y mortalidad (Fase 1, crecimiento lento), a una caída rápida de la mortalidad gracias a medicina e higiene mientras la natalidad sigue alta (Fase 2, explosión demográfica), luego caída de la natalidad por urbanización y educación femenina (Fase 3) y finalmente bajas tasas en ambas con envejecimiento (Fase 4-5).",
                    formulaOrKey = "Fase 1 (Equilibrio alto) → Fase 2 (Explosión) → Fase 3 (Desaceleración) → Fase 4 (Envejecimiento)",
                    formulaExplanation = "Gran parte de América Latina está transitando de Fase 3 a Fase 4, entrando al cierre de su bono demográfico."
                ),
                LessonSection(
                    title = "Urbanización, migraciones e Índice de Desarrollo Humano (IDH)",
                    body = "Más del 55% de la humanidad vive en ciudades (en América Latina supera el 80%), creando megalópolis y áreas metropolitanas con retos de movilidad, vivienda y desigualdad espacial. Para medir desarrollo más allá del PIB, la ONU usa el IDH (0 a 1), combinando 3 dimensiones: esperanza de vida (salud), años de escolaridad (educación) e ingreso per cápita.",
                    formulaOrKey = "IDH (ONU) = Salud (esperanza de vida) + Educación (escolaridad) + Nivel de vida (INB per cápita)",
                    formulaExplanation = "Dos países con igual PIB pueden tener IDH muy distintos según cómo inviertan en salud y educación pública."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un país tiene una tasa de natalidad de 14 por cada 1,000 habitantes, mortalidad de 7‰, inmigración de 3‰ y emigración de 5‰. Calcula su crecimiento natural y crecimiento total (en ‰).",
                steps = listOf(
                    WorkedStep(
                        prompt = "Calcula el crecimiento natural (Natalidad - Mortalidad).",
                        resolution = "14‰ - 7‰ = +7‰ (0.7% anual)",
                        reasoning = "Nacen más personas de las que fallecen."
                    ),
                    WorkedStep(
                        prompt = "Calcula el saldo migratorio neto (Inmigración - Emigración).",
                        resolution = "3‰ - 5‰ = -2‰ (saldo migratorio negativo)",
                        reasoning = "Salen más personas del país de las que ingresan."
                    ),
                    WorkedStep(
                        prompt = "Suma ambos componentes para hallar el crecimiento demográfico total.",
                        resolution = "+7‰ + (-2‰) = +5‰ (0.5% anual)",
                        reasoning = "La población sigue creciendo, pero la emigración frena parte de su crecimiento natural."
                    )
                ),
                finalAnswer = "Crecimiento natural = +7‰  |  Crecimiento total = +5‰"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir PIB per cápita con IDH",
                    wrongThinking = "Creer que el IDH solo mide dinero o riqueza económica.",
                    whyItFails = "El IDH se creó precisamente para corregir la ceguera del PIB ante la salud y la educación.",
                    correctApproach = "IDH siempre integra 3 pilares: salud + educación + ingreso."
                ),
                CommonMistake(
                    trapTitle = "Confundir emigrante con inmigrante",
                    wrongThinking = "Usarlos indistintamente sin referencia geográfica.",
                    whyItFails = "Dependen del punto de vista del país de origen o destino.",
                    correctApproach = "E-migrante = sale (Exit); In-migrante = entra (In)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_3_revoluciones",
                    connectionTitle = "Revolución Industrial y transición demográfica",
                    explanation = "Vacunas, agua potable y agricultura mecanizada dispararon la Fase 2 de la transición demográfica desde el siglo XIX."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_4_precalculo",
                    connectionTitle = "Crecimiento exponencial y tasas porcentuales",
                    explanation = "Proyectar la población futura aplica tasas compuestas y funciones exponenciales/logísticas."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica qué información práctica le da a un gobierno ver una pirámide poblacional regresiva (base angosta) y qué tres dimensiones mide el IDH.",
                expectedKeywords = listOf("envejecimiento", "natalidad", "pensiones", "salud", "educacion", "ingreso"),
                rubricChecks = listOf(
                    "Interpreté base angosta como baja natalidad y envejecimiento futuro",
                    "Señalé implicaciones prácticas (menos población activa, mayor presión en pensiones y salud)",
                    "Nombré los 3 pilares del IDH (esperanza de vida, educación e ingreso)"
                ),
                modelSummary = "Una pirámide regresiva con base estrecha avisa que nacen pocos niños y pronto habrá muchos adultos mayores frente a menos trabajadores jóvenes, obligando al Estado a planear pensiones, salud geriátrica y productividad. Por otro lado, el IDH evalúa el bienestar combinando esperanza de vida (salud), años de educación e ingreso por persona."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_geo3_1",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué tres dimensiones componen el Índice de Desarrollo Humano (IDH) del PNUD?",
                    back = "1) Vida larga y saludable (esperanza de vida)\n2) Educación (años promedio y esperados de escolaridad)\n3) Nivel de vida digno (Ingreso Nacional Bruto per cápita).",
                    hint = "Salud + Educación + Ingreso.",
                    tags = listOf("IDH")
                ),
                StudyFlashcard(
                    id = "fc_geo3_2",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Por qué ocurre una 'explosión demográfica' en la Fase 2 de la Transición Demográfica?",
                    back = "Porque la mortalidad cae abruptamente (vacunas, antibióticos, agua potable) mientras la natalidad tarda todavía algunas décadas en bajar.",
                    hint = "Brecha temporal entre descenso de muertes y descenso de nacimientos.",
                    tags = listOf("transición demográfica")
                ),
                StudyFlashcard(
                    id = "fc_geo3_3",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué forma tiene la pirámide poblacional de un país envejecido con muy baja natalidad?",
                    back = "Forma regresiva (o de urna/hongo invertido): base muy estrecha y gran peso en grupos adultos y mayores.",
                    hint = "Menos niños que adultos de 40-60 años.",
                    tags = listOf("pirámides")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_geo3_1",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Una región tiene 400,000 habitantes en una superficie de 2,000 km². ¿Cuál es su densidad de población (en hab/km²)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 200.0,
                        tolerance = 0.5,
                        unit = "hab/km²",
                        placeholder = "Densidad"
                    ),
                    hint1 = "Densidad = Población / Área.",
                    hint2 = "400,000 / 2,000 = 400 / 2.",
                    solutionExplanation = "400,000 hab / 2,000 km² = 200 hab/km².",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_geo3_2",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué indicador NO forma parte de las tres dimensiones oficiales del Índice de Desarrollo Humano (IDH)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Esperanza de vida al nacer",
                            "Años de escolaridad",
                            "Ingreso Nacional Bruto per cápita",
                            "Extensión territorial en kilómetros cuadrados"
                        ),
                        correctIndex = 3,
                        distractorExplanations = listOf(
                            "Sí es el indicador de salud del IDH.",
                            "Sí es el indicador educativo del IDH.",
                            "Sí es el indicador de nivel de vida del IDH.",
                            "Correcto: el tamaño geográfico de un país no define su desarrollo humano."
                        )
                    ),
                    hint1 = "El IDH mide calidad de vida de las personas, no tamaño del mapa.",
                    hint2 = "Recuerda: salud, educación e ingreso.",
                    solutionExplanation = "El IDH integra salud, educación e ingreso per cápita; la superficie territorial no interviene.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo3_3",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Un país con pirámide poblacional de base muy estrecha y cúspide ancha enfrentará principalmente:",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Sobrepoblación infantil escolar",
                            "Envejecimiento demográfico y presión sobre sistemas de pensiones y salud",
                            "Explosión demográfica acelerada",
                            "Mortalidad infantil extrema"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Base estrecha indica justo lo contrario: pocos niños.",
                            "Correcto: menor proporción de trabajadores jóvenes sosteniendo a una cohorte creciente de adultos mayores.",
                            "La explosión corresponde a base muy ancha.",
                            "Una cúspide ancha refleja alta esperanza de vida."
                        )
                    ),
                    hint1 = "La base de la pirámide representa a niños y jóvenes (0-14 años).",
                    hint2 = "La parte alta representa a los adultos mayores.",
                    solutionExplanation = "Base angosta + cima ancha = baja natalidad y envejecimiento acelerado.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_geo3_4",
                    unitId = "geo_3_demografia",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena las 4 etapas clásicas del Modelo de Transición Demográfica.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Fase 1: Alta natalidad y alta mortalidad (crecimiento muy lento)",
                            "Fase 2: Cae la mortalidad mientras natalidad sigue alta (explosión)",
                            "Fase 3: Cae la natalidad por urbanización y educación (desaceleración)",
                            "Fase 4: Baja natalidad y baja mortalidad (estabilidad/envejecimiento)"
                        )
                    ),
                    hint1 = "Históricamente siempre desciende primero la mortalidad y después la natalidad.",
                    hint2 = "Termina en sociedades urbanas con bajas tasas en ambas variables.",
                    solutionExplanation = "El desfase entre la caída de la mortalidad (Fase 2) y la caída de la natalidad (Fase 3) explica el crecimiento poblacional moderno.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "geo_4_geopolitica",
            subjectId = SubjectId.GEOGRAPHY,
            order = 4,
            title = "Geopolítica, Economía Global y Sustentabilidad",
            subtitle = "Sectores económicos, globalización, bloques regionales y crisis climática",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 25,
            bigIdea = "La geografía económica y política explica cómo circulan mercancías, capitales, energía y poder por el planeta, y por qué el gran reto del siglo XXI es equilibrar desarrollo humano con límites ecológicos planetarios.",
            sections = listOf(
                LessonSection(
                    title = "Sectores económicos y cadenas globales de valor",
                    body = "Sector PRIMARIO: extracción de recursos naturales (agricultura, minería, pesca). SECUNDARIO: transformación industrial y construcción. TERCIARIO: servicios, comercio, transporte y turismo. CUATERNARIO: investigación científica, software, inteligencia artificial y alta tecnología (el de mayor valor agregado).",
                    formulaOrKey = "Primario (materias primas) → Secundario (manufactura) → Terciario (servicios) → Cuaternario (conocimiento)",
                    formulaExplanation = "Los países exportadores solo de materias primas sufren vulnerabilidad ante caídas de precios internacionales."
                ),
                LessonSection(
                    title = "Globalización y bloques económicos regionales",
                    body = "La globalización integra comercio, finanzas y cultura gracias a contenedores marítimos, tratados comerciales e internet, aunque genera asimetrías centro-periferia. Los Estados se agrupan en bloques con distintos niveles de integración: zona de libre comercio (T-MEC), unión aduanera (Mercosur) o unión económica y monetaria (Unión Europea con el Euro).",
                    formulaOrKey = "Libre comercio (sin aranceles internos) → Unión aduanera → Mercado común → Unión monetaria (UE)",
                    formulaExplanation = "Puntos geoestratégicos clave ('chokepoints'): Canal de Panamá, Canal de Suez, Estrecho de Malaca y Ormuz."
                ),
                LessonSection(
                    title = "Cambio climático y desarrollo sustentable",
                    body = "El efecto invernadero natural mantiene la Tierra habitable (~15 °C), pero la quema masiva de combustibles fósiles (CO₂, CH₄) lo intensifica provocando calentamiento global, deshielo, acidificación oceánica y eventos extremos. El desarrollo sustentable (Informe Brundtland) satisface las necesidades presentes sin comprometer la capacidad de las generaciones futuras.",
                    formulaOrKey = "Sustentabilidad = Viabilidad Económica + Equidad Social + Preservación Ecológica",
                    formulaExplanation = "La transición energética hacia renovables (solar, eólica) y eficiencia busca desacoplar crecimiento económico de emisiones."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un teléfono inteligente se diseña en California, usa litio extraído en Sudamérica, chips fabricados en Taiwán y se ensambla en Asia antes de venderse en tu ciudad. Clasifica cada eslabón por sector económico.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Clasifica la extracción de litio.",
                        resolution = "Sector PRIMARIO (minería extractiva de materia prima).",
                        reasoning = "Obtiene el recurso directamente de la naturaleza."
                    ),
                    WorkedStep(
                        prompt = "Clasifica la fabricación de chips y ensamblaje físico.",
                        resolution = "Sector SECUNDARIO (industria manufacturera de transformación).",
                        reasoning = "Transforma materias primas en bienes físicos."
                    ),
                    WorkedStep(
                        prompt = "Clasifica el diseño/I+D y la venta en tiendas.",
                        resolution = "Diseño/software = Sector CUATERNARIO (conocimiento); distribución y venta = Sector TERCIARIO (servicios).",
                        reasoning = "Este ejemplo resume qué es una cadena global de valor y dónde se concentra el mayor margen económico."
                    )
                ),
                finalAnswer = "Litio (Primario) → Chips/Ensamble (Secundario) → Venta (Terciario) → Diseño/Software (Cuaternario)."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que el efecto invernadero es malo en sí mismo",
                    wrongThinking = "Sin efecto invernadero la Tierra tendría un clima perfecto.",
                    whyItFails = "Sin el efecto invernadero natural, la temperatura media terrestre sería de unos -18 °C (planeta congelado).",
                    correctApproach = "El problema es la INTENSIFICACIÓN antropogénica del efecto invernadero por exceso de gases (CO₂, CH₄)."
                ),
                CommonMistake(
                    trapTitle = "Confundir agotamiento de la capa de ozono con calentamiento global",
                    wrongThinking = "El agujero de ozono es la causa principal del cambio climático.",
                    whyItFails = "El daño al ozono estratosférico fue causado por gases CFC (dejando pasar radiación UV) y está recuperándose tras el Protocolo de Montreal; el calentamiento global se debe principalmente a CO₂ y metano.",
                    correctApproach = "Son dos fenómenos atmosféricos distintos, con causas y tratados internacionales separados."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_4_acidos_organica",
                    connectionTitle = "Combustibles fósiles y acidificación oceánica",
                    explanation = "Quemar hidrocarburos emite CO₂; al disolverse en el mar forma ácido carbónico bajando el pH oceánico."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_4_siglo_xx",
                    connectionTitle = "Origen histórico de la Unión Europea y globalización",
                    explanation = "La integración europea nació tras la 2ª Guerra Mundial para volver impensable otra guerra entre Francia y Alemania."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre el efecto invernadero natural y el calentamiento global actual, y qué significa realmente 'desarrollo sustentable'.",
                expectedKeywords = listOf("invernadero", "natural", "co2", "fosiles", "sustentable", "futuras"),
                rubricChecks = listOf(
                    "Expliqué que el efecto invernadero natural hace habitable la Tierra",
                    "Señalé que los gases de combustibles fósiles (CO₂/metano) retienen demasiado calor",
                    "Definí desarrollo sustentable como equilibrio entre presente y generaciones futuras (economía, sociedad y ambiente)"
                ),
                modelSummary = "El efecto invernadero natural es una manta atmosférica que mantiene el planeta templado y habitable; el calentamiento global actual ocurre porque al quemar carbón, petróleo y gas agregamos exceso de CO₂ y metano que engrosan esa manta. El desarrollo sustentable busca satisfacer el bienestar económico y social de hoy sin agotar ni destruir los ecosistemas de las generaciones futuras."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_geo4_1",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Cuál es la diferencia entre una Zona de Libre Comercio (como el T-MEC) y una Unión Económica y Monetaria (como la Eurozona)?",
                    back = "La zona de libre comercio elimina aranceles internos entre miembros, pero cada país conserva su moneda y aranceles externos; la unión económica y monetaria añade libre circulación de personas/capitales, políticas comunes y moneda única.",
                    hint = "La UE representa el nivel más profundo de integración regional.",
                    tags = listOf("bloques")
                ),
                StudyFlashcard(
                    id = "fc_geo4_2",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Qué actividades pertenecen al sector CUATERNARIO de la economía?",
                    back = "Investigación científica (I+D), desarrollo de software, inteligencia artificial, biotecnología y alta consultoría basada en conocimiento e innovación.",
                    hint = "Va más allá de los servicios tradicionales del sector terciario.",
                    tags = listOf("economía")
                ),
                StudyFlashcard(
                    id = "fc_geo4_3",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    front = "¿Por qué el Canal de Panamá y el Canal de Suez son puntos geoestratégicos críticos?",
                    back = "Porque ahorran miles de kilómetros de navegación marítima conectando océanos principales (Atlántico-Pacífico y Mediterráneo-Índico); cualquier bloqueo afecta cadenas globales de suministro.",
                    hint = "Pasos marítimos estrechos o 'chokepoints'.",
                    tags = listOf("geopolítica")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_geo4_1",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿A qué sector económico pertenece el desarrollo de software, investigación biomédica e inteligencia artificial?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Sector primario", "Sector secundario", "Sector terciario básico", "Sector cuaternario"),
                        correctIndex = 3,
                        distractorExplanations = listOf(
                            "El primario extrae recursos naturales.",
                            "El secundario manufactura bienes físicos.",
                            "El terciario cubre comercio y servicios generales.",
                            "Correcto: el cuaternario concentra conocimiento, I+D y alta tecnología."
                        )
                    ),
                    hint1 = "Es la economía basada en conocimiento e innovación.",
                    hint2 = "Se añade como cuarto nivel tras el terciario.",
                    solutionExplanation = "Las actividades de investigación, software e innovación pertenecen al sector cuaternario.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo4_2",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué afirmación distingue correctamente el cambio climático actual del efecto invernadero natural?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "El efecto invernadero natural no existe; es 100% artificial",
                            "El efecto invernadero natural hace habitable la Tierra, pero el exceso humano de CO₂ y metano lo intensifica peligrosamente",
                            "Ambos fenómenos son causados exclusivamente por el agujero de ozono",
                            "El calentamiento global solo afecta a los desiertos"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Sin el efecto natural la Tierra estaría congelada a -18 °C.",
                            "Correcto: el desbalance proviene del aumento acelerado de gases de efecto invernadero por combustibles fósiles.",
                            "El ozono estratosférico (CFC) es un problema distinto.",
                            "De hecho el Ártico se calienta aún más rápido que el promedio global."
                        )
                    ),
                    hint1 = "Piensa en la temperatura que tendría la Tierra sin atmósfera reteniendo calor.",
                    hint2 = "La palabra clave es 'intensificación' por emisiones humanas.",
                    solutionExplanation = "El calentamiento global deriva de la intensificación antropogénica de un efecto atmosférico originalmente natural.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo4_3",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué bloque económico regional presenta el MAYOR grado de integración (mercado común, parlamento y moneda única en gran parte de sus miembros)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("T-MEC", "Unión Europea (UE)", "APEC", "OPEP"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "El T-MEC es un tratado de libre comercio sin moneda común ni libre tránsito laboral total.",
                            "Correcto: la UE alcanza la unión económica y monetaria (Eurozona).",
                            "APEC es un foro de cooperación económica no vinculante.",
                            "OPEP es una organización de países exportadores de petróleo."
                        )
                    ),
                    hint1 = "Comparte el Euro y libre circulación de ciudadanos entre muchos miembros.",
                    hint2 = "Nació tras la 2ª Guerra Mundial en Europa.",
                    solutionExplanation = "La Unión Europea es el proceso de integración supranacional más avanzado del mundo.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_geo4_4",
                    unitId = "geo_4_geopolitica",
                    subjectId = SubjectId.GEOGRAPHY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena estos niveles de integración económica desde el más básico hasta el más profundo.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Zona de libre comercio (eliminación de aranceles internos)",
                            "Unión aduanera (arancel externo común frente a terceros)",
                            "Mercado común (libre circulación de capitales y personas)",
                            "Unión económica y monetaria (moneda única y banco central común)"
                        )
                    ),
                    hint1 = "Primero se quitan aranceles entre socios, al final se unifica la moneda.",
                    hint2 = "Libre comercio → Unión aduanera → Mercado común → Unión monetaria.",
                    solutionExplanation = "Cada fase añade una capa mayor de coordinación y cesión de soberanía económica.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        )
    )
}
