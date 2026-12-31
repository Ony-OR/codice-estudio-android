package com.codice.estudio.ui.labs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.theme.SemanticDanger
import com.codice.estudio.ui.theme.SemanticSuccess
import com.codice.estudio.ui.theme.subjectAccentColor
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

// ═══════════════════════════════════════════════════════════════════════════════
// 5. LABORATORIO DE LENGUA — Taller de Sintaxis y Medidor de Versos
// ═══════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.LANGUAGE, darkTheme)
    var mode by remember { mutableIntStateOf(0) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = mode == 0, onClick = { mode = 0 }, label = { Text("Medidor de Versos") })
            FilterChip(selected = mode == 1, onClick = { mode = 1 }, label = { Text("Taller de Sintaxis") })
        }

        if (mode == 0) {
            var verse by remember { mutableStateOf("Hombres necios que acusáis") }
            val presets = listOf(
                "Hombres necios que acusáis" to "Sor Juana",
                "En tanto que de rosa y de azucena" to "Garcilaso",
                "Volverán las oscuras golondrinas" to "Bécquer",
                "Caminante no hay camino" to "Machado"
            )
            val analysis = remember(verse) { LanguageMetricEngine.analyzeVerse(verse) }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                presets.forEach { (line, author) ->
                    FilterChip(
                        selected = verse == line,
                        onClick = { verse = line },
                        label = { Text(author) }
                    )
                }
            }

            OutlinedTextField(
                value = verse,
                onValueChange = { verse = it },
                label = { Text("Escribe un verso en español") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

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
                        Column {
                            Text(analysis.verseName, style = MaterialTheme.typography.titleLarge, color = accent)
                            Text(analysis.artType, style = MaterialTheme.typography.bodySmall)
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = accent
                        ) {
                            Text(
                                text = "${analysis.metricSyllables} síl.",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                    HorizontalDivider()
                    Text(
                        text = "Sílabas gramaticales: ${analysis.grammaticalSyllables}  −  Sinalefas: ${analysis.sinalefaCount}  " +
                            "(${if (analysis.accentAdjustment >= 0) "+${analysis.accentAdjustment}" else "${analysis.accentAdjustment}"} por palabra final ${analysis.finalWordAccent})",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        } else {
            var exIdx by remember { mutableIntStateOf(0) }
            val exercise = LanguageMetricEngine.syntaxExercises[exIdx]
            val assignments = remember(exercise.id) { mutableStateMapOf<Int, String>() }
            var selectedChunk by remember(exercise.id) { mutableIntStateOf(0) }
            var checked by remember(exercise.id) { mutableStateOf(false) }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                LanguageMetricEngine.syntaxExercises.forEachIndexed { idx, _ ->
                    FilterChip(
                        selected = exIdx == idx,
                        onClick = { exIdx = idx },
                        label = { Text("Oración ${idx + 1}") }
                    )
                }
            }

            Text(
                text = "Toca un fragmento y asígnale su función sintáctica:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                exercise.chunks.forEachIndexed { idx, chunk ->
                    val assigned = assignments[idx]
                    val isSel = selectedChunk == idx
                    val borderColor = when {
                        checked && assigned == chunk.correctRole -> SemanticSuccess
                        checked && assigned != chunk.correctRole -> SemanticDanger
                        isSel -> accent
                        else -> MaterialTheme.colorScheme.outline
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = borderColor.copy(alpha = if (isSel || checked) 0.14f else 0.04f),
                        border = BorderStroke(if (isSel) 2.dp else 1.dp, borderColor),
                        modifier = Modifier.clickable { selectedChunk = idx }
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                            Text(chunk.text, style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = assigned ?: "Sin asignar",
                                style = MaterialTheme.typography.labelMedium,
                                color = borderColor
                            )
                        }
                    }
                }
            }

            Text(
                text = "Asignar rol a «${exercise.chunks[selectedChunk].text}»:",
                style = MaterialTheme.typography.labelLarge
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                LanguageMetricEngine.syntaxRoles.forEach { role ->
                    FilterChip(
                        selected = assignments[selectedChunk] == role,
                        onClick = {
                            assignments[selectedChunk] = role
                            checked = false
                        },
                        label = { Text(role) }
                    )
                }
            }

            Button(
                onClick = { checked = true },
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Comprobar análisis sintáctico")
            }

            if (checked) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        exercise.chunks.forEachIndexed { idx, chunk ->
                            val ok = assignments[idx] == chunk.correctRole
                            Text(
                                text = "${if (ok) "✓" else "✕"} ${chunk.text} → ${chunk.correctRole}: ${chunk.explanation}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (ok) SemanticSuccess else SemanticDanger
                            )
                        }
                    }
                }
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 6. LABORATORIO DE HISTORIA — Línea de Tiempo Comparada y Causalidad
// ═══════════════════════════════════════════════════════════════════════════════

