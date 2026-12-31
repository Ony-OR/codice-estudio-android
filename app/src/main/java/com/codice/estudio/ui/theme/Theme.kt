package com.codice.estudio.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.codice.estudio.domain.model.SubjectId

// Paleta Editorial: Papel Pergamino (Claro) & Pizarra Nocturna (Oscuro)
val ParchmentBackground = Color(0xFFF7F4EC)
val ParchmentSurface = Color(0xFFFFFDF8)
val ParchmentSurfaceVariant = Color(0xFFEDE7DA)
val InkPrimary = Color(0xFF1A2230)
val InkSecondary = Color(0xFF4B5563)
val BrassAccent = Color(0xFFC47A1E)
val OutlineParchment = Color(0xFFDAD2C2)

val SlateBackground = Color(0xFF0F131A)
val SlateSurface = Color(0xFF171D27)
val SlateSurfaceVariant = Color(0xFF212938)
val ChalkPrimary = Color(0xFFF2EFE8)
val ChalkSecondary = Color(0xFFA7B0BE)
val AmberGold = Color(0xFFE5A44D)
val OutlineSlate = Color(0xFF2E384B)

val SemanticSuccess = Color(0xFF1F7A52)
val SemanticSuccessDark = Color(0xFF5CE0A8)
val SemanticWarning = Color(0xFFC27814)
val SemanticWarningDark = Color(0xFFF2B65A)
val SemanticDanger = Color(0xFFB3323E)
val SemanticDangerDark = Color(0xFFF27986)

private val CodiceLightColorScheme = lightColorScheme(
    primary = Color(0xFF1F3A5F),
    onPrimary = Color(0xFFFFFDF8),
    primaryContainer = Color(0xFFDCE6F4),
    onPrimaryContainer = Color(0xFF102542),
    secondary = BrassAccent,
    onSecondary = Color(0xFFFFFDF8),
    secondaryContainer = Color(0xFFF7E5C8),
    onSecondaryContainer = Color(0xFF3E2404),
    tertiary = Color(0xFF1B7A5C),
    onTertiary = Color(0xFFFFFDF8),
    background = ParchmentBackground,
    onBackground = InkPrimary,
    surface = ParchmentSurface,
    onSurface = InkPrimary,
    surfaceVariant = ParchmentSurfaceVariant,
    onSurfaceVariant = InkSecondary,
    outline = OutlineParchment,
    outlineVariant = Color(0xFFE7E0D3),
    error = SemanticDanger,
    onError = Color.White
)

private val CodiceDarkColorScheme = darkColorScheme(
    primary = Color(0xFF8AB8FA),
    onPrimary = Color(0xFF0B1C33),
    primaryContainer = Color(0xFF1C304F),
    onPrimaryContainer = Color(0xFFD8E6FF),
    secondary = AmberGold,
    onSecondary = Color(0xFF2B1800),
    secondaryContainer = Color(0xFF422C0E),
    onSecondaryContainer = Color(0xFFFFDFB5),
    tertiary = Color(0xFF5CE0B3),
    onTertiary = Color(0xFF03291C),
    background = SlateBackground,
    onBackground = ChalkPrimary,
    surface = SlateSurface,
    onSurface = ChalkPrimary,
    surfaceVariant = SlateSurfaceVariant,
    onSurfaceVariant = ChalkSecondary,
    outline = OutlineSlate,
    outlineVariant = Color(0xFF263042),
    error = SemanticDangerDark,
    onError = Color(0xFF38090F)
)

val CodiceTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 17.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.4.sp
    )
)

@Composable
fun CodiceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CodiceDarkColorScheme else CodiceLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = CodiceTypography,
        content = content
    )
}

fun subjectAccentColor(subjectId: SubjectId, darkTheme: Boolean): Color {
    return Color(if (darkTheme) subjectId.accentDarkHex else subjectId.accentLightHex)
}

fun subjectIcon(subjectId: SubjectId): ImageVector = when (subjectId) {
    SubjectId.MATH -> Icons.Rounded.Calculate
    SubjectId.PHYSICS -> Icons.Rounded.Bolt
    SubjectId.CHEMISTRY -> Icons.Rounded.Science
    SubjectId.BIOLOGY -> Icons.Rounded.Biotech
    SubjectId.LANGUAGE -> Icons.Rounded.AutoStories
    SubjectId.HISTORY -> Icons.Rounded.HistoryEdu
    SubjectId.GEOGRAPHY -> Icons.Rounded.Public
}
