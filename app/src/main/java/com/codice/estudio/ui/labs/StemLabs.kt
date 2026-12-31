package com.codice.estudio.ui.labs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.theme.subjectAccentColor
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.sin
import kotlin.math.sqrt

// ═══════════════════════════════════════════════════════════════════════════════
// 1. LABORATORIO DE MATEMÁTICAS — Graficador de Funciones, Raíces y Derivada
// ═══════════════════════════════════════════════════════════════════════════════

private enum class MathFunctionMode(val label: String) {
    QUADRATIC("Parábola ax²+bx+c"),
    SINE("Senoide a·sen(bx)+c"),
    EXPONENTIAL("Exponencial a·e^(bx)+c")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathGraphLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.MATH, darkTheme)
    val tangentColor = Color(0xFFD97706)
    var mode by remember { mutableStateOf(MathFunctionMode.QUADRATIC) }
    var coeffA by remember { mutableFloatStateOf(1.0f) }
    var coeffB by remember { mutableFloatStateOf(-2.0f) }
    var coeffC by remember { mutableFloatStateOf(-1.0f) }
    var probeX by remember { mutableFloatStateOf(1.5f) }

    fun eval(x: Float): Float = when (mode) {
        MathFunctionMode.QUADRATIC -> coeffA * x * x + coeffB * x + coeffC
        MathFunctionMode.SINE -> (coeffA * sin((coeffB * x).toDouble()) + coeffC).toFloat()
        MathFunctionMode.EXPONENTIAL -> (coeffA * exp((coeffB * x * 0.4f).toDouble()) + coeffC).toFloat()
    }

    val probeY = eval(probeX)
    val h = 0.001f
    val derivative = (eval(probeX + h) - eval(probeX - h)) / (2f * h)

    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val axisColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
    val surfaceColor = MaterialTheme.colorScheme.surface

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            MathFunctionMode.entries.forEach { m ->
                FilterChip(
                    selected = mode == m,
                    onClick = {
                        mode = m
                        when (m) {
                            MathFunctionMode.QUADRATIC -> { coeffA = 1f; coeffB = -2f; coeffC = -1f }
                            MathFunctionMode.SINE -> { coeffA = 2.5f; coeffB = 1.2f; coeffC = 0f }
                            MathFunctionMode.EXPONENTIAL -> { coeffA = 1.2f; coeffB = 1.0f; coeffC = -1f }
                        }
                    },
                    label = { Text(m.label) }
                )
            }
        }

        // Ecuación viva
        Surface(
            color = accent.copy(alpha = 0.12f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            val formulaText = when (mode) {
                MathFunctionMode.QUADRATIC ->
                    String.format("f(x) = %.1fx² %+.1fx %+.1f", coeffA, coeffB, coeffC)
                MathFunctionMode.SINE ->
                    String.format("f(x) = %.1f·sen(%.1fx) %+.1f", coeffA, coeffB, coeffC)
                MathFunctionMode.EXPONENTIAL ->
                    String.format("f(x) = %.1f·e^(%.2fx) %+.1f", coeffA, coeffB * 0.4f, coeffC)
            }
            Text(
                text = formulaText,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = accent,
                modifier = Modifier.padding(12.dp)
            )
        }

        // Plano cartesiano interactivo en Compose Canvas
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = surfaceColor),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .padding(8.dp)
            ) {
                val xRange = 6f
                val yRange = 6f
                val w = size.width
                val hCanvas = size.height

                fun toPxX(x: Float) = ((x + xRange) / (2f * xRange)) * w
                fun toPxY(y: Float) = ((yRange - y) / (2f * yRange)) * hCanvas

                // Cuadrícula
                for (i in -6..6) {
                    val px = toPxX(i.toFloat())
                    val py = toPxY(i.toFloat())
                    drawLine(gridColor, Offset(px, 0f), Offset(px, hCanvas), strokeWidth = 1f)
                    drawLine(gridColor, Offset(0f, py), Offset(w, py), strokeWidth = 1f)
                }

                // Ejes principales
                drawLine(axisColor, Offset(0f, toPxY(0f)), Offset(w, toPxY(0f)), strokeWidth = 2.5f)
                drawLine(axisColor, Offset(toPxX(0f), 0f), Offset(toPxX(0f), hCanvas), strokeWidth = 2.5f)

                // Curva f(x)
                val path = Path()
                var started = false
                val steps = 240
                for (s in 0..steps) {
                    val x = -xRange + (2f * xRange * s / steps)
                    val y = eval(x)
                    if (y.isFinite() && abs(y) <= yRange * 2.5f) {
                        val px = toPxX(x)
                        val py = toPxY(y)
                        if (!started) {
                            path.moveTo(px, py)
                            started = true
                        } else {
                            path.lineTo(px, py)
                        }
                    } else {
                        started = false
                    }
                }
                drawPath(path, color = accent, style = Stroke(width = 5f, cap = StrokeCap.Round))

                // Recta tangente en x0
                if (probeY.isFinite() && abs(probeY) <= yRange) {
                    val x1 = probeX - 2.2f
                    val y1 = probeY + derivative * (x1 - probeX)
                    val x2 = probeX + 2.2f
                    val y2 = probeY + derivative * (x2 - probeX)
                    drawLine(
                        color = tangentColor,
                        start = Offset(toPxX(x1), toPxY(y1)),
                        end = Offset(toPxX(x2), toPxY(y2)),
                        strokeWidth = 3f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f))
                    )
                    // Punto evaluado
                    drawCircle(
                        color = tangentColor,
                        radius = 9f,
                        center = Offset(toPxX(probeX), toPxY(probeY))
                    )
                }

                // Raíces y vértice si es cuadrática
                if (mode == MathFunctionMode.QUADRATIC && abs(coeffA) > 0.05f) {
                    val vx = -coeffB / (2f * coeffA)
                    val vy = eval(vx)
                    if (abs(vx) <= xRange && abs(vy) <= yRange) {
                        drawCircle(Color(0xFF1B7A5C), radius = 8f, center = Offset(toPxX(vx), toPxY(vy)))
                    }
                    val disc = coeffB * coeffB - 4f * coeffA * coeffC
                    if (disc >= 0f) {
                        val r1 = (-coeffB + sqrt(disc)) / (2f * coeffA)
                        val r2 = (-coeffB - sqrt(disc)) / (2f * coeffA)
                        listOf(r1, r2).forEach { r ->
                            if (abs(r) <= xRange) {
                                drawCircle(Color(0xFF9E2A3B), radius = 7f, center = Offset(toPxX(r), toPxY(0f)))
                            }
                        }
                    }
                }
            }
        }

        // Métricas analíticas en vivo
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MetricMiniBox(
                title = "f(x₀)",
                value = String.format("(%.1f, %.2f)", probeX, probeY),
                accent = accent,
                modifier = Modifier.weight(1f)
            )
            MetricMiniBox(
                title = "Derivada f'(x₀)",
                value = String.format("%.2f", derivative),
                accent = tangentColor,
                modifier = Modifier.weight(1f)
            )
            if (mode == MathFunctionMode.QUADRATIC && abs(coeffA) > 0.05f) {
                val disc = coeffB * coeffB - 4f * coeffA * coeffC
                MetricMiniBox(
                    title = "Discriminante Δ",
                    value = String.format("%.1f (%s)", disc, when {
                        disc > 0.05f -> "2 raíces"
                        disc < -0.05f -> "0 reales"
                        else -> "1 doble"
                    }),
                    accent = Color(0xFF1B7A5C),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Controles deslizantes
        LabSliderRow("Parámetro a", coeffA, -3f..3f, accent) { coeffA = it }
        LabSliderRow("Parámetro b", coeffB, -4f..4f, accent) { coeffB = it }
        LabSliderRow("Parámetro c", coeffC, -4f..4f, accent) { coeffC = it }
        LabSliderRow("Punto tangente x₀", probeX, -5f..5f, tangentColor) { probeX = it }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 2. LABORATORIO DE FÍSICA — Simulador Animado de Tiro Parabólico
// ═══════════════════════════════════════════════════════════════════════════════

private data class PlanetGravity(val name: String, val g: Float)

@Composable
fun PhysicsProjectileLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.PHYSICS, darkTheme)
    val planets = remember {
        listOf(
            PlanetGravity("Tierra (9.8)", 9.8f),
            PlanetGravity("Marte (3.7)", 3.71f),
            PlanetGravity("Luna (1.6)", 1.62f)
        )
    }
    var selectedPlanet by remember { mutableStateOf(planets[0]) }
    var angleDeg by remember { mutableFloatStateOf(45f) }
    var velocity by remember { mutableFloatStateOf(25f) }
    var simTime by remember { mutableFloatStateOf(0f) }
    var isRunning by remember { mutableStateOf(false) }

    val rad = angleDeg * PI.toFloat() / 180f
    val vx0 = velocity * cos(rad)
    val vy0 = velocity * sin(rad)
    val g = selectedPlanet.g
    val totalFlightTime = (2f * vy0) / g
    val maxHeight = (vy0 * vy0) / (2f * g)
    val totalRange = vx0 * totalFlightTime

    LaunchedEffect(isRunning, angleDeg, velocity, selectedPlanet) {
        if (isRunning) {
            simTime = 0f
            val dt = 0.03f
            while (simTime < totalFlightTime && isRunning) {
                delay(24L)
                simTime = (simTime + dt * (totalFlightTime / 2.2f).coerceIn(0.6f, 2.5f))
                    .coerceAtMost(totalFlightTime)
            }
            isRunning = false
        }
    }

    val curX = vx0 * simTime
    val curY = (vy0 * simTime - 0.5f * g * simTime * simTime).coerceAtLeast(0f)
    val curVy = vy0 - g * simTime

    val groundColor = MaterialTheme.colorScheme.outline
    val surfaceColor = MaterialTheme.colorScheme.surface

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            planets.forEach { planet ->
                FilterChip(
                    selected = selectedPlanet == planet,
                    onClick = {
                        selectedPlanet = planet
                        isRunning = false
                        simTime = 0f
                    },
                    label = { Text(planet.name) }
                )
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = surfaceColor),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(14.dp)
            ) {
                val padBottom = 22f
                val usableW = size.width - 24f
                val usableH = size.height - padBottom - 16f

                val scaleX = usableW / totalRange.coerceAtLeast(10f)
                val scaleY = usableH / maxHeight.coerceAtLeast(5f)
                val scale = minOf(scaleX, scaleY)

                val originX = 12f
                val originY = size.height - padBottom

                // Suelo
                drawLine(
                    color = groundColor,
                    start = Offset(0f, originY),
                    end = Offset(size.width, originY),
                    strokeWidth = 3f
                )

                // Trayectoria punteada completa
                val path = Path()
                val steps = 80
                for (i in 0..steps) {
                    val t = totalFlightTime * i / steps
                    val x = vx0 * t
                    val y = (vy0 * t - 0.5f * g * t * t).coerceAtLeast(0f)
                    val px = originX + x * scale
                    val py = originY - y * scale
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                drawPath(
                    path = path,
                    color = accent.copy(alpha = 0.45f),
                    style = Stroke(
                        width = 4f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                    )
                )

                // Punto de altura máxima
                val apexX = originX + (totalRange / 2f) * scale
                val apexY = originY - maxHeight * scale
                drawCircle(Color(0xFF1B7A5C), radius = 6f, center = Offset(apexX, apexY))

                // Proyectil actual y vectores de velocidad vx, vy
                val ballX = originX + curX * scale
                val ballY = originY - curY * scale
                val vecScale = 1.6f

                // Vector vx (azul)
                drawLine(
                    color = Color(0xFF2B4C7E),
                    start = Offset(ballX, ballY),
                    end = Offset(ballX + vx0 * vecScale, ballY),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )
                // Vector vy (rojo/cobre)
                drawLine(
                    color = Color(0xFF9E2A3B),
                    start = Offset(ballX, ballY),
                    end = Offset(ballX, ballY - curVy * vecScale),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )
                drawCircle(color = accent, radius = 11f, center = Offset(ballX, ballY))
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { isRunning = true },
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(if (isRunning) "En vuelo..." else "Lanzar proyectil")
            }
            OutlinedButton(
                onClick = {
                    isRunning = false
                    simTime = 0f
                }
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = "Reiniciar")
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricMiniBox("Alcance R", String.format("%.1f m", totalRange), accent, Modifier.weight(1f))
            MetricMiniBox("Altura máx", String.format("%.1f m", maxHeight), Color(0xFF1B7A5C), Modifier.weight(1f))
            MetricMiniBox("Vuelo", String.format("%.2f s", totalFlightTime), Color(0xFF2B4C7E), Modifier.weight(1f))
        }

        Text(
            text = String.format("Instante t = %.2fs  |  vx = %.1f m/s (cte)  |  vy = %.1f m/s", simTime, vx0, curVy),
            style = MaterialTheme.typography.bodySmall,
            fontFamily = FontFamily.Monospace,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LabSliderRow("Ángulo θ (°)", angleDeg, 10f..85f, accent) {
            angleDeg = it
            if (!isRunning) simTime = 0f
        }
        LabSliderRow("Velocidad v₀ (m/s)", velocity, 8f..45f, accent) {
            velocity = it
            if (!isRunning) simTime = 0f
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 3. LABORATORIO DE QUÍMICA — Tabla Periódica, Bohr y Masa Molar
// ═══════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChemistryPeriodicLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.CHEMISTRY, darkTheme)
    var selectedElement by remember { mutableStateOf(ChemistryFormulaEngine.elements.first { it.symbol == "C" }) }
    var selectedCategory by remember { mutableStateOf<ElementCategory?>(null) }
    var formulaInput by remember { mutableStateOf("H2SO4") }

    val filtered = remember(selectedCategory) {
        if (selectedCategory == null) ChemistryFormulaEngine.elements
        else ChemistryFormulaEngine.elements.filter { it.category == selectedCategory }
    }
    val formulaResult = remember(formulaInput) { ChemistryFormulaEngine.parseFormula(formulaInput) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Filtro por familia química
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = selectedCategory == null,
                onClick = { selectedCategory = null },
                label = { Text("Todos (${ChemistryFormulaEngine.elements.size})") }
            )
            ElementCategory.entries.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text(cat.label) }
                )
            }
        }

        // Mosaico compacto de elementos
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            filtered.forEach { el ->
                val elColor = Color(el.category.colorHex)
                val isSelected = el.symbol == selectedElement.symbol
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) elColor else elColor.copy(alpha = 0.12f),
                    border = BorderStroke(if (isSelected) 2.dp else 1.dp, elColor.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .width(54.dp)
                        .clickable { selectedElement = el }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp)
                    ) {
                        Text(
                            text = el.number.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = el.symbol,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else elColor
                        )
                    }
                }
            }
        }

        // Ficha + Modelo de Bohr Canvas del elemento seleccionado
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val elColor = Color(selectedElement.category.colorHex)
                // Modelo atómico de Bohr
                Canvas(modifier = Modifier.size(116.dp)) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val maxR = size.minDimension / 2f - 8f
                    val shellsCount = selectedElement.shells.size
                    drawCircle(color = elColor, radius = 14f, center = center)
                    selectedElement.shells.forEachIndexed { idx, electronCount ->
                        val r = 24f + ((maxR - 24f) * (idx + 1) / shellsCount.coerceAtLeast(1))
                        drawCircle(
                            color = elColor.copy(alpha = 0.35f),
                            radius = r,
                            center = center,
                            style = Stroke(width = 2f)
                        )
                        val visibleDots = electronCount.coerceAtMost(18)
                        for (e in 0 until visibleDots) {
                            val angle = (2.0 * PI * e / visibleDots) - PI / 2.0
                            val ex = center.x + (r * cos(angle)).toFloat()
                            val ey = center.y + (r * sin(angle)).toFloat()
                            drawCircle(color = elColor, radius = 4f, center = Offset(ex, ey))
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "${selectedElement.number} · ${selectedElement.name} (${selectedElement.symbol})",
                        style = MaterialTheme.typography.titleMedium,
                        color = elColor
                    )
                    Text(
                        text = "${selectedElement.category.label} · Grupo ${selectedElement.group}, Periodo ${selectedElement.period}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Masa: ${selectedElement.atomicMass} g/mol  |  EN: ${selectedElement.electronegativity ?: "—"}",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Capas e⁻: ${selectedElement.shells.joinToString("-")}  |  Oxid.: ${selectedElement.oxidationStates}",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = selectedElement.keyFact,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        HorizontalDivider()

        // Calculadora de Masa Molar y Composición Porcentual
        Text("Calculadora de Masa Molar", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("H2O", "H2SO4", "C6H12O6", "Ca(OH)2", "NaCl", "Fe2O3", "CO2").forEach { preset ->
                FilterChip(
                    selected = formulaInput == preset,
                    onClick = { formulaInput = preset },
                    label = { Text(preset, fontFamily = FontFamily.Monospace) }
                )
            }
        }

        OutlinedTextField(
            value = formulaInput,
            onValueChange = { formulaInput = it },
            label = { Text("Fórmula química (ej. Al2(SO4)3)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        val breakdown = formulaResult.getOrNull()
        val formulaError = formulaResult.exceptionOrNull()
        if (breakdown != null) {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.08f)),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(breakdown.formula, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${breakdown.totalMolarMass} g/mol",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                    }
                    breakdown.elements.forEach { contrib ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "${contrib.element.name} (${contrib.element.symbol} × ${contrib.count})",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    "${contrib.subtotalMass} g · ${contrib.massPercent}%",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            LinearProgressIndicator(
                                progress = { (contrib.massPercent / 100.0).toFloat().coerceIn(0f, 1f) },
                                color = Color(contrib.element.category.colorHex),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                            )
                        }
                    }
                }
            }
        } else if (formulaError != null) {
            Text(
                text = formulaError.message ?: "Fórmula no reconocida",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 4. LABORATORIO DE BIOLOGÍA — Visor Celular Interactivo & Cuadro de Punnett
// ═══════════════════════════════════════════════════════════════════════════════

private data class CellOrganelle(
    val id: String,
    val name: String,
    val role: String,
    val analogy: String,
    val colorHex: Long,
    val normX: Float,
    val normY: Float
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BiologyCellGeneticsLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.BIOLOGY, darkTheme)
    var subTab by remember { mutableIntStateOf(0) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = subTab == 0, onClick = { subTab = 0 }, label = { Text("Célula Interactiva") })
            FilterChip(selected = subTab == 1, onClick = { subTab = 1 }, label = { Text("Cuadro de Punnett") })
        }

        if (subTab == 0) {
            val organelles = remember {
                listOf(
                    CellOrganelle("nucleus", "Núcleo", "Resguarda el ADN y coordina la transcripción genética a ARNm.", "Biblioteca central / dirección", 0xFF5B4B9E, 0.50f, 0.48f),
                    CellOrganelle("mito", "Mitocondria", "Produce ATP mediante respiración celular aeróbica (ciclo de Krebs).", "Central eléctrica", 0xFFC45D1E, 0.25f, 0.65f),
                    CellOrganelle("golgi", "Aparato de Golgi", "Modifica, etiqueta y empaqueta proteínas en vesículas para exportación.", "Centro postal y logística", 0xFFB8860B, 0.74f, 0.63f),
                    CellOrganelle("rer", "Retículo Endopl. Rugoso", "Tachonado de ribosomas; pliega y transporta proteínas secretoras.", "Línea de ensamblaje", 0xFF1E6F7E, 0.36f, 0.30f),
                    CellOrganelle("chloro", "Cloroplasto (vegetal)", "Convierte luz solar, CO₂ y agua en glucosa mediante fotosíntesis.", "Panel solar bioquímico", 0xFF2D8A4E, 0.74f, 0.30f),
                    CellOrganelle("membrane", "Membrana Plasmática", "Bicapa fosfolipídica semipermeable que regula ósmosis y transporte.", "Aduana selectiva", 0xFF9E2A3B, 0.50f, 0.88f)
                )
            }
            var selected by remember { mutableStateOf(organelles[0]) }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .padding(12.dp)
                ) {
                    val w = size.width
                    val h = size.height
                    // Membrana externa
                    drawOval(
                        color = accent.copy(alpha = 0.08f),
                        topLeft = Offset(w * 0.06f, h * 0.06f),
                        size = Size(w * 0.88f, h * 0.88f)
                    )
                    drawOval(
                        color = if (selected.id == "membrane") Color(0xFF9E2A3B) else accent.copy(alpha = 0.55f),
                        topLeft = Offset(w * 0.06f, h * 0.06f),
                        size = Size(w * 0.88f, h * 0.88f),
                        style = Stroke(width = if (selected.id == "membrane") 8f else 4f)
                    )

                    organelles.filter { it.id != "membrane" }.forEach { org ->
                        val cx = w * org.normX
                        val cy = h * org.normY
                        val color = Color(org.colorHex)
                        val isSel = org.id == selected.id
                        val radius = if (org.id == "nucleus") 36f else 22f
                        if (isSel) {
                            drawCircle(color.copy(alpha = 0.25f), radius = radius + 12f, center = Offset(cx, cy))
                        }
                        drawCircle(color = color, radius = radius, center = Offset(cx, cy))
                        if (org.id == "nucleus") {
                            drawCircle(Color.White.copy(alpha = 0.35f), radius = 12f, center = Offset(cx + 6f, cy - 4f))
                        }
                    }
                }
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                organelles.forEach { org ->
                    FilterChip(
                        selected = selected.id == org.id,
                        onClick = { selected = org },
                        label = { Text(org.name) }
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(selected.colorHex).copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, Color(selected.colorHex).copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(selected.name, style = MaterialTheme.typography.titleMedium, color = Color(selected.colorHex))
                    Text(selected.role, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "Analogía rápida: ${selected.analogy}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            // Simulador de Cuadro de Punnett
            val genotypes = listOf("AA", "Aa", "aa")
            var parent1 by remember { mutableStateOf("Aa") }
            var parent2 by remember { mutableStateOf("Aa") }
            var incompleteDominance by remember { mutableStateOf(false) }

            Text("Progenitor 1 (A = Flor violeta dominante, a = blanca recesiva)", style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                genotypes.forEach { g ->
                    FilterChip(selected = parent1 == g, onClick = { parent1 = g }, label = { Text(g) })
                }
            }
            Text("Progenitor 2", style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                genotypes.forEach { g ->
                    FilterChip(selected = parent2 == g, onClick = { parent2 = g }, label = { Text(g) })
                }
            }
            FilterChip(
                selected = incompleteDominance,
                onClick = { incompleteDominance = !incompleteDominance },
                label = { Text(if (incompleteDominance) "Modo: Dominancia incompleta (Aa = Rosa)" else "Modo: Dominancia completa (Aa = Violeta)") }
            )

            val g1 = listOf(parent1[0].toString(), parent1[1].toString())
            val g2 = listOf(parent2[0].toString(), parent2[1].toString())
            val cells = listOf(
                normalizeGenotype(g1[0], g2[0]),
                normalizeGenotype(g1[0], g2[1]),
                normalizeGenotype(g1[1], g2[0]),
                normalizeGenotype(g1[1], g2[1])
            )

            val countAA = cells.count { it == "AA" } * 25
            val countAa = cells.count { it == "Aa" } * 25
            val countaa = cells.count { it == "aa" } * 25

            // Tabla 2x2 de Punnett
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        Text("×", modifier = Modifier.width(40.dp), fontWeight = FontWeight.Bold)
                        Text(g2[0], modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                        Text(g2[1], modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    }
                    for (row in 0..1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(g1[row], modifier = Modifier.width(32.dp), fontWeight = FontWeight.Bold)
                            for (col in 0..1) {
                                val geno = cells[row * 2 + col]
                                val cellColor = when {
                                    geno == "AA" -> Color(0xFF6B3FA0)
                                    geno == "Aa" && incompleteDominance -> Color(0xFFD66A95)
                                    geno == "Aa" -> Color(0xFF7D55B0)
                                    else -> Color(0xFF8A99A8)
                                }
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(52.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(cellColor.copy(alpha = 0.2f))
                                        .border(1.5.dp, cellColor, RoundedCornerShape(10.dp))
                                ) {
                                    Text(geno, style = MaterialTheme.typography.titleMedium, color = cellColor, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MetricMiniBox("AA", "$countAA%", Color(0xFF6B3FA0), Modifier.weight(1f))
                MetricMiniBox("Aa", "$countAa%", Color(0xFFD66A95), Modifier.weight(1f))
                MetricMiniBox("aa", "$countaa%", accent, Modifier.weight(1f))
            }

            val phenoSummary = if (incompleteDominance) {
                "Fenotipos: $countAA% Violeta · $countAa% Rosa · $countaa% Blanca"
            } else {
                "Fenotipos: ${countAA + countAa}% Dominante (Violeta) · $countaa% Recesivo (Blanca)"
            }
            Text(phenoSummary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        }
    }
}

private fun normalizeGenotype(a: String, b: String): String {
    return if (a == "A" || b == "a") "$a$b" else "$b$a"
}

// ═══════════════════════════════════════════════════════════════════════════════
// Helpers compartidos para los Laboratorios
// ═══════════════════════════════════════════════════════════════════════════════

@Composable
internal fun LabSliderRow(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    accent: Color,
    onValueChange: (Float) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Text(
                text = String.format("%.1f", value),
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = accent
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(thumbColor = accent, activeTrackColor = accent)
        )
    }
}

@Composable
internal fun MetricMiniBox(
    title: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = accent.copy(alpha = 0.1f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleSmall, color = accent, fontWeight = FontWeight.Bold)
        }
    }
}