private data class TimelineEpoch(
    val eraLabel: String,
    val period: String,
    val worldTitle: String,
    val worldDetail: String,
    val americaTitle: String,
    val americaDetail: String,
    val causalChain: String
)

@Composable
fun HistoryTimelineLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.HISTORY, darkTheme)
    val epochs = remember {
        listOf(
            TimelineEpoch(
                eraLabel = "Antigüedad",
                period = "3000 a.C. – 476 d.C.",
                worldTitle = "Mesopotamia, Grecia y Roma",
                worldDetail = "Escritura cuneiforme, democracia ateniense, Derecho Romano y caída de Occidente (476).",
                americaTitle = "Olmecas, Teotihuacán y Clásico Maya",
                americaDetail = "Desarrollo independiente de agricultura de maíz, urbanismo monumental y matemática con cero.",
                causalChain = "Excedentes agrícolas → Ciudades-Estado → Escritura/Registros → Imperios regionales."
            ),
            TimelineEpoch(
                eraLabel = "Siglo XV–XVI",
                period = "1450 – 1550",
                worldTitle = "Imprenta, Constantinopla y Renacimiento",
                worldDetail = "Gutenberg (1450), toma otomana (1453) y auge del Humanismo científico.",
                americaTitle = "1492, Conquista y Virreinatos",
                americaDetail = "Caída de Tenochtitlán (1521) y Cusco (1532); Intercambio Colombino global.",
                causalChain = "Cierre de rutas terrestres a Asia → Exploración atlántica → Primera globalización económica."
            ),
            TimelineEpoch(
                eraLabel = "Revoluciones",
                period = "1760 – 1825",
                worldTitle = "Rev. Industrial y Revolución Francesa",
                worldDetail = "Máquina de vapor en Gran Bretaña; 1789 fin del absolutismo y guerras napoleónicas.",
                americaTitle = "Independencia de EE.UU. e Hispanoamérica",
                americaDetail = "1776 Constitución estadounidense; 1808 crisis española → juntas de 1810 y nuevas repúblicas.",
                causalChain = "Ilustración + invasión napoleónica (1808) → Colapso de legitimidad imperial → Repúblicas americanas."
            ),
            TimelineEpoch(
                eraLabel = "Guerras Mundiales",
                period = "1914 – 1945",
                worldTitle = "1ª GM, Crisis del 29 y 2ª GM",
                worldDetail = "Colapso de imperios europeos, Revolución Rusa (1917), totalitarismos y fundación de la ONU (1945).",
                americaTitle = "Revolución Mexicana e Industrialización",
                americaDetail = "Constitución social de 1917 y modelo de sustitución de importaciones tras 1929.",
                causalChain = "Tratado de Versalles (1919) + Gran Depresión (1929) → Totalitarismo → 2ª Guerra Mundial → ONU."
            ),
            TimelineEpoch(
                eraLabel = "Guerra Fría y Hoy",
                period = "1947 – Actualidad",
                worldTitle = "Mundo Bipolar, Muro de Berlín y Era Digital",
                worldDetail = "EE.UU. vs URSS, descolonización afroasiática, caída del Muro (1989) y globalización digital.",
                americaTitle = "Crisis de Misiles, Boom y Democratización",
                americaDetail = "Revolución Cubana (1959), dictaduras de los 70, retorno democrático y Boom Literario.",
                causalChain = "Disuasión nuclear → Conflictos indirectos y carrera espacial → Reconfiguración multipolar."
            )
        )
    }

    var selectedIdx by remember { mutableIntStateOf(2) }
    val current = epochs[selectedIdx]

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Barra cronológica interactiva
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            epochs.forEachIndexed { idx, ep ->
                FilterChip(
                    selected = selectedIdx == idx,
                    onClick = { selectedIdx = idx },
                    label = { Text(ep.eraLabel) }
                )
            }
        }

        // Indicador visual de época en la línea temporal
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = accent.copy(alpha = 0.12f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(current.eraLabel, style = MaterialTheme.typography.titleMedium, color = accent)
                Text(current.period, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.labelLarge)
            }
        }

        // Pistas paralelas sincronizadas
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("EURASIA / MUNDO", style = MaterialTheme.typography.labelMedium, color = Color(0xFF2B4C7E))
                    Text(current.worldTitle, style = MaterialTheme.typography.titleSmall)
                    Text(current.worldDetail, style = MaterialTheme.typography.bodySmall)
                }
            }
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("AMÉRICA / HISPANOAMÉRICA", style = MaterialTheme.typography.labelMedium, color = Color(0xFF1B7A5C))
                    Text(current.americaTitle, style = MaterialTheme.typography.titleSmall)
                    Text(current.americaDetail, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        // Cadena causal
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.08f)),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("CADENA CAUSAL CLAVE", style = MaterialTheme.typography.labelMedium, color = accent)
                Text(current.causalChain, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 7. LABORATORIO DE GEOGRAFÍA — Atlas Climático Köppen y Pisos Térmicos
// ═══════════════════════════════════════════════════════════════════════════════

private data class ClimateProfile(
    val koppenCode: String,
    val climateName: String,
    val biome: String,
    val avgTempC: Float,
    val annualRainMm: Int,
    val colorHex: Long,
    val summary: String
)

@Composable
fun GeographyAtlasLab(darkTheme: Boolean) {
    val accent = subjectAccentColor(SubjectId.GEOGRAPHY, darkTheme)
    var latitude by remember { mutableFloatStateOf(19f) } // -90 S a +90 N
    var altitudeMeters by remember { mutableFloatStateOf(2200f) } // 0 a 5000 m
    var coldCurrentOrRainShadow by remember { mutableStateOf(false) }

    val profile = remember(latitude, altitudeMeters, coldCurrentOrRainShadow) {
        computeClimate(latitude, altitudeMeters, coldCurrentOrRainShadow)
    }
    val profileColor = Color(profile.colorHex)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Globo interactivo con ángulo de incidencia solar y latitud seleccionada
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .padding(12.dp)
            ) {
                val center = Offset(size.width * 0.60f, size.height * 0.5f)
                val r = size.minDimension * 0.42f

                // Rayos solares paralelos desde la izquierda
                for (i in -2..2) {
                    val y = center.y + i * (r * 0.36f)
                    drawLine(
                        color = Color(0xFFD98A2B),
                        start = Offset(12f, y),
                        end = Offset(center.x - r - 18f, y),
                        strokeWidth = 3.5f,
                        cap = StrokeCap.Round
                    )
                }

                // Esfera terrestre
                drawCircle(color = Color(0xFF1E6F7E).copy(alpha = 0.2f), radius = r, center = center)
                drawCircle(color = accent, radius = r, center = center, style = Stroke(width = 3f))

                // Ecuador y Trópicos
                drawLine(
                    color = Color(0xFFC47A1E),
                    start = Offset(center.x - r, center.y),
                    end = Offset(center.x + r, center.y),
                    strokeWidth = 2.5f
                )
                val tropicDy = r * sin(23.5 * PI / 180.0).toFloat()
                val tropicDx = r * cos(23.5 * PI / 180.0).toFloat()
                drawLine(Color(0xFFC47A1E).copy(alpha = 0.45f), Offset(center.x - tropicDx, center.y - tropicDy), Offset(center.x + tropicDx, center.y - tropicDy), 1.5f)
                drawLine(Color(0xFFC47A1E).copy(alpha = 0.45f), Offset(center.x - tropicDx, center.y + tropicDy), Offset(center.x + tropicDx, center.y + tropicDy), 1.5f)

                // Punto de latitud actual en la cara iluminada
                val latRad = latitude * PI / 180.0
                val px = center.x - (r * cos(latRad)).toFloat()
                val py = center.y - (r * sin(latRad)).toFloat()
                drawCircle(color = profileColor, radius = 10f, center = Offset(px, py))

                // Barra de altitud a la derecha
                val barX = size.width - 26f
                val barTop = 18f
                val barBottom = size.height - 18f
                drawRect(
                    color = Color.Gray.copy(alpha = 0.25f),
                    topLeft = Offset(barX, barTop),
                    size = Size(12f, barBottom - barTop)
                )
                val altFrac = (altitudeMeters / 5000f).coerceIn(0f, 1f)
                val fillH = (barBottom - barTop) * altFrac
                drawRect(
                    color = profileColor,
                    topLeft = Offset(barX, barBottom - fillH),
                    size = Size(12f, fillH)
                )
            }
        }

        // Tarjeta Köppen + Bioma resultante
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = profileColor.copy(alpha = 0.1f)),
            border = BorderStroke(1.dp, profileColor.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(profile.biome, style = MaterialTheme.typography.titleLarge, color = profileColor)
                        Text(profile.climateName, style = MaterialTheme.typography.bodySmall)
                    }
                    Surface(shape = RoundedCornerShape(10.dp), color = profileColor) {
                        Text(
                            text = "Köppen ${profile.koppenCode}",
                            color = Color.White,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
                Text(profile.summary, style = MaterialTheme.typography.bodySmall)
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val latLabel = if (latitude >= 0) "${latitude.roundToInt()}° N" else "${abs(latitude).roundToInt()}° S"
            MetricMiniBox("Latitud", latLabel, accent, Modifier.weight(1f))
            MetricMiniBox("Temp. media", String.format("%.1f °C", profile.avgTempC), profileColor, Modifier.weight(1f))
            MetricMiniBox("Lluvia anual", "${profile.annualRainMm} mm", Color(0xFF2B4C7E), Modifier.weight(1f))
        }

        LabSliderRow("Latitud (-90° S a +90° N)", latitude, -90f..90f, accent) { latitude = it }
        LabSliderRow("Altitud (metros s.n.m.)", altitudeMeters, 0f..5000f, profileColor) { altitudeMeters = it }

        FilterChip(
            selected = coldCurrentOrRainShadow,
            onClick = { coldCurrentOrRainShadow = !coldCurrentOrRainShadow },
            label = { Text("Activar sombra orográfica / corriente fría (aridez)") }
        )
    }
}

