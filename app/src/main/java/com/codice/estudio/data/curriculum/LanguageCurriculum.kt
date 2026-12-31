package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object LanguageCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "lang_1_sintaxis",
            subjectId = SubjectId.LANGUAGE,
            order = 1,
            title = "Morfosintaxis y Estructura de la Oración",
            subtitle = "Sujeto, predicado, complementos verbales y oraciones compuestas",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La sintaxis no es memorizar etiquetas: es la arquitectura lógica del pensamiento. Quien domina cómo se articulan sujeto, verbo y complementos escribe con precisión quirúrgica y detecta ambigüedades al instante.",
            sections = listOf(
                LessonSection(
                    title = "Identificar el Sujeto sin caer en trampas",
                    body = "Preguntar '¿quién?' falla a menudo (en 'Me gustan los libros', el sujeto es 'los libros', no 'yo'). La prueba INFALIBLE es la concordancia de número con el verbo: cambia el verbo de singular a plural; el sintagma obligado a cambiar con él es el sujeto.",
                    formulaOrKey = "Prueba de concordancia: 'Me gusta la novela' → 'Me gustan las novelas' (Sujeto = las novelas)",
                    formulaExplanation = "El sujeto nunca va encabezado por preposición ('A mí' es Complemento Indirecto, jamás sujeto)."
                ),
                LessonSection(
                    title = "Complemento Directo (CD), Indirecto (CI) y Circunstancial (CC)",
                    body = "El CD recibe directamente la acción verbal y puede sustituirse por 'lo, la, los, las' (y pasa a sujeto en voz pasiva). El CI señala al destinatario o beneficiario y se sustituye por 'le, les'. El CC expresa tiempo, lugar, modo, causa o instrumento y suele admitir omisión sin destruir la gramática básica.",
                    formulaOrKey = "CD → lo/la/los/las   |   CI → le/les   |   Atributo (ser/estar/parecer) → lo",
                    formulaExplanation = "Ejemplo: 'Entregué el ensayo (CD: lo) a la profesora (CI: le) ayer (CCT)' → 'Se lo entregué ayer'."
                ),
                LessonSection(
                    title = "Oraciones compuestas: coordinación y subordinación",
                    body = "Coordinadas unen proposiciones de igual jerarquía (copulativas: y/ni; adversativas: pero/sin embargo; disyuntivas: o). Subordinadas insertan una proposición dependiente dentro de otra principal cumpliendo rol sustantivo, adjetivo (relativo) o adverbial (causa, condición, concesión).",
                    formulaOrKey = "Coordinada: 'Estudié mucho, pero faltó tiempo'  |  Subordinada: 'El libro que leíste es brillante'",
                    formulaExplanation = "Practica analizando oraciones palabra por palabra en el Taller de Lengua."
                )
            ),
            workedExample = WorkedExample(
                problem = "Analiza sintácticamente la oración: 'A los estudiantes les sorprendió la complejidad del experimento ayer'.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Localiza el verbo conjugado y aplica la prueba de concordancia para hallar el sujeto.",
                        resolution = "Verbo: 'sorprendió' (singular). Si lo pasamos a plural ('sorprendieron'), cambia 'la complejidad' → 'las complejidades'.",
                        reasoning = "Por tanto, el Sujeto es 'la complejidad del experimento' (aunque aparezca detrás del verbo)."
                    ),
                    WorkedStep(
                        prompt = "Identifica la función de 'A los estudiantes' y 'les'.",
                        resolution = "Son Complemento Indirecto (CI duplicado con el pronombre 'les').",
                        reasoning = "Va encabezado por 'a' y se conmuta por 'les', nunca concuerda con el verbo."
                    ),
                    WorkedStep(
                        prompt = "Clasifica el elemento restante ('ayer').",
                        resolution = "'ayer' es Complemento Circunstancial de Tiempo (CCT).",
                        reasoning = "Sitúa temporalmente el evento y puede suprimirse conservando el sentido nuclear."
                    )
                ),
                finalAnswer = "Sujeto: 'la complejidad del experimento' | CI: 'A los estudiantes / les' | CCT: 'ayer'"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Asumir que el sujeto siempre va al principio de la oración",
                    wrongThinking = "En 'Me faltan dos páginas', decir que el sujeto es 'yo' (tácito).",
                    whyItFails = "El verbo 'faltan' está en 3ª persona plural, por lo que no puede concordar con 'yo'.",
                    correctApproach = "Cambia el número del verbo ('falta una página') y verás que el sujeto real es 'dos páginas'."
                ),
                CommonMistake(
                    trapTitle = "Laísmo y leísmo indebido al sustituir CD y CI",
                    wrongThinking = "Escribir 'La dije la verdad' en lugar de 'Le dije la verdad'.",
                    whyItFails = "'A ella' es destinataria (CI), no objeto directo (CD = 'la verdad').",
                    correctApproach = "Para CI usa siempre 'le / les' sin importar el género."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_1_algebra",
                    connectionTitle = "Estructura jerárquica y paréntesis lógicos",
                    explanation = "Las oraciones subordinadas anidan proposiciones igual que las expresiones algebraicas anidan paréntesis."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_1_antiguedad",
                    connectionTitle = "Herencia latina del español",
                    explanation = "El paso de los casos latinos a preposiciones y pronombres clíticos explica por qué distinguimos CD y CI."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica cómo encontrar el sujeto real de cualquier oración en español usando la prueba de concordancia y cómo distinguir CD de CI.",
                expectedKeywords = listOf("concordancia", "verbo", "numero", "sujeto", "directo", "indirecto"),
                rubricChecks = listOf(
                    "Expliqué la prueba de cambiar el verbo entre singular y plural",
                    "Distinguí la sustitución pronominal de CD (lo/la) y CI (le/les)",
                    "Aclaré que el sujeto puede ir detrás del verbo y no lleva preposición"
                ),
                modelSummary = "Para hallar el sujeto sin equivocarte, cambia el verbo de singular a plural: la parte que está obligada a cambiar de número para que suene gramatical es el sujeto. Luego, el complemento directo se reemplaza por lo/la/los/las (y pasa a sujeto en pasiva), mientras el indirecto designa al destinatario y se reemplaza por le/les."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_lang1_1",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Cuál es el sujeto en la oración 'Había muchas estrellas en el cielo'?",
                    back = "Es una oración IMPERSONAL (carece de sujeto). 'Muchas estrellas' es Complemento Directo ('Las había'), por eso es incorrecto decir 'habían muchas estrellas'.",
                    hint = "El verbo 'haber' existencial siempre se conjuga en 3ª persona singular.",
                    tags = listOf("impersonal", "concordancia")
                ),
                StudyFlashcard(
                    id = "fc_lang1_2",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué verbos llevan Atributo en lugar de Complemento Directo?",
                    back = "Los verbos copulativos: ser, estar y parecer (ej. 'El problema parece sencillo' → 'Lo parece', pero no admite voz pasiva).",
                    hint = "Unen el sujeto con una cualidad o estado.",
                    tags = listOf("predicado nominal")
                ),
                StudyFlashcard(
                    id = "fc_lang1_3",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué nexo introduce una subordinada concesiva (expresa un obstáculo que no impide la acción)?",
                    back = "'Aunque', 'a pesar de que', 'por más que'. Ej: 'Aunque llovió intensamente, continuaron la caminata'.",
                    hint = "No confundir con causal ('porque') ni condicional ('si').",
                    tags = listOf("subordinadas")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_lang1_1",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "En la oración 'A María le interesan las novelas históricas', ¿cuál es el sujeto?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("A María", "le", "las novelas históricas", "Sujeto tácito (ella)"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "'A María' lleva preposición y es Complemento Indirecto.",
                            "'le' es un pronombre de Complemento Indirecto.",
                            "Correcto: si cambias el verbo a singular ('interesa'), debe cambiar a 'la novela histórica'.",
                            "El verbo está en plural ('interesan'), incompatible con 'ella'."
                        )
                    ),
                    hint1 = "Cambia 'interesan' por 'interesa' y mira qué sintagma cambia.",
                    hint2 = "El sujeto nunca empieza con la preposición 'a'.",
                    solutionExplanation = "Por concordancia verbal ('interesan' ↔ 'las novelas históricas'), el sujeto es 'las novelas históricas'.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang1_2",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué oración presenta un uso CORRECTO del verbo 'haber' impersonal?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Habían demasiadas personas en el auditorio",
                            "Hubieron varios errores en el borrador",
                            "Hubo varias soluciones posibles al problema",
                            "Han habido muchas lluvias este mes"
                        ),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Incorrecto: 'demasiadas personas' es CD, no sujeto; debe ser 'Había'.",
                            "Incorrecto: debe ir en singular ('Hubo varios errores').",
                            "Correcto: 'haber' con sentido de existencia se mantiene siempre en 3ª persona del singular.",
                            "Incorrecto: debe decirse 'Ha habido muchas lluvias'."
                        )
                    ),
                    hint1 = "Cuando 'haber' significa 'existir', solo se conjuga en singular.",
                    hint2 = "Descarta 'habían', 'hubieron' y 'han habido'.",
                    solutionExplanation = "Como verbo impersonal, 'haber' permanece invariable en singular: 'Hubo varias soluciones'.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang1_3",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "En 'El jurado otorgó el premio a la científica', ¿qué función cumple 'el premio'?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Sujeto", "Complemento Directo", "Complemento Indirecto", "Complemento Circunstancial"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "El sujeto es 'El jurado'.",
                            "Correcto: se sustituye por 'lo' ('El jurado lo otorgó') y en pasiva es 'El premio fue otorgado'.",
                            "El CI es 'a la científica' ('le otorgó el premio').",
                            "No indica lugar, tiempo ni modo."
                        )
                    ),
                    hint1 = "Sustitúyelo por un pronombre: ¿dices 'lo otorgó' o 'le otorgó'?",
                    hint2 = "Pasa la oración a voz pasiva.",
                    solutionExplanation = "'El premio' es Complemento Directo porque recibe directamente la acción de otorgar y admite conmutación por 'lo'.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_lang1_4",
                    unitId = "lang_1_sintaxis",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena el procedimiento confiable para analizar sintácticamente una oración simple.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Localizar el verbo conjugado (núcleo del predicado)",
                            "Aplicar la prueba de concordancia para delimitar el Sujeto",
                            "Separar el Predicado y distinguir si el verbo es copulativo o predicativo",
                            "Identificar CD, CI y Complementos Circunstanciales mediante sustituciones"
                        )
                    ),
                    hint1 = "El verbo es siempre el ancla que organiza toda la oración.",
                    hint2 = "Antes de buscar complementos del predicado debes aislar el sujeto.",
                    solutionExplanation = "Verbo → Sujeto por concordancia → Tipo de predicado → Complementos.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "lang_2_argumentacion",
            subjectId = SubjectId.LANGUAGE,
            order = 2,
            title = "Comprensión Lectora y Argumentación",
            subtitle = "Tesis, premisas, inferencias, marcadores discursivos y falacias lógicas",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "Leer críticamente no es repetir lo que dice un texto, sino desmontar su esqueleto: distinguir hechos verificables de opiniones, identificar la tesis central y detectar falacias disfrazadas de lógica.",
            sections = listOf(
                LessonSection(
                    title = "Anatomía de un texto argumentativo",
                    body = "Todo ensayo o artículo de opinión se sostiene en tres piezas: (1) TESIS (la postura defendible que el autor quiere probar), (2) ARGUMENTOS (datos, ejemplos, autoridad o razonamientos causales que la respaldan) y (3) CONTRAARGUMENTO + REFUTACIÓN (anticipar la objeción contraria y responderla, lo que da máxima solidez).",
                    formulaOrKey = "Tema (de qué habla) ≠ Tesis (qué sostiene sobre ese tema en una afirmación completa)",
                    formulaExplanation = "Ejemplo: Tema = 'Educación digital'. Tesis = 'El uso sin guía de pantallas en aula reduce la comprensión lectora profunda'."
                ),
                LessonSection(
                    title = "Falacias lógicas más comunes en exámenes y medios",
                    body = "Una falacia parece un argumento sólido pero tiene un error lógico estructural: Ad Hominem (atacar a la persona en vez de su argumento), Falso Dilema (reducir un problema complejo a solo dos opciones extremas), Hombre de Paja (caricaturizar la postura rival para refutarla fácil) y Post Hoc (creer que porque B ocurrió después de A, A causó B).",
                    formulaOrKey = "Correlación ≠ Causalidad   |   Atacar al mensajero ≠ Refutar el mensaje",
                    formulaExplanation = "Detectar falacias protege tu pensamiento crítico y es clave en pruebas preuniversitarias."
                ),
                LessonSection(
                    title = "Marcadores discursivos y niveles de lectura",
                    body = "Los conectores son señales de tránsito del pensamiento: oposición ('no obstante, sin embargo'), consecuencia ('por consiguiente, de ahí que'), causa ('puesto que, dado que') y concesión ('si bien, aunque'). Un lector maduro combina lectura literal, inferencial (deducir lo implícito) y crítica.",
                    formulaOrKey = "Lectura literal (qué dice) → Inferencial (qué implica) → Crítica (qué tan sólido es)",
                    formulaExplanation = "En preguntas de inferencia, una respuesta válida debe deducirse estrictamente del texto sin inventar información externa."
                )
            ),
            workedExample = WorkedExample(
                problem = "Lee el fragmento: 'No debemos escuchar la propuesta ecológica de Ana porque ella no tiene título en biología y además conduce un auto viejo'. ¿Qué falacia comete?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Separa la propuesta discutida de los ataques personales.",
                        resolution = "No se analiza ningún dato ni falla de la propuesta ecológica de Ana.",
                        reasoning = "El hablante desvía la atención del argumento hacia rasgos de quien habla."
                    ),
                    WorkedStep(
                        prompt = "Identifica el tipo de falacia.",
                        resolution = "Falacia Ad Hominem (y variante 'tu quoque' al señalar su auto).",
                        reasoning = "Una propuesta puede ser válida o inválida independientemente de las contradicciones personales de su autor."
                    ),
                    WorkedStep(
                        prompt = "Formula cómo sería una crítica lógica válida.",
                        resolution = "Evaluar costos, evidencia científica y viabilidad concreta de la propuesta.",
                        reasoning = "Atacar las premisas, nunca al emisor."
                    )
                ),
                finalAnswer = "Falacia Ad Hominem (descalifica a la persona en vez de refutar la tesis)."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir el TEMA con la TESIS",
                    wrongThinking = "Responder que la tesis de un texto es 'El cambio climático'.",
                    whyItFails = "'El cambio climático' es un sintagma nominal (el tema), no afirma ni defiende ninguna postura.",
                    correctApproach = "Una tesis siempre es una oración completa que puede ser debatida ('La transición energética requiere impuestos al carbono')."
                ),
                CommonMistake(
                    trapTitle = "Elegir inferencias que son verdaderas en el mundo real pero NO están apoyadas en el texto",
                    wrongThinking = "Marcar una opción en comprensión lectora solo porque suena cierta en la vida real.",
                    whyItFails = "En comprensión lectora se evalúa lo que se deduce del texto dado, no conocimiento externo no sustentado.",
                    correctApproach = "Busca siempre el rastro textual concreto que respalda tu inferencia."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_4_siglo_xx",
                    connectionTitle = "Análisis crítico de propaganda y fuentes",
                    explanation = "Desmontar falacias y sesgos es exactamente lo que hacen los historiadores al evaluar fuentes primarias."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.BIOLOGY,
                    targetUnitId = "bio_4_evolucion_sistemas",
                    connectionTitle = "Correlación vs causalidad en ciencia",
                    explanation = "Distinguir coincidencia de causa real es la base del método científico y los ensayos clínicos."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre el tema de un texto y su tesis, y pon un ejemplo propio de una falacia de falso dilema o ad hominem.",
                expectedKeywords = listOf("tema", "tesis", "postura", "argumento", "falacia", "evidencia"),
                rubricChecks = listOf(
                    "Expliqué que el tema es el asunto general y la tesis es la postura concreta",
                    "Definí qué hace a una falacia lógicamente inválida",
                    "Incluí un ejemplo claro y original"
                ),
                modelSummary = "El tema solo nombra de qué trata un texto (por ejemplo, 'la inteligencia artificial'), mientras la tesis es la afirmación debatible que el autor defiende con argumentos y evidencia. Una falacia parece razonable pero hace trampa lógica, como el falso dilema: 'o prohíbes la IA por completo o destruirá todos los empleos', ignorando soluciones intermedias."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_lang2_1",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿En qué consiste la falacia del 'Hombre de Paja'?",
                    back = "En distorsionar, exagerar o simplificar absurdamente la postura del oponente para refutar esa versión falsa en lugar de su argumento real.",
                    hint = "Construyes un muñeco fácil de derribar.",
                    tags = listOf("falacias")
                ),
                StudyFlashcard(
                    id = "fc_lang2_2",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué relación lógica introducen los conectores 'por consiguiente', 'en consecuencia' y 'de ahí que'?",
                    back = "Relación de consecuencia o conclusión derivada de una premisa anterior.",
                    hint = "Introducen el efecto o resultado.",
                    tags = listOf("conectores")
                ),
                StudyFlashcard(
                    id = "fc_lang2_3",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué es una falacia 'Post hoc ergo propter hoc'?",
                    back = "Asumir erróneamente que, porque el evento B ocurrió después del evento A, entonces A causó necesariamente a B (confundir secuencia temporal con causalidad).",
                    hint = "Ej. 'Me puse esta camisa y ganó mi equipo; mi camisa da suerte'.",
                    tags = listOf("falacias")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_lang2_1",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "'O reducimos el presupuesto de cultura a cero o el país quebrará este año'. ¿Qué falacia lógica representa?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Falso dilema (falsa dicotomía)", "Ad hominem", "Apelación a la autoridad", "Petición de principio"),
                        correctIndex = 0,
                        distractorExplanations = listOf(
                            "Correcto: presenta solo dos extremos artificiales ocultando múltiples alternativas intermedias.",
                            "No ataca personalmente a ningún individuo.",
                            "No cita a un supuesto experto para validar el argumento.",
                            "No repite la conclusión dentro de la premisa."
                        )
                    ),
                    hint1 = "Fíjate en la estructura excluyente 'O esto extremo... o aquello extremo'.",
                    hint2 = "¿Existen opciones intermedias que se están ocultando?",
                    solutionExplanation = "Es un falso dilema porque reduce un debate presupuestario complejo a únicamente dos salidas extremas.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_lang2_2",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál de las siguientes opciones está redactada como una TESIS y no simplemente como un tema?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "El transporte público en las grandes ciudades",
                            "Historia del ferrocarril en América Latina",
                            "Invertir en transporte ferroviario eléctrico reduce la desigualdad urbana y las emisiones",
                            "Ventajas y desventajas del teletrabajo"
                        ),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Solo enuncia el asunto sin postura.",
                            "Es un título expositivo/temático.",
                            "Correcto: formula una afirmación concreta, debatible y susceptible de respaldarse con datos.",
                            "Enuncia un tema balanceado sin asumir una posición."
                        )
                    ),
                    hint1 = "Una tesis tiene verbo conjugado y toma postura.",
                    hint2 = "Pregúntate ante cuál opción alguien podría decir 'estoy de acuerdo' o 'en desacuerdo'.",
                    solutionExplanation = "Solo la tercera opción plantea una afirmación defendible con verbo y postura clara.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang2_3",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Completa con el conector adecuado: 'El experimento siguió el protocolo con rigor; __________, los resultados contradijeron la hipótesis inicial.'",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("por lo tanto", "sin embargo", "es decir", "porque"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "'Por lo tanto' indica consecuencia esperada, no contraste.",
                            "Correcto: introduce una oposición o contraste respecto a lo esperado.",
                            "'Es decir' reformula o aclara lo mismo.",
                            "'Porque' introduce una causa."
                        )
                    ),
                    hint1 = "La segunda parte expresa algo inesperado frente a la primera.",
                    hint2 = "Necesitas un conector adversativo.",
                    solutionExplanation = "'Sin embargo' marca el contraste entre el rigor del protocolo y la refutación inesperada de la hipótesis.",
                    errorCategory = ErrorCategory.INTERPRETACION
                ),
                PracticeQuestion(
                    id = "q_lang2_4",
                    unitId = "lang_2_argumentacion",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena la estructura clásica de un ensayo argumentativo sólido.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Introducción con contexto y formulación clara de la tesis",
                            "Cuerpo argumentativo con evidencias, datos y razonamientos",
                            "Presentación de contraargumento relevante y su refutación",
                            "Conclusión que sintetiza la demostración y proyecta implicaciones"
                        )
                    ),
                    hint1 = "La tesis abre el camino; la conclusión cierra el arco.",
                    hint2 = "Incluir y refutar un contraargumento fortalece el cuerpo antes de concluir.",
                    solutionExplanation = "Introducción/Tesis → Argumentos → Contraargumento y refutación → Conclusión.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "lang_3_ortografia",
            subjectId = SubjectId.LANGUAGE,
            order = 3,
            title = "Ortografía Razonada y Puntuación Estructural",
            subtitle = "Acentuación, hiatos, tilde diacrítica, porqués y uso exacto de la coma",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 20,
            bigIdea = "La puntuación y la tilde no son adornos ni pausas para respirar: son operadores sintácticos que cambian radicalmente el significado de una frase ('Vamos a comer, niños' vs 'Vamos a comer niños').",
            sections = listOf(
                LessonSection(
                    title = "Reglas generales, diptongos y el hiato que rompe la regla",
                    body = "Agudas (última sílaba): tilde si terminan en n, s o vocal. Graves/Llanas (penúltima): tilde si NO terminan en n, s ni vocal. Esdrújulas y sobresdrújulas: SIEMPRE llevan tilde. Regla de oro del HIATO ACENTUAL: cuando una vocal cerrada tónica (í, ú) va junto a una abierta (a, e, o), SIEMPRE lleva tilde aunque contradiga las reglas generales (ej. 'país', 'baúl', 'raíz', 'hacía').",
                    formulaOrKey = "Vocales abiertas: a, e, o  |  Cerradas: i, u  |  Hiato acentual: ma-íz, frí-o, a-centú-a",
                    formulaExplanation = "Nota RAE actual: 'guion', 'fue', 'fui', 'vio', 'dio' y 'solo' / demostrativos no necesitan tilde."
                ),
                LessonSection(
                    title = "Tilde diacrítica y los cuatro 'porqués'",
                    body = "La tilde diacrítica distingue monosílabos idénticos: tú (pronombre) vs tu (posesivo); él vs el; mí vs mi; sí (afirmación/pronombre) vs si (condición); dé (verbo dar) vs de; sé (saber/ser) vs se; más (cantidad) vs mas (pero); té (bebida) vs te.",
                    formulaOrKey = "por qué (pregunta) | porque (causa) | el porqué (sustantivo = motivo) | por que (= por el cual)",
                    formulaExplanation = "Truco infalible: 'el porqué' siempre admite plural ('los porqués') y artículo delante."
                ),
                LessonSection(
                    title = "La coma criminal y el punto y coma",
                    body = "JAMÁS pongas coma entre sujeto y verbo ('El director, anunció...' es incorrecto salvo que encierre un inciso con DOS comas: 'El director, tras reunirse, anunció...'). Usa coma para vocativos ('Ana, ven aquí'), incisos explicativos y conectores. Usa punto y coma (;) para separar oraciones estrechamente relacionadas o enumeraciones complejas que ya contienen comas.",
                    formulaOrKey = "Coma criminal prohibida: [Sujeto] ❌, [Verbo]   |   Vocativo obligatorio: 'Gracias, profe'",
                    formulaExplanation = "Un mal uso de la coma puede invertir quién realiza la acción."
                )
            ),
            workedExample = WorkedExample(
                problem = "Elige la escritura correcta para los cuatro espacios: 'No entiendo _____ (1) te fuiste sin explicar el _____ (2); supongo que fue _____ (3) tenías prisa, aunque la razón _____ (4) discutimos era menor.'",
                steps = listOf(
                    WorkedStep(
                        prompt = "Analiza (1): es una pregunta indirecta ('no entiendo por qué...').",
                        resolution = "(1) por qué (separado y con tilde)",
                        reasoning = "Toda interrogativa directa o indirecta usa 'qué' con tilde."
                    ),
                    WorkedStep(
                        prompt = "Analiza (2): lleva el artículo 'el' delante (sustantivo = motivo).",
                        resolution = "(2) porqué (junto y con tilde)",
                        reasoning = "Se puede sustituir por 'el motivo'."
                    ),
                    WorkedStep(
                        prompt = "Analiza (3) causa y (4) equivale a 'por la cual'.",
                        resolution = "(3) porque (junto, sin tilde)   |   (4) por que (separado, sin tilde)",
                        reasoning = "En (3) introduce causa (= ya que); en (4) equivale a 'por la que / por la cual'."
                    )
                ),
                finalAnswer = "1: por qué | 2: porqué | 3: porque | 4: por que"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Poner coma entre un sujeto largo y su verbo",
                    wrongThinking = "'Los alumnos que estudiaron toda la semana, aprobaron con honores.'",
                    whyItFails = "Aunque el sujeto sea largo y necesites respirar, la coma rompe la unidad sintáctica sujeto-verbo.",
                    correctApproach = "Elimina esa coma: 'Los alumnos que estudiaron toda la semana aprobaron con honores.'"
                ),
                CommonMistake(
                    trapTitle = "Tildar 'fue', 'dio', 'vio' o 'ti'",
                    wrongThinking = "Escribir 'fué' o 'tí' por énfasis.",
                    whyItFails = "Los monosílabos NO llevan tilde salvo los casos de tilde diacrítica; 'ti' no tiene par con el cual confundirse.",
                    correctApproach = "Escribe siempre sin tilde: fue, fui, dio, vio, ti, fe."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.LANGUAGE,
                    targetUnitId = "lang_1_sintaxis",
                    connectionTitle = "Puntuación basada en sintaxis",
                    explanation = "Saber dónde empieza y termina el sujeto o un inciso explica todas las reglas de la coma."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.LANGUAGE,
                    targetUnitId = "lang_4_literatura",
                    connectionTitle = "Hiatos, diptongos y métrica poética",
                    explanation = "Separar bien sílabas con hiatos y diptongos es indispensable para medir versos en poesía."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la regla de los cuatro 'porqués' con un ejemplo claro de cada uno y por qué no debemos poner coma entre sujeto y verbo.",
                expectedKeywords = listOf("pregunta", "causa", "motivo", "sustantivo", "sujeto", "verbo"),
                rubricChecks = listOf(
                    "Diferencié por qué (pregunta), porque (causa), porqué (sustantivo) y por que (por el cual)",
                    "Expliqué por qué la coma entre sujeto y verbo es un error sintáctico",
                    "Aclaré la excepción de los incisos explicativos entre DOS comas"
                ),
                modelSummary = "'Por qué' pregunta (directa o indirectamente), 'porque' explica una causa, 'el porqué' es un sustantivo sinónimo de motivo, y 'por que' equivale a 'por el cual'. Además, la coma organiza la sintaxis y no las pausas al respirar: por eso jamás debe separar directamente al sujeto de su verbo."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_lang3_1",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Por qué llevan tilde palabras como 'país', 'maíz' o 'búho' pese a terminar en s, z o vocal?",
                    back = "Por HIATO ACENTUAL: la vocal cerrada (i, u) es tónica junto a una vocal abierta (a, e, o) y se tilda siempre para romper el diptongo, por encima de las reglas generales.",
                    hint = "La 'h' intercalada no impide el hiato (bú-ho).",
                    tags = listOf("acentuación", "hiato")
                ),
                StudyFlashcard(
                    id = "fc_lang3_2",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Cuándo lleva tilde 'aún' y cuándo 'aun'?",
                    back = "'Aún' CON tilde = todavía ('Aún no llega').\n'Aun' SIN tilde = incluso / hasta ('Aun los expertos dudaron').",
                    hint = "Sustitúyelo mentalmente por 'todavía'.",
                    tags = listOf("tilde diacrítica")
                ),
                StudyFlashcard(
                    id = "fc_lang3_3",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Cuándo lleva tilde 'mas' vs 'más' y 'sino' vs 'si no'?",
                    back = "'Más' (cantidad) vs 'mas' (sinónimo de 'pero').\n'Sino' (conjunción adversativa: 'no es azul, sino verde') vs 'si no' (condición negativa: 'si no estudias...').",
                    hint = "En 'si no' puedes meter palabras en medio: 'si (tú) no estudias'.",
                    tags = listOf("diacrítica")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_lang3_1",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué oración está acentuada de forma COMPLETAMENTE correcta?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Aún no sé si él me dará más té",
                            "Aun no se si el me dará mas té",
                            "Aún no sé si él me dara más te",
                            "Aún no sé sí el me dará más té"
                        ),
                        correctIndex = 0,
                        distractorExplanations = listOf(
                            "Correcto: aún (todavía), sé (saber), si (condicional, sin tilde), él (pronombre), más (cantidad), té (infusión).",
                            "Faltan tildes en aún, sé, él y más.",
                            "Faltan tildes en dará y té.",
                            "'si' condicional no lleva tilde, y 'él' pronombre sí la lleva."
                        )
                    ),
                    hint1 = "Revisa cada monosílabo: sé (saber), si (condición), él (persona), más (cantidad), té (bebida).",
                    hint2 = "'Aún' aquí equivale a 'todavía'.",
                    solutionExplanation = "Cada palabra cumple su tilde diacrítica exacta: 'Aún no sé si él me dará más té'.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_lang3_2",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Cuál oración comete el error de 'coma criminal' (separar sujeto y verbo)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Sofía, cierra la ventana por favor.",
                            "El investigador, tras revisar las muestras, publicó el hallazgo.",
                            "Los estudiantes del último semestre de ciencias, presentaron su proyecto.",
                            "Estudié matemáticas, física, química y biología."
                        ),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Es un vocativo: la coma después de 'Sofía' es obligatoria.",
                            "Es un inciso encerrado correctamente entre dos comas.",
                            "Correcto: esa coma corta arbitrariamente el sujeto del verbo 'presentaron'.",
                            "Es una enumeración correcta."
                        )
                    ),
                    hint1 = "Busca una sola coma justo antes del verbo principal.",
                    hint2 = "Un sujeto largo NO autoriza poner una coma antes del verbo.",
                    solutionExplanation = "En la tercera oración hay una coma indebida entre el sujeto 'Los estudiantes...' y el verbo 'presentaron'.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang3_3",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Qué palabra lleva tilde por ser un HIATO ACENTUAL?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("canción", "árbol", "biología", "música"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Aguda terminada en n.",
                            "Grave terminada en l.",
                            "Correcto: bio-lo-gí-a separa la 'í' cerrada tónica de la 'a' abierta (si fuera regla general grave terminada en vocal no llevaría tilde).",
                            "Esdrújula."
                        )
                    ),
                    hint1 = "Busca una palabra terminada en vocal donde la 'í' o 'ú' suene fuerte junto a 'a, e, o'.",
                    hint2 = "Comprueba cómo se divide en sílabas 'biología'.",
                    solutionExplanation = "'Biología' (bio-lo-gí-a) lleva tilde por hiato acentual entre vocal cerrada tónica y abierta.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang3_4",
                    unitId = "lang_3_ortografia",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Elige la forma correcta: 'Nunca descubrieron el ______ de su repentina renuncia.'",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("por qué", "porque", "porqué", "por que"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "'Por qué' es interrogativo.",
                            "'Porque' es conjunción causal.",
                            "Correcto: precedido de 'el' funciona como sustantivo (= el motivo).",
                            "'Por que' equivale a 'por el cual'."
                        )
                    ),
                    hint1 = "Observa el artículo 'el' justo antes del hueco.",
                    hint2 = "¿Puedes sustituirlo por 'el motivo'?",
                    solutionExplanation = "'El porqué' (junto y con tilde) es el sustantivo que significa 'causa o motivo'.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "lang_4_literatura",
            subjectId = SubjectId.LANGUAGE,
            order = 4,
            title = "Retórica, Métrica y Movimientos Literarios",
            subtitle = "Figuras retóricas, cómputo silábico y evolución literaria hispánica",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 25,
            bigIdea = "La literatura condensa la historia emocional y filosófica de cada época mediante herramientas precisas: ritmo métrico, voz narrativa y figuras retóricas que dicen lo indecible en lenguaje literal.",
            sections = listOf(
                LessonSection(
                    title = "Figuras retóricas imprescindibles",
                    body = "Metáfora: identifica dos realidades sin nexo comparativo ('Tus ojos son dos luceros'). Símil: compara con nexo explícito ('como', 'cual'). Hipérbole: exageración deliberada. Metonimia: nombra algo por contigüidad ('leer a Cervantes', 'beber una copa'). Oxímoron: une dos opuestos en una sola expresión ('silencio atronador'). Anáfora: repite palabras al inicio de versos.",
                    formulaOrKey = "Símil (lleva 'como')  ≠  Metáfora (identidad directa)  |  Oxímoron (términos opuestos juntos)",
                    formulaExplanation = "En análisis literario no basta nombrar la figura: explica qué efecto expresivo produce en el lector."
                ),
                LessonSection(
                    title = "Métrica española: sinalefa y ley del acento final",
                    body = "Para medir un verso contamos sílabas poéticas, NO solo gramaticales. (1) SINALEFA: si una palabra termina en vocal y la siguiente empieza por vocal (o h muda), se unen en una sola sílaba ('la_al-ba'). (2) LEY DEL ACENTO FINAL: si el verso termina en palabra aguda se SUMA 1 sílaba; si es llana queda igual; si es esdrújula se RESTA 1.",
                    formulaOrKey = "Aguda (+1)  |  Llana (0)  |  Esdrújula (-1)   |   Arte menor (≤8) vs Arte mayor (≥9)",
                    formulaExplanation = "Usa el Medidor de Versos en el Laboratorio de Lengua para probar sinalefas y acentos en vivo."
                ),
                LessonSection(
                    title = "Panorama de movimientos literarios (del Siglo de Oro al Boom)",
                    body = "Renacimiento (siglo XVI): armonía, naturaleza idealizada, Garcilaso. Barroco (siglo XVII): contraste, pesimismo, artificio extremo (Góngora, Quevedo, Sor Juana Inés de la Cruz, Cervantes). Romanticismo (siglo XIX): emoción desbordada, libertad, yo rebelde (Bécquer). Realismo: retrato objetivo y crítica social. Modernismo (Rubén Darío): musicalidad y belleza sensorial. Boom Latinoamericano (siglo XX): realismo mágico, saltos temporales (García Márquez, Cortázar, Rulfo, Borges).",
                    formulaOrKey = "Renacimiento (equilibrio) → Barroco (contraste) → Romanticismo (pasión) → Realismo → Boom (realismo mágico)",
                    formulaExplanation = "Cada movimiento suele nacer como reacción estética y filosófica contra el anterior."
                )
            ),
            workedExample = WorkedExample(
                problem = "Mide las sílabas poéticas del verso de Sor Juana: 'Hombres necios que acusáis' e identifica su arte y la ley aplicada.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Divide en sílabas gramaticales e identifica posibles sinalefas.",
                        resolution = "Hom-bres ne-cios que_a-cu-sáis  (sinalefa en 'que_a')",
                        reasoning = "La 'e' final de 'que' se funde con la 'a' inicial de 'acusáis'."
                    ),
                    WorkedStep(
                        prompt = "Cuenta las sílabas tras la sinalefa.",
                        resolution = "Hom(1)-bres(2) ne(3)-cios(4) que_a(5)-cu(6)-sáis(7) → 7 sílabas.",
                        reasoning = "Observa que 'ne-cios' y 'sáis' contienen diptongos."
                    ),
                    WorkedStep(
                        prompt = "Aplica la ley del acento final sobre la última palabra ('acusáis').",
                        resolution = "'a-cu-SÁIS' es AGUDA → 7 + 1 = 8 sílabas (octosílabo, arte menor).",
                        reasoning = "El poema está escrito en redondillas octosílabas (8a 8b 8b 8a)."
                    )
                ),
                finalAnswer = "8 sílabas poéticas (octosílabo, arte menor)."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Confundir metáfora con símil",
                    wrongThinking = "Llamar metáfora a 'Su risa brillaba como el cristal'.",
                    whyItFails = "La presencia explícita de 'como' establece una comparación (símil), no una identificación directa.",
                    correctApproach = "Con nexo ('como', 'parece', 'cual') = Símil. Sin nexo ('cristal de su risa') = Metáfora."
                ),
                CommonMistake(
                    trapTitle = "Confundir narrador con autor real",
                    wrongThinking = "Decir 'En Pedro Páramo, Juan Rulfo va a Comala a buscar a su padre'.",
                    whyItFails = "El autor es la persona histórica de carne y hueso; el narrador es una voz ficticia creada dentro del texto.",
                    correctApproach = "Distingue siempre entre autor (Rulfo) y narrador/personaje (Juan Preciado)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_2_medieval_renacimiento",
                    connectionTitle = "Humanismo, Renacimiento y Barroco en su época",
                    explanation = "La crisis imperial y la Contrarreforma del siglo XVII explican el desengaño del Barroco."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.HISTORY,
                    targetUnitId = "hist_4_siglo_xx",
                    connectionTitle = "Boom Latinoamericano y contexto del siglo XX",
                    explanation = "Dictaduras, urbanización y modernidad conviviendo con tradiciones rurales nutrieron el realismo mágico."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica cómo funciona la medición de un verso en español (sinalefa y acento final) y distingue el Barroco del Renacimiento.",
                expectedKeywords = listOf("sinalefa", "aguda", "esdrujula", "renacimiento", "barroco", "contraste"),
                rubricChecks = listOf(
                    "Expliqué la unión de vocales entre palabras (sinalefa)",
                    "Expliqué la regla +1 (aguda), 0 (llana) y -1 (esdrújula)",
                    "Contrasté la armonía renacentista con la complejidad y desengaño barroco"
                ),
                modelSummary = "Medir un verso exige fusionar en una sola sílaba las vocales entre el final de una palabra y el inicio de la siguiente (sinalefa) y ajustar el final: +1 si termina en aguda, -1 si termina en esdrújula. Históricamente, mientras el Renacimiento buscaba equilibrio clásico y claridad, el Barroco apostó por el contraste dramático, la complejidad retórica y el desengaño."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_lang4_1",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Cuál es la diferencia entre un narrador omnisciente y un narrador testigo?",
                    back = "El omnisciente (3ª persona) lo sabe todo, incluidos pensamientos y futuro de los personajes; el testigo relata solo lo que observa desde fuera sin leer mentes.",
                    hint = "Omnisciente = 'que todo lo sabe'.",
                    tags = listOf("narratología")
                ),
                StudyFlashcard(
                    id = "fc_lang4_2",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué figura retórica hay en 'hielo abrasador' o 'luz oscura'?",
                    back = "Oxímoron: combinación de dos palabras de significado opuesto en una misma estructura sintáctica para crear un sentido nuevo.",
                    hint = "Dos contrarios pegados uno al lado del otro.",
                    tags = listOf("retórica")
                ),
                StudyFlashcard(
                    id = "fc_lang4_3",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    front = "¿Qué caracteriza al Realismo Mágico del Boom Latinoamericano?",
                    back = "Presentar sucesos extraordinarios o sobrenaturales como algo cotidiano y natural dentro de un entorno realista, sin asombro del narrador.",
                    hint = "Piensa en Cien años de soledad o Pedro Páramo.",
                    tags = listOf("movimientos")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_lang4_1",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si un verso tiene 10 sílabas tras aplicar sinalefas y termina en la palabra aguda 'amor', ¿cuántas sílabas poéticas mide?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 11.0,
                        tolerance = 0.01,
                        unit = "sílabas",
                        placeholder = "Número de sílabas"
                    ),
                    hint1 = "Recuerda la ley del acento final para palabras agudas.",
                    hint2 = "Aguda suma +1.",
                    solutionExplanation = "10 + 1 (por terminar en palabra aguda) = 11 sílabas (endecasílabo).",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_lang4_2",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué figura retórica predomina en: 'Me tomé dos tazas de café mientras leía a Borges'?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Hipérbole", "Metonimia", "Onomatopeya", "Aliteración"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "No hay una exageración desmedida.",
                            "Correcto: nombra el continente por el contenido ('dos tazas') y el autor por su obra ('leer a Borges').",
                            "No imita sonidos reales.",
                            "No repite deliberadamente un fonema por sonoridad."
                        )
                    ),
                    hint1 = "No te bebiste la cerámica ni leíste a la persona física, sino algo estrechamente relacionado.",
                    hint2 = "Relación de contigüidad: continente por contenido / autor por obra.",
                    solutionExplanation = "Tanto 'tomar tazas' (continente por contenido) como 'leer a Borges' (autor por obra) son metonimias.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang4_3",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "¿Qué autora del siglo XVII es una de las máximas figuras del Barroco hispanoamericano?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Gabriela Mistral", "Sor Juana Inés de la Cruz", "Rosario Castellanos", "Isabel Allende"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Siglo XX, Premio Nobel 1945.",
                            "Correcto: en la Nueva España del siglo XVII brilló en lírica, teatro y ensayo filosófico barroco.",
                            "Siglo XX, figura clave de la narrativa y ensayo mexicano moderno.",
                            "Siglo XX-XXI, narrativa contemporánea."
                        )
                    ),
                    hint1 = "Vivió en la Nueva España y escribió 'Primero sueño' y 'Respuesta a Sor Filotea'.",
                    hint2 = "Fue llamada la 'Décima Musa'.",
                    solutionExplanation = "Sor Juana Inés de la Cruz (1648-1695) representa la cumbre del Barroco en América.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_lang4_4",
                    unitId = "lang_4_literatura",
                    subjectId = SubjectId.LANGUAGE,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena cronológicamente estos movimientos literarios del más antiguo al más reciente.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Renacimiento (siglo XVI)",
                            "Barroco (siglo XVII)",
                            "Romanticismo (primera mitad del siglo XIX)",
                            "Boom Latinoamericano (décadas de 1960-1970)"
                        )
                    ),
                    hint1 = "El equilibrio renacentista precede al artificio barroco.",
                    hint2 = "El Boom corresponde a la segunda mitad del siglo XX.",
                    solutionExplanation = "Renacimiento → Barroco → Romanticismo → Boom Latinoamericano.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        )
    )
}
