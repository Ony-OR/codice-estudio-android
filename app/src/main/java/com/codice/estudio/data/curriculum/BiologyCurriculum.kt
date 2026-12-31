package com.codice.estudio.data.curriculum

import com.codice.estudio.domain.model.*

object BiologyCurriculum {
    val units: List<StudyUnit> = listOf(
        StudyUnit(
            id = "bio_1_celula",
            subjectId = SubjectId.BIOLOGY,
            order = 1,
            title = "La Célula y Biomoléculas",
            subtitle = "Procariotas vs eucariotas, organelos, membrana plasmática y transporte",
            level = DifficultyLevel.FUNDAMENTOS,
            estimatedMinutes = 25,
            bigIdea = "La célula es una ciudad microscópica amurallada por una membrana selectiva: importa energía y materia prima, fabrica proteínas siguiendo planos de ADN y mantiene su equilibrio interno (homeostasis).",
            sections = listOf(
                LessonSection(
                    title = "Teoría celular: procariotas vs eucariotas",
                    body = "Todo ser vivo está formado por células, y toda célula proviene de otra preexistente. Las PROCARIOTAS (bacterias y arqueas) carecen de núcleo rodeado por membrana y de organelos membranosos, con ADN circular libre. Las EUCARIOTAS (animales, plantas, hongos, protistas) tienen núcleo verdadero y compartimentos especializados.",
                    formulaOrKey = "Vegetal única: Pared de celulosa + Cloroplastos + Gran vacuola central",
                    formulaExplanation = "Todas las células —incluidas bacterias— poseen membrana plasmática, citoplasma, ribosomas y material genético."
                ),
                LessonSection(
                    title = "Fábrica celular: organelos clave",
                    body = "Núcleo: guarda el ADN. Ribosomas: sintetizan proteínas. Retículo Endoplasmático Rugoso (RER): procesa proteínas; Liso (REL): fabrica lípidos. Aparato de Golgi: empaqueta y distribuye. Mitocondria: produce ATP por respiración aeróbica. Lisosomas: reciclan desechos.",
                    formulaOrKey = "Ruta de secreción: Núcleo (ARNm) → Ribosoma/RER → Golgi → Vesícula → Membrana",
                    formulaExplanation = "Explora cada organelo interactivamente en el Laboratorio de Biología."
                ),
                LessonSection(
                    title = "Membrana plasmática y transporte",
                    body = "La bicapa de fosfolípidos es semipermeable. El transporte PASIVO (difusión simple, facilitada y ósmosis) va a favor del gradiente sin gastar ATP. El transporte ACTIVO (como la bomba Na⁺/K⁺) mueve sustancias en contra del gradiente gastando ATP.",
                    formulaOrKey = "Ósmosis: el agua se mueve hacia donde hay MAYOR concentración de solutos",
                    formulaExplanation = "En un medio hipertónico (muy salado) una célula animal pierde agua y se encoge; en uno hipotónico se hincha y puede estallar."
                )
            ),
            workedExample = WorkedExample(
                problem = "Un glóbulo rojo (0.9% sal interna) se sumerge accidentalmente en agua destilada pura (0% sal). Predice qué ocurrirá paso a paso.",
                steps = listOf(
                    WorkedStep(
                        prompt = "Clasifica el medio exterior respecto al interior celular.",
                        resolution = "El agua destilada tiene menos soluto (0% < 0.9%): es un medio HIPOTÓNICO.",
                        reasoning = "Hipo = menor concentración de soluto afuera."
                    ),
                    WorkedStep(
                        prompt = "Determina la dirección neta del flujo de agua por ósmosis.",
                        resolution = "El agua entra masivamente hacia el interior del glóbulo rojo.",
                        reasoning = "El agua cruza la membrana buscando diluir el lado con más soluto."
                    ),
                    WorkedStep(
                        prompt = "Concluye el efecto físico en la célula animal.",
                        resolution = "La célula se hincha y sufre lisis (estalla) porque carece de pared celular rígida.",
                        reasoning = "Una célula vegetal en cambio se volvería turgente gracias a su pared de celulosa."
                    )
                ),
                finalAnswer = "Entrada de agua por ósmosis y estallido celular (hemólisis)."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que las células vegetales no tienen mitocondrias",
                    wrongThinking = "Como las plantas tienen cloroplastos, no necesitan mitocondrias.",
                    whyItFails = "Los cloroplastos fabrican glucosa con luz solar, pero las mitocondrias la degradan en ATP día y noche.",
                    correctApproach = "Las células vegetales poseen AMBOS: cloroplastos y mitocondrias."
                ),
                CommonMistake(
                    trapTitle = "Pensar que en la ósmosis se mueve la sal en vez del agua",
                    wrongThinking = "La sal sale de la célula en la ósmosis.",
                    whyItFails = "Ósmosis es específicamente la difusión de AGUA a través de una membrana semipermeable.",
                    correctApproach = "Recuerda: 'el agua sigue a la sal' (va hacia el lado más concentrado en soluto)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_2_enlaces",
                    connectionTitle = "Polaridad en la bicapa fosfolipídica",
                    explanation = "Los fosfolípidos se autoensamblan en bicapa por tener cabeza polar hidrofílica y colas apolares hidrofóbicas."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_4_acidos_organica",
                    connectionTitle = "Grupos funcionales de biomoléculas",
                    explanation = "Proteínas, carbohidratos, lípidos y ácidos nucleicos son polímeros orgánicos basados en carbono."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre transporte pasivo y activo y por qué no debemos inyectar agua destilada pura en las venas.",
                expectedKeywords = listOf("atp", "gradiente", "osmosis", "hipotonico", "membrana", "agua"),
                rubricChecks = listOf(
                    "Distinguí pasivo (a favor del gradiente, sin ATP) de activo (en contra, con ATP)",
                    "Expliqué que el agua pura es hipotónica frente a la sangre",
                    "Describí que el agua entraría a los glóbulos rojos haciéndolos estallar"
                ),
                modelSummary = "El transporte pasivo deja fluir moléculas desde donde hay más hacia donde hay menos sin gastar energía; el activo las bombea cuesta arriba gastando ATP. El agua destilada no tiene sales (hipotónica), así que por ósmosis entraría de golpe a los glóbulos rojos y los haría reventar."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_bio1_1",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Qué estructura comparten tanto células procariotas como eucariotas para fabricar proteínas?",
                    back = "Los ribosomas (no tienen membrana propia y están presentes en todo tipo de célula).",
                    hint = "Fábrica universal de proteínas.",
                    tags = listOf("célula")
                ),
                StudyFlashcard(
                    id = "fc_bio1_2",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Qué función cumple el Aparato de Golgi?",
                    back = "Modificar, clasificar, empaquetar en vesículas y despachar proteínas y lípidos hacia su destino final.",
                    hint = "Es la oficina postal de la célula.",
                    tags = listOf("organelos")
                ),
                StudyFlashcard(
                    id = "fc_bio1_3",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Por qué la bomba sodio-potasio es transporte activo?",
                    back = "Porque expulsa 3 Na⁺ e introduce 2 K⁺ en contra de sus gradientes de concentración, consumiendo energía de ATP.",
                    hint = "Ir 'cuesta arriba' requiere combustible celular.",
                    tags = listOf("transporte")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_bio1_1",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Qué organelo se encarga principalmente de sintetizar ATP mediante respiración celular aeróbica?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Ribosoma", "Mitocondria", "Lisosoma", "Vacuola"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "El ribosoma sintetiza proteínas a partir de ARNm.",
                            "Correcto: la mitocondria ejecuta el ciclo de Krebs y la fosforilación oxidativa produciendo ATP.",
                            "El lisosoma contiene enzimas digestivas para reciclar desechos.",
                            "La vacuola almacena agua y solutos."
                        )
                    ),
                    hint1 = "Posee doble membrana y su propio ADN circular.",
                    hint2 = "Central energética de la célula eucariota.",
                    solutionExplanation = "La mitocondria convierte energía química de nutrientes en ATP aprovechando oxígeno.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio1_2",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué le sucede a una célula vegetal colocada en una solución muy salada (hipertónica)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Estalla por entrada excesiva de agua",
                            "Pierde agua y su membrana se despega de la pared celular (plasmólisis)",
                            "No cambia porque la pared bloquea el paso del agua",
                            "Aumenta su volumen hasta duplicarse"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "La entrada de agua ocurre en medios hipotónicos.",
                            "Correcto: al salir agua por ósmosis, la vacuola se encoge y la membrana se separa de la pared rígida.",
                            "La pared celular es permeable al agua; no frena la ósmosis.",
                            "En medio hipertónico pierde volumen, no lo gana."
                        )
                    ),
                    hint1 = "El agua siempre sale hacia el medio más salado.",
                    hint2 = "Al perder agua la célula se marchita internamente.",
                    solutionExplanation = "En medio hipertónico, el agua sale por ósmosis provocando plasmólisis.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio1_3",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál de estas estructuras está presente en bacterias (procariotas)?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Núcleo con envoltura nuclear", "Mitocondrias", "Ribosomas", "Aparato de Golgi"),
                        correctIndex = 2,
                        distractorExplanations = listOf(
                            "Procariota significa literalmente 'antes del núcleo'.",
                            "Las bacterias no tienen organelos membranosos como mitocondrias.",
                            "Correcto: toda célula necesita ribosomas para traducir proteínas.",
                            "El Golgi es exclusivo de células eucariotas."
                        )
                    ),
                    hint1 = "Busca el organelo que NO tiene membrana.",
                    hint2 = "Sin él ninguna bacteria podría fabricar sus enzimas.",
                    solutionExplanation = "Los ribosomas son universales en procariotas y eucariotas.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio1_4",
                    unitId = "bio_1_celula",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena el recorrido de una proteína de exportación (como la insulina) desde su instrucción hasta salir de la célula.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Transcripción del gen a ARNm en el Núcleo",
                            "Síntesis de la proteína en Ribosomas del Retículo Endoplasmático Rugoso",
                            "Empaquetado y etiquetado en el Aparato de Golgi",
                            "Fusión de la vesícula con la membrana plasmática (exocitosis)"
                        )
                    ),
                    hint1 = "Todo empieza en los planos (ADN del núcleo).",
                    hint2 = "El Golgi siempre actúa justo antes de la exportación final.",
                    solutionExplanation = "Núcleo → RER → Aparato de Golgi → Vesícula/Exocitosis.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "bio_2_metabolismo_mitosis",
            subjectId = SubjectId.BIOLOGY,
            order = 2,
            title = "Metabolismo y División Celular",
            subtitle = "Fotosíntesis, respiración celular, ciclo celular, mitosis y meiosis",
            level = DifficultyLevel.INTERMEDIO,
            estimatedMinutes = 25,
            bigIdea = "La vida fluye en dos ciclos maestros: el flujo de energía (fotosíntesis captura luz en glucosa; respiración libera ATP) y la continuidad celular (mitosis clona para crecer; meiosis reduce y baraja genes para reproducirse).",
            sections = listOf(
                LessonSection(
                    title = "Fotosíntesis y respiración celular: reacciones complementarias",
                    body = "En los cloroplastos, la fotosíntesis usa luz, CO₂ y agua para construir glucosa y liberar O₂ (anabolismo). En las mitocondrias, la respiración aeróbica oxida glucosa con O₂ produciendo CO₂, agua y ~30-32 ATP (catabolismo). Sin oxígeno ocurre fermentación (solo 2 ATP).",
                    formulaOrKey = "Fotosíntesis: 6CO₂ + 6H₂O + Luz → C₆H₁₂O₆ + 6O₂  (Respiración es la inversa)",
                    formulaExplanation = "El oxígeno que respiras proviene de romper moléculas de agua en la fase luminosa de la fotosíntesis."
                ),
                LessonSection(
                    title = "Mitosis: crecimiento y reparación exacta",
                    body = "Tras duplicar el ADN en la fase S de la interfase, una célula diploide (2n) realiza una división en 4 fases (Profase, Metafase, Anafase, Telofase — mnemotecnia PMAT) generando 2 células hijas genéticamente IDÉNTICAS (2n).",
                    formulaOrKey = "Mitosis: 1 célula (2n) → 2 células idénticas (2n)",
                    formulaExplanation = "En Metafase los cromosomas se alinean en el ecuador; en Anafase las cromátidas hermanas se separan hacia polos opuestos."
                ),
                LessonSection(
                    title = "Meiosis: variabilidad genética y gametos",
                    body = "Produce gametos haploides (n: óvulos y espermatozoides) mediante 2 divisiones sucesivas. En Profase I ocurre el entrecruzamiento (crossing-over) entre cromosomas homólogos, creando combinaciones únicas de genes.",
                    formulaOrKey = "Meiosis: 1 célula (2n) → 4 células distintas haploides (n)",
                    formulaExplanation = "Si no hubiera meiosis, el número de cromosomas se duplicaría en cada generación al fecundarse."
                )
            ),
            workedExample = WorkedExample(
                problem = "Una célula somática humana tiene 2n = 46 cromosomas. ¿Cuántas células hijas y cuántos cromosomas por célula resultan tras: (a) mitosis y (b) meiosis?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Analiza la mitosis (división ecuacional).",
                        resolution = "Resultan 2 células hijas idénticas con 46 cromosomas cada una (2n).",
                        reasoning = "El ADN se duplicó en fase S y se repartió equitativamente una sola vez."
                    ),
                    WorkedStep(
                        prompt = "Analiza la meiosis (división reduccional + ecuacional).",
                        resolution = "Resultan 4 gametos genéticamente distintos con 23 cromosomas cada uno (n).",
                        reasoning = "Hubo una sola replicación de ADN seguida de dos divisiones consecutivas."
                    ),
                    WorkedStep(
                        prompt = "Comprueba qué ocurre al fecundarse dos gametos.",
                        resolution = "23 (óvulo) + 23 (espermatozoide) = 46 cromosomas (cigoto diploide 2n).",
                        reasoning = "Así se mantiene constante el número cromosómico de la especie."
                    )
                ),
                finalAnswer = "Mitosis: 2 células de 46  |  Meiosis: 4 células de 23"
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Creer que las plantas solo hacen fotosíntesis y no respiración celular",
                    wrongThinking = "Las plantas producen O₂ y nunca lo consumen.",
                    whyItFails = "Las células vegetales necesitan ATP para vivir todo el tiempo, especialmente de noche cuando no hay luz.",
                    correctApproach = "Las plantas respiran 24 horas al día, pero en balance neto liberan más O₂ del que consumen."
                ),
                CommonMistake(
                    trapTitle = "Confundir metafase con anafase",
                    wrongThinking = "Decir que los cromosomas se separan en metafase.",
                    whyItFails = "Meta = medio (alineación en la placa ecuatorial); Ana = arriba/aparte (separación hacia los polos).",
                    correctApproach = "Usa PMAT: Prepara (Profase), Medio (Metafase), Aparta (Anafase), Termina (Telofase)."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_3_estequiometria",
                    connectionTitle = "Conservación de átomos en fotosíntesis",
                    explanation = "Los 6 carbonos de 6 CO₂ son exactamente los 6 carbonos que forman la molécula de glucosa C₆H₁₂O₆."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_3_energia",
                    connectionTitle = "Transformación de energía solar a química",
                    explanation = "La fotosíntesis convierte energía electromagnética (fotones) en energía potencial química almacenada en enlaces."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué los organismos con reproducción sexual necesitan la meiosis en lugar de usar solo mitosis.",
                expectedKeywords = listOf("cromosomas", "mitad", "gametos", "variabilidad", "duplicaria", "fecundacion"),
                rubricChecks = listOf(
                    "Expliqué que reduce los cromosomas a la mitad (haploide) para evitar que se dupliquen al fecundar",
                    "Mencioné la variabilidad genética (entrecruzamiento y reparto al azar)",
                    "Contrasté con la mitosis que produce copias idénticas"
                ),
                modelSummary = "Si los gametos se hicieran por mitosis (46 cromosomas), al unirse producirían hijos con 92, luego 184 cromosomas, haciendo inviable la especie. La meiosis reduce a la mitad el número cromosómico (23) y además mezcla segmentos de ADN, generando diversidad genética clave para evolucionar."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_bio2_1",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿En qué etapa del ciclo celular se duplica el ADN antes de entrar a mitosis?",
                    back = "En la fase S (Síntesis) de la Interfase.",
                    hint = "Ocurre antes de la Profase.",
                    tags = listOf("ciclo celular")
                ),
                StudyFlashcard(
                    id = "fc_bio2_2",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿En qué fase de la meiosis ocurre el entrecruzamiento (crossing-over) que crea variabilidad genética?",
                    back = "En la Profase I (entre cromosomas homólogos).",
                    hint = "Justo al comenzar la primera división meiótica.",
                    tags = listOf("meiosis")
                ),
                StudyFlashcard(
                    id = "fc_bio2_3",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Cuántos ATP netos produce aproximadamente la glucólisis/fermentación anaeróbica frente a la respiración aeróbica?",
                    back = "Anaeróbica (fermentación): solo 2 ATP.\nAeróbica (con mitocondria y O₂): ~30 a 32 ATP por molécula de glucosa.",
                    hint = "El oxígeno multiplica unas 15 veces el rendimiento energético.",
                    tags = listOf("metabolismo")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_bio2_1",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Una especie de planta tiene 2n = 16 cromosomas en sus hojas. ¿Cuántos cromosomas tendrá un grano de polen (gameto haploide)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 8.0,
                        tolerance = 0.01,
                        unit = "cromosomas",
                        placeholder = "Número n"
                    ),
                    hint1 = "Los gametos se forman por meiosis y tienen la mitad (n).",
                    hint2 = "16 / 2 = 8.",
                    solutionExplanation = "Si 2n = 16, entonces n = 8 cromosomas en los gametos.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_bio2_2",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿De qué reactivo proviene el oxígeno gaseoso (O₂) liberado durante la fotosíntesis?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Del dióxido de carbono (CO₂)", "De la fotólisis del agua (H₂O)", "De la glucosa", "De la clorofila"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "El oxígeno del CO₂ termina incorporado en la glucosa y agua; fue probado con isótopos marcados ¹⁸O.",
                            "Correcto: la energía luminosa rompe moléculas de H₂O liberando electrones, protones y O₂.",
                            "La glucosa es un producto, no el reactivo inicial.",
                            "La clorofila absorbe luz pero no se descompone en O₂."
                        )
                    ),
                    hint1 = "Ocurre en la fase luminosa al romperse una molécula por la luz.",
                    hint2 = "Fotólisis significa 'ruptura por luz' del agua.",
                    solutionExplanation = "La fotólisis del agua en el fotosistema II libera el O₂ atmosférico.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio2_3",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "¿Cuál es el objetivo principal de la mitosis en un organismo pluricelular?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Producir gametos con la mitad de cromosomas",
                            "Crecimiento, desarrollo y reparación de tejidos manteniendo idéntico el ADN",
                            "Aumentar las mutaciones aleatorias",
                            "Convertir glucosa en ATP"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Eso corresponde a la meiosis.",
                            "Correcto: al cicatrizar una herida o crecer necesitas copias fieles de tus células somáticas.",
                            "La mitosis busca fidelidad genética, no mutación.",
                            "Eso es respiración celular."
                        )
                    ),
                    hint1 = "Piensa en cómo cicatriza tu piel tras un corte.",
                    hint2 = "Necesita copias exactas (2n → 2n).",
                    solutionExplanation = "La mitosis genera células somáticas genéticamente idénticas para crecer y regenerar tejidos.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio2_4",
                    unitId = "bio_2_metabolismo_mitosis",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Ordena cronológicamente las cuatro fases de la mitosis.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Profase (condensación de cromosomas y desaparición de envoltura nuclear)",
                            "Metafase (alineación de cromosomas en el ecuador celular)",
                            "Anafase (separación de cromátidas hermanas hacia los polos)",
                            "Telofase (formación de dos núcleos nuevos)"
                        )
                    ),
                    hint1 = "Recuerda la sigla PMAT.",
                    hint2 = "Primero se alinean en el medio y luego se separan.",
                    solutionExplanation = "El orden exacto es Profase → Metafase → Anafase → Telofase (PMAT).",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                )
            )
        ),
        StudyUnit(
            id = "bio_3_genetica",
            subjectId = SubjectId.BIOLOGY,
            order = 3,
            title = "Genética Mendeliana y Biología Molecular",
            subtitle = "ADN, transcripción, traducción, leyes de Mendel y cuadros de Punnett",
            level = DifficultyLevel.AVANZADO,
            estimatedMinutes = 30,
            bigIdea = "Tu ADN es un manual escrito con 4 letras (A, T, C, G) que la célula copia a ARNm y traduce en proteínas. Y las leyes de Mendel revelan las probabilidades exactas con las que se heredan rasgos entre generaciones.",
            sections = listOf(
                LessonSection(
                    title = "El Dogma Central: ADN → ARN → Proteína",
                    body = "En el ADN, Adenina empareja con Timina (A-T) y Citosina con Guanina (C-G). En el ARN la Timina se reemplaza por Uracilo (A-U). La TRANSCRIPCIÓN copia un gen de ADN a ARNm en el núcleo; la TRADUCCIÓN lee el ARNm de tres en tres bases (codones) en el ribosoma para ensamblar aminoácidos.",
                    formulaOrKey = "ADN: 3'-TAC GGA-5'  →  ARNm: 5'-AUG CCU-3'  →  Metionina - Prolina",
                    formulaExplanation = "AUG es el codón universal de inicio (Metionina). Existen 64 codones para 20 aminoácidos (código degenerado pero no ambiguo)."
                ),
                LessonSection(
                    title = "Genotipo, fenotipo y leyes de Mendel",
                    body = "El GENOTIPO es la pareja de alelos que portas (AA homocigoto dominante, Aa heterocigoto, aa homocigoto recesivo). El FENOTIPO es el rasgo observable (ej. flores moradas). Un alelo recesivo solo se expresa en el fenotipo cuando aparece en doble copia (aa).",
                    formulaOrKey = "Cruce Aa × Aa  →  Genotipos 1 AA : 2 Aa : 1 aa  |  Fenotipos 3 Dominante : 1 Recesivo",
                    formulaExplanation = "Prueba combinaciones en el simulador de Cuadro de Punnett del Laboratorio de Biología."
                ),
                LessonSection(
                    title = "Mutaciones y herencia más allá de Mendel",
                    body = "Las mutaciones son cambios en la secuencia del ADN (sustituciones, inserciones o deleciones). Además de dominancia completa existen dominancia incompleta (rojo × blanco → rosa) y codominancia (grupos sanguíneos AB, donde ambos alelos se expresan a la vez).",
                    formulaOrKey = "Grupo AB = codominancia (IᴬIᴮ)  |  Grupo O = recesivo (ii)",
                    formulaExplanation = "Las mutaciones en células germinales se heredan; las somáticas no pasan a la descendencia."
                )
            ),
            workedExample = WorkedExample(
                problem = "En guisantes, el color amarillo (A) domina sobre el verde (a). Si cruzas dos plantas heterocigotas (Aa × Aa), ¿qué probabilidad hay de obtener semillas verdes?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Identifica los gametos que produce cada progenitor Aa.",
                        resolution = "Cada progenitor produce 50% gametos A y 50% gametos a.",
                        reasoning = "Por la 1ª Ley de Mendel (segregación), los dos alelos se separan al formarse los gametos."
                    ),
                    WorkedStep(
                        prompt = "Construye las 4 casillas del Cuadro de Punnett.",
                        resolution = "AA, Aa, Aa, aa",
                        reasoning = "Las 4 combinaciones son igualmente probables (25% cada una)."
                    ),
                    WorkedStep(
                        prompt = "Cuenta cuántas casillas producen fenotipo verde (recesivo aa).",
                        resolution = "1 de 4 = 25% verdes (y 75% amarillas: AA + 2 Aa).",
                        reasoning = "Solo aa muestra el rasgo recesivo."
                    )
                ),
                finalAnswer = "25% (1/4) de probabilidad de semillas verdes."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Poner Timina (T) en una cadena de ARN",
                    wrongThinking = "Transcribir ADN 'ATG' como ARN 'TAC'.",
                    whyItFails = "El ARN no contiene Timina; en su lugar usa Uracilo (U).",
                    correctApproach = "ADN 'ATG' se transcribe a ARN complementario 'UAC'."
                ),
                CommonMistake(
                    trapTitle = "Creer que un rasgo dominante siempre es el más común en la población",
                    wrongThinking = "Dominante significa 'mayoritario' o 'mejor'.",
                    whyItFails = "Por ejemplo, tener 6 dedos (polidactilia) es un alelo dominante, pero muy raro en la población.",
                    correctApproach = "Dominante solo significa que basta una copia del alelo para expresarse en un heterocigoto."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.MATH,
                    targetUnitId = "math_4_precalculo",
                    connectionTitle = "Probabilidad en cuadros de Punnett",
                    explanation = "La segregación independiente aplica la regla del producto de eventos independientes: P(aa) = ½ × ½ = ¼."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.CHEMISTRY,
                    targetUnitId = "chem_2_enlaces",
                    connectionTitle = "Emparejamiento específico A-T y C-G",
                    explanation = "A y T forman 2 puentes de hidrógeno; C y G forman 3, garantizando alta fidelidad al copiar el ADN."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica la diferencia entre genotipo y fenotipo, y por qué dos padres con ojos oscuros pueden tener un hijo con ojos claros.",
                expectedKeywords = listOf("genotipo", "fenotipo", "heterocigoto", "recesivo", "alelo", "padres"),
                rubricChecks = listOf(
                    "Definí genotipo (información genética/alelos) vs fenotipo (rasgo visible)",
                    "Expliqué que ambos padres pueden ser portadores heterocigotos (Aa)",
                    "Mostré que el hijo puede heredar los dos alelos recesivos (aa, 25%)"
                ),
                modelSummary = "El genotipo son las instrucciones ocultas en tus alelos y el fenotipo es el rasgo que se ve. Dos padres de ojos oscuros pueden ser heterocigotos (Aa): portan el alelo recesivo oculto 'a' y tienen un 25% de probabilidad de que ambos transmitan 'a', formando un hijo 'aa' de ojos claros."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_bio3_1",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Cuál es la cadena de ARNm complementaria al molde de ADN 3'-TAC CCG-5'?",
                    back = "5'-AUG GGC-3' (A→U, T→A, C→G, G→C).",
                    hint = "Recuerda sustituir T por U en el ARN.",
                    tags = listOf("transcripción")
                ),
                StudyFlashcard(
                    id = "fc_bio3_2",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Cuántas bases nitrogenadas forman un codón y qué codifica?",
                    back = "3 bases consecutivas de ARNm; cada codón especifica un aminoácido (o una señal de paro).",
                    hint = "Triplete de bases.",
                    tags = listOf("código genético")
                ),
                StudyFlashcard(
                    id = "fc_bio3_3",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    front = "En el cruce Aa × aa (cruce de prueba), ¿qué porcentaje de la descendencia será recesiva (aa)?",
                    back = "50% (proporción 1 Aa : 1 aa).",
                    hint = "Un padre solo aporta 'a' y el otro aporta 'A' o 'a' a partes iguales.",
                    tags = listOf("Mendel")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_bio3_1",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "En un cruce entre dos heterocigotos Aa × Aa (dominancia completa), ¿qué porcentaje de los hijos manifestará el fenotipo DOMINANTE?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 75.0,
                        tolerance = 0.5,
                        unit = "%",
                        placeholder = "Porcentaje"
                    ),
                    hint1 = "Las 4 casillas son AA, Aa, Aa, aa.",
                    hint2 = "Tanto AA como Aa muestran fenotipo dominante (3 de 4).",
                    solutionExplanation = "3 de 4 combinaciones (AA, Aa, Aa) expresan el alelo dominante A → 75%.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_bio3_2",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si una cadena molde de ADN tiene la secuencia 3'-ATT CGC-5', ¿cuál será el ARNm transcrito?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("5'-TAA GCG-3'", "5'-UAA GCG-3'", "5'-AUU CGC-3'", "5'-UAA CGC-3'"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "El ARN nunca lleva Timina (T); debe llevar Uracilo (U).",
                            "Correcto: A→U, T→A, C→G, G→C produce UAA GCG.",
                            "Esa es una copia igual y no la cadena complementaria.",
                            "Faltó complementar la segunda tripleta CGC → GCG."
                        )
                    ),
                    hint1 = "Empareja A con U, T con A, C con G y G con C.",
                    hint2 = "Descarta cualquier opción que contenga la letra T.",
                    solutionExplanation = "Complementando base por base con Uracilo en lugar de Timina se obtiene 5'-UAA GCG-3'.",
                    errorCategory = ErrorCategory.PROCEDIMIENTO
                ),
                PracticeQuestion(
                    id = "q_bio3_3",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.AVANZADO,
                    prompt = "Si un gen de ARNm codificante tiene 300 nucleótidos (sin contar el codón de paro), ¿cuántos aminoácidos tendrá la proteína?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 100.0,
                        tolerance = 0.1,
                        unit = "aminoácidos",
                        placeholder = "Número de aminoácidos"
                    ),
                    hint1 = "Cada aminoácido requiere 1 codón = 3 nucleótidos.",
                    hint2 = "Divide 300 / 3.",
                    solutionExplanation = "300 nucleótidos ÷ 3 nucleótidos/codón = 100 aminoácidos.",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_bio3_4",
                    unitId = "bio_3_genetica",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.FUNDAMENTOS,
                    prompt = "Ordena el flujo de información del Dogma Central de la biología molecular.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "ADN en el núcleo almacena el gen",
                            "Transcripción sintetiza ARN mensajero (ARNm)",
                            "El ARNm viaja al ribosoma en el citoplasma",
                            "Traducción ensambla aminoácidos en una proteína funcional"
                        )
                    ),
                    hint1 = "Primero se lee el ADN, luego el ARN y al final se forma la proteína.",
                    hint2 = "Transcripción precede siempre a traducción.",
                    solutionExplanation = "ADN → Transcripción (ARNm) → Ribosoma → Traducción (Proteína).",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        ),
        StudyUnit(
            id = "bio_4_evolucion_sistemas",
            subjectId = SubjectId.BIOLOGY,
            order = 4,
            title = "Evolución, Ecología y Sistemas del Cuerpo",
            subtitle = "Selección natural, pirámides tróficas, sistema nervioso e inmunidad",
            level = DifficultyLevel.PREUNIVERSITARIO,
            estimatedMinutes = 25,
            bigIdea = "Nada en biología tiene sentido si no es a la luz de la evolución. Las variaciones aleatorias son filtradas por el ambiente; en los ecosistemas fluye energía y se recicla materia; y tu cuerpo coordina todo mediante homeostasis.",
            sections = listOf(
                LessonSection(
                    title = "Selección natural (Darwin-Wallace) y síntesis moderna",
                    body = "La evolución NO ocurre porque un individuo 'quiera adaptarse' durante su vida (error de Lamarck). Ocurre en POBLACIONES cuando: (1) existe variación heredable (mutaciones), (2) nacen más individuos de los que sobreviven y (3) quienes portan rasgos ventajosos en ese ambiente dejan más descendencia.",
                    formulaOrKey = "Variación aleatoria (mutación) + Selección NO aleatoria (ambiente) = Evolución",
                    formulaExplanation = "Ejemplo real: la resistencia de bacterias a antibióticos ocurre porque algunas ya tenían mutaciones resistentes y sobreviven al fármaco."
                ),
                LessonSection(
                    title = "Ecología: flujo de energía vs ciclos de la materia",
                    body = "La energía entra por el Sol a los productores (plantas), pasa a consumidores y se disipa en calor: en cada nivel trófico solo se transfiere alrededor del 10% (regla del diezmo ecológico). En cambio, la materia (carbono, nitrógeno, agua) se recicla gracias a los descomponedores.",
                    formulaOrKey = "Regla del 10%: Productores (1000 kcal) → Herbívoros (100) → Carnívoros (10)",
                    formulaExplanation = "Por eso las cadenas alimenticias rara vez tienen más de 4 o 5 niveles y hay muchos menos depredadores tope que plantas."
                ),
                LessonSection(
                    title = "Homeostasis: sistema nervioso, endocrino e inmune",
                    body = "La homeostasis mantiene estables temperatura, glucosa y pH mediante retroalimentación negativa (ej. insulina baja la glucosa; glucagón la sube). El sistema nervioso actúa rápido por impulsos eléctricos; el endocrino más lento y duradero por hormonas; y el inmune distingue lo propio de lo extraño generando memoria con linfocitos y vacunas.",
                    formulaOrKey = "Retroalimentación negativa: corrige desviaciones devolviendo el sistema al equilibrio",
                    formulaExplanation = "Las vacunas entrenan la inmunidad adaptativa (células de memoria) sin causar la enfermedad grave."
                )
            ),
            workedExample = WorkedExample(
                problem = "En una pradera, los productores fijan 50,000 kcal de energía. Siguiendo la regla del 10%, ¿cuánta energía llega a los consumidores secundarios (carnívoros que comen herbívoros)?",
                steps = listOf(
                    WorkedStep(
                        prompt = "Calcula la energía disponible para consumidores primarios (herbívoros).",
                        resolution = "50,000 kcal × 10% = 5,000 kcal",
                        reasoning = "El 90% restante se gasta en metabolismo celular y se pierde como calor."
                    ),
                    WorkedStep(
                        prompt = "Aplica nuevamente la regla del 10% hacia consumidores secundarios.",
                        resolution = "5,000 kcal × 10% = 500 kcal",
                        reasoning = "Cada salto de nivel trófico divide la energía disponible entre 10."
                    ),
                    WorkedStep(
                        prompt = "Interpreta la consecuencia ecológica.",
                        resolution = "Una población de depredadores requiere una base enorme de plantas y herbívoros.",
                        reasoning = "Explica la forma piramidal de biomasa y energía en casi todos los ecosistemas."
                    )
                ),
                finalAnswer = "500 kcal llegan a consumidores secundarios."
            ),
            commonMistakes = listOf(
                CommonMistake(
                    trapTitle = "Explicar la evolución de manera lamarckista ('necesidad')",
                    wrongThinking = "Las jirafas estiraron su cuello para alcanzar hojas altas y heredaron ese cuello estirado.",
                    whyItFails = "Los rasgos adquiridos por ejercicio no alteran el ADN de tus gametos.",
                    correctApproach = "Existía variación natural en el largo del cuello; las de cuello más largo sobrevivieron y dejaron más crías."
                ),
                CommonMistake(
                    trapTitle = "Confundir antibióticos con antivirales o vacunas",
                    wrongThinking = "Tomar antibióticos para curar la gripe común (un virus).",
                    whyItFails = "Los antibióticos atacan estructuras bacterianas; no afectan virus y su mal uso selecciona bacterias resistentes.",
                    correctApproach = "Antibióticos = solo bacterias; vacunas = prevención por memoria inmunológica."
                )
            ),
            connections = listOf(
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.PHYSICS,
                    targetUnitId = "phys_3_energia",
                    connectionTitle = "2ª Ley de la Termodinámica en pirámides tróficas",
                    explanation = "La regla del 10% existe porque ninguna transferencia energética es 100% eficiente: el 90% se disipa como calor."
                ),
                InterdisciplinaryLink(
                    targetSubjectId = SubjectId.GEOGRAPHY,
                    targetUnitId = "geo_2_climas_biomas",
                    connectionTitle = "Adaptación y distribución de biomas",
                    explanation = "El clima y el relieve actúan como presiones selectivas que moldean los biomas del planeta."
                )
            ),
            feynman = FeynmanPrompt(
                promptQuestion = "Explica por qué las bacterias se vuelven resistentes a los antibióticos si abandonas un tratamiento a la mitad, evitando explicaciones de 'costumbre' o 'necesidad'.",
                expectedKeywords = listOf("mutacion", "seleccion", "bacterias", "resistentes", "sobreviven", "reproducen"),
                rubricChecks = listOf(
                    "Expliqué que algunas bacterias ya tenían mutaciones que las hacían más resistentes",
                    "Señalé que el antibiótico elimina las sensibles y deja libres a las resistentes",
                    "Concluí que las sobrevivientes se reproducen dominando la población"
                ),
                modelSummary = "Las bacterias no 'aprenden' a vencer al antibiótico. Por variación genética al azar, unas pocas ya son algo resistentes. Si cortas el tratamiento antes de tiempo, matas a las débiles y dejas espacio libre para que las más resistentes sobrevivan y se reproduzcan, generando una población resistente por selección natural."
            ),
            flashcards = listOf(
                StudyFlashcard(
                    id = "fc_bio4_1",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Cuál es la diferencia fundamental entre el flujo de energía y el ciclo de la materia en un ecosistema?",
                    back = "La energía fluye en un solo sentido (Sol → seres vivos → calor perdido) y debe reponerse continuamente; la materia (C, N, agua) se recicla en ciclos cerrados.",
                    hint = "La energía no vuelve al Sol; los átomos sí vuelven al suelo.",
                    tags = listOf("ecología")
                ),
                StudyFlashcard(
                    id = "fc_bio4_2",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Cómo funcionan las vacunas en el sistema inmunológico?",
                    back = "Presentan un antígeno inofensivo o debilitado para activar linfocitos B y T y crear células de memoria, logrando una respuesta ultrarrápida ante una infección real.",
                    hint = "Entrenamiento seguro de la inmunidad adaptativa.",
                    tags = listOf("inmunidad")
                ),
                StudyFlashcard(
                    id = "fc_bio4_3",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    front = "¿Qué par de hormonas pancreáticas regulan la glucosa en sangre por retroalimentación negativa?",
                    back = "Insulina (baja la glucosa tras comer) y Glucagón (eleva la glucosa en ayuno liberándola del hígado).",
                    hint = "Trabajan como freno y acelerador de la glucemia.",
                    tags = listOf("homeostasis")
                )
            ),
            questions = listOf(
                PracticeQuestion(
                    id = "q_bio4_1",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Si los productores de un lago captan 10,000 kcal, ¿cuántas kcal llegan aproximadamente a los consumidores TERCIARIOS (regla del 10%)?",
                    payload = QuestionPayload.NumericInput(
                        expectedValue = 10.0,
                        tolerance = 0.5,
                        unit = "kcal",
                        placeholder = "Kilocalorías"
                    ),
                    hint1 = "Hay 3 saltos: Productor → Primario → Secundario → Terciario.",
                    hint2 = "10,000 → 1,000 → 100 → 10.",
                    solutionExplanation = "Productores (10,000) → Primarios (1,000) → Secundarios (100) → Terciarios (10 kcal).",
                    errorCategory = ErrorCategory.CALCULO
                ),
                PracticeQuestion(
                    id = "q_bio4_2",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.PREUNIVERSITARIO,
                    prompt = "¿Qué explicación describe correctamente la evolución por selección natural?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf(
                            "Los individuos cambian voluntariamente su ADN para sobrevivir",
                            "Las variantes heredables mejor adaptadas al ambiente dejan más descendencia con el paso de generaciones",
                            "Los organismos siempre evolucionan hacia mayor complejidad e inteligencia",
                            "Un rasgo entrenado durante la vida pasa automáticamente a los hijos"
                        ),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "Los organismos no controlan sus mutaciones genéticas.",
                            "Correcto: reproducción diferencial de variantes heredables en un entorno dado.",
                            "La evolución no tiene meta ni escala de progreso; solo adapta a condiciones locales.",
                            "Esa es la hipótesis descartada de herencia de caracteres adquiridos (Lamarck)."
                        )
                    ),
                    hint1 = "La unidad que evoluciona es la población a través de generaciones, no un solo individuo.",
                    hint2 = "Busca la opción sobre reproducción diferencial de rasgos heredables.",
                    solutionExplanation = "La selección natural favorece la supervivencia y reproducción diferencial de variantes genéticas ventajosas.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio4_3",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "¿Qué hormona libera el páncreas cuando aumenta la glucosa en sangre después de comer?",
                    payload = QuestionPayload.MultipleChoice(
                        options = listOf("Adrenalina", "Insulina", "Glucagón", "Melatonina"),
                        correctIndex = 1,
                        distractorExplanations = listOf(
                            "La adrenalina prepara al cuerpo para alerta/huida elevando glucosa.",
                            "Correcto: la insulina promueve la entrada de glucosa a las células reduciendo la glucemia.",
                            "El glucagón hace lo contrario: eleva la glucosa en ayuno.",
                            "La melatonina regula el ciclo sueño-vigilia."
                        )
                    ),
                    hint1 = "Su déficit o resistencia está relacionada con la diabetes.",
                    hint2 = "Actúa para bajar el azúcar en sangre.",
                    solutionExplanation = "La insulina señala a las células absorber glucosa, restaurando la homeostasis.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                ),
                PracticeQuestion(
                    id = "q_bio4_4",
                    unitId = "bio_4_evolucion_sistemas",
                    subjectId = SubjectId.BIOLOGY,
                    difficulty = DifficultyLevel.INTERMEDIO,
                    prompt = "Ordena los niveles de una cadena trófica desde la entrada de energía hasta el reciclaje final.",
                    payload = QuestionPayload.OrderSteps(
                        correctOrder = listOf(
                            "Productores autótrofos (plantas y algas)",
                            "Consumidores primarios (herbívoros)",
                            "Consumidores secundarios (carnívoros)",
                            "Descomponedores (hongos y bacterias que devuelven nutrientes)"
                        )
                    ),
                    hint1 = "Empieza por quienes capturan luz solar.",
                    hint2 = "Termina por quienes cierran el ciclo de materia.",
                    solutionExplanation = "Productores → Consumidores primarios → Secundarios → Descomponedores.",
                    errorCategory = ErrorCategory.CONCEPTUAL
                )
            )
        )
    )
}