private fun computeClimate(latitude: Float, altitudeMeters: Float, aridFactor: Boolean): ClimateProfile {
    val absLat = abs(latitude)
    // Temperatura al nivel del mar aproximada por latitud menos gradiente vertical (-6.5°C / 1000m)
    val seaLevelTemp = 28.5f - (absLat * 0.56f)
    val temp = seaLevelTemp - (altitudeMeters / 1000f) * 6.5f

    val baseRain = when {
        absLat < 12f -> 2400
        absLat < 22f -> 1300
        absLat < 33f -> 220 // Franja subtropical seca (célula de Hadley)
        absLat < 55f -> 900
        absLat < 68f -> 500
        else -> 210
    }
    val rain = if (aridFactor) (baseRain * 0.22f).roundToInt() else baseRain

    return when {
        temp < 0f -> ClimateProfile(
            koppenCode = "EF",
            climateName = "Polar de Hielos Perpetuos / Glacial",
            biome = "Casquete Polar o Alta Cumbre Glacial",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF4A7C9B,
            summary = "Temperaturas permanentemente bajo cero. Sin vegetación arbórea; hielo y nieve perpetuos."
        )
        temp < 8.5f -> ClimateProfile(
            koppenCode = "ET",
            climateName = "Polar de Tundra / Páramo de Montaña",
            biome = if (altitudeMeters > 2800f) "Páramo / Puna Andina" else "Tundra",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF3E7B8C,
            summary = "Suelos helados o fríos todo el año; dominan musgos, líquenes y pastizales resistentes al frío."
        )
        rain < 260 -> ClimateProfile(
            koppenCode = "BWh",
            climateName = "Seco Desértico",
            biome = "Desierto",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFFC47A1E,
            summary = "Evaporación muy superior a la lluvia (franja ~25-30° o sombra orográfica). Flora xerófita como cactáceas."
        )
        rain < 500 && temp > 10f -> ClimateProfile(
            koppenCode = "BSk",
            climateName = "Seco Estepario / Semiárido",
            biome = "Estepa y Matorral",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFFB0842A,
            summary = "Lluvias escasas y estacionales; pastizales áridos y matorrales."
        )
        absLat < 15f && temp >= 18f -> ClimateProfile(
            koppenCode = "Af",
            climateName = "Tropical Húmedo Ecuatorial",
            biome = "Selva Tropical Lluviosa",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF1B7A5C,
            summary = "Calor constante y lluvia abundante todo el año. Máxima biodiversidad del planeta (Amazonas, Congo)."
        )
        absLat < 24f && temp >= 18f -> ClimateProfile(
            koppenCode = "Aw",
            climateName = "Tropical con Estación Seca",
            biome = "Sabana Tropical",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF5D8A2F,
            summary = "Alternancia marcada entre época lluviosa y seca; grandes pastizales con árboles dispersos."
        )
        absLat in 50f..67f && altitudeMeters < 1500f -> ClimateProfile(
            koppenCode = "Dfc",
            climateName = "Continental Subártico",
            biome = "Taiga (Bosque Boreal)",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF2B5B4A,
            summary = "Inviernos largos y muy fríos con veranos frescos; bosques densos de coníferas (pinos y abetos)."
        )
        else -> ClimateProfile(
            koppenCode = "Cfb",
            climateName = "Templado Moderado",
            biome = if (altitudeMeters > 1600f) "Bosque Templado de Montaña" else "Bosque Templado",
            avgTempC = temp,
            annualRainMm = rain,
            colorHex = 0xFF3D7A2F,
            summary = "Estaciones equilibradas y lluvias regulares; bosques de robles, pinos y zonas agrícolas fértiles."
        )
    }
}
