# Códice — Estudio Profundo de Materias Troncales (Android Nativa)

Aplicación Android nativa (Kotlin + Jetpack Compose + SQLite offline) diseñada para dominar las **7 materias básicas** de nivel Secundaria y Bachillerato/Preuniversitario sin recurrir a plantillas genéricas ni cuestionarios superficiales.

## Qué hace diferente a Códice

### 1. Currículo completo y riguroso (7 materias · 28 unidades · 100% offline)
- **Matemáticas**: Álgebra y ecuaciones · Funciones y geometría analítica · Trigonometría y geometría · Logaritmos, derivadas y probabilidad.
- **Física**: Cinemática y tiro parabólico · Dinámica y leyes de Newton · Trabajo, energía y termodinámica · Electricidad, circuitos y ondas.
- **Química**: Estructura atómica y tabla periódica · Enlace químico y nomenclatura · El mol y estequiometría · Ácidos, bases (pH) y química orgánica.
- **Biología**: La célula y transporte · Metabolismo, mitosis y meiosis · Genética mendeliana y molecular · Evolución, ecología y homeostasis.
- **Lengua y Literatura**: Morfosintaxis · Comprensión lectora, argumentación y falacias · Ortografía razonada y puntuación · Retórica, métrica y movimientos literarios.
- **Historia**: Civilizaciones antiguas y mundo clásico · Edad Media, Renacimiento y Virreinatos · Ilustración, revoluciones y siglo XIX · Siglo XX y mundo contemporáneo.
- **Geografía**: Cartografía, husos horarios y tectónica · Atmósfera, climas Köppen y biomas · Demografía y transición demográfica · Geopolítica y sustentabilidad.

### 2. Motor pedagógico de 5 capas por unidad
1. **Lección estructurada + Ejemplo resuelto interactivo paso a paso**: el estudiante predice cada paso antes de revelarlo, con **Trampas Comunes de Examen** y **Conexiones Interdisciplinarias** navegables entre materias.
2. **Práctica activa variada**: preguntas de *Opción Múltiple Razonada* (explicación específica por distractor), *Cálculo Exacto / Fracciones* y *Reordenamiento de Pasos/Cronologías*, con **Pistas Socráticas en 2 niveles**.
3. **Calibración metacognitiva**: antes de verificar cada pregunta indicas tu nivel de confianza (*Adiviné / Dudoso / Seguro*). Si fallas estando *Seguro*, la app detecta una **Ilusión de Competencia** y prioriza ese error.
4. **Reto Feynman ("Explícalo con tus palabras")**: evalúa tu redacción libre contra los conceptos medulares de la unidad, muestra qué conceptos olvidaste y guarda tu explicación en SQLite.
5. **Repetición Espaciada real (SM-2)**: 84 tarjetas activas con cálculo de factor de facilidad, curva de retención estimada y cola diaria priorizada.

### 3. Siete laboratorios interactivos propios en Jetpack Compose Canvas
- **Matemáticas**: Graficador interactivo de parábolas, senoides y exponenciales con recta tangente en vivo, derivada $f'(x_0)$ y discriminante.
- **Física**: Simulador animado de tiro parabólico en Tierra, Marte y Luna con vectores $v_x, v_y$, alcance y altura máxima.
- **Química**: Tabla periódica interactiva con **modelo atómico de Bohr en Canvas** + **Calculadora de Masa Molar** con soporte de paréntesis (ej. `Ca(OH)2`, `Al2(SO4)3`) y composición porcentual.
- **Biología**: Visor interactivo de organelos celulares en Canvas + **Simulador de Cuadro de Punnett** (dominancia completa e incompleta).
- **Lengua**: **Medidor automático de versos** (sinalefas + regla aguda/llana/esdrújula) + **Taller táctil de análisis sintáctico**.
- **Historia**: **Línea de tiempo comparada** (Eurasia/Mundo vs América/Hispanoamérica) con cadenas causales.
- **Geografía**: **Atlas climático interactivo** por latitud, altitud y sombra orográfica con clasificación de Köppen y biomas en vivo.

### 4. Simulacro cronometrado, Cuaderno de Errores y Temporizador Pomodoro
- **Simulacro intercalado**: mezcla preguntas de las materias elegidas con cronómetro opcional y autopsia de resultados por materia.
- **Cuaderno de Errores**: almacena fallos, notas personales de diagnóstico y permite lanzar sesiones de recuperación solo sobre tus fallos pendientes.
- **Temporizador Pomodoro**: bloques de 15 / 25 / 45 minutos con anillo visual y registro automático en tu meta diaria y racha.
- **Estética editorial**: modos **Papel Pergamino** (claro) y **Pizarra Nocturna** (oscuro) con tipografía académica.

---

## Cómo obtener e instalar el APK en tu Android

### Opción A — Compilación directa en Android Studio (más sencilla en PC)
1. Abre Android Studio y selecciona **Open** eligiendo esta carpeta (`codice-android`).
2. Espera a que Gradle 8.9 sincronice dependencias (requiere JDK 17 y Android SDK API 35).
3. En el menú superior ve a **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
4. Copia `app/build/outputs/apk/debug/app-debug.apk` a tu teléfono Android y ábrelo para instalarlo (habilita *Instalar apps de origen desconocido* si Android lo solicita).

### Opción B — Descargar el APK compilado en la nube con GitHub Actions (sin instalar Android Studio)
1. Crea un repositorio en GitHub y sube el contenido de esta carpeta.
2. El workflow incluido en `.github/workflows/build-apk.yml` ejecutará las pruebas unitarias (`CodiceEnginesTest`) y compilará el APK automáticamente.
3. En GitHub entra a la pestaña **Actions → Compilar APK Android (Códice) → Artifacts** y descarga `Codice-Estudio-Android-APK` directamente en tu celular.

### Opción C — Línea de comandos (Linux / macOS)
```bash
chmod +x scripts/build-apk.sh
./scripts/build-apk.sh
```
El APK resultante quedará en `app/build/outputs/apk/debug/app-debug.apk`.
