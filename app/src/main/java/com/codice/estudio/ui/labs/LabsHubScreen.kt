package com.codice.estudio.ui.labs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.theme.subjectAccentColor
import com.codice.estudio.ui.theme.subjectIcon

@Composable
fun LabsHubScreen(
    initialSubject: SubjectId,
    darkTheme: Boolean,
    contentPadding: PaddingValues
) {
    var activeSubject by remember(initialSubject) { mutableStateOf(initialSubject) }
    val accent = subjectAccentColor(activeSubject, darkTheme)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Laboratorios Interactivos", style = MaterialTheme.typography.headlineMedium)
            Text(
                text = "Experimenta en vivo con modelos visuales propios de cada materia, 100% offline.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Selector horizontal de las 7 materias
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SubjectId.entries.forEach { subj ->
                val subjColor = subjectAccentColor(subj, darkTheme)
                FilterChip(
                    selected = activeSubject == subj,
                    onClick = { activeSubject = subj },
                    leadingIcon = {
                        Icon(
                            imageVector = subjectIcon(subj),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    label = { Text(subj.shortName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = subjColor.copy(alpha = 0.16f),
                        selectedLabelColor = subjColor,
                        selectedLeadingIconColor = subjColor
                    )
                )
            }
        }

        // Encabezado del laboratorio activo
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = accent.copy(alpha = 0.1f),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = subjectIcon(activeSubject),
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(activeSubject.labTitle, style = MaterialTheme.typography.titleMedium, color = accent)
                    Text(
                        activeSubject.labSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        when (activeSubject) {
            SubjectId.MATH -> MathGraphLab(darkTheme)
            SubjectId.PHYSICS -> PhysicsProjectileLab(darkTheme)
            SubjectId.CHEMISTRY -> ChemistryPeriodicLab(darkTheme)
            SubjectId.BIOLOGY -> BiologyCellGeneticsLab(darkTheme)
            SubjectId.LANGUAGE -> LanguageLab(darkTheme)
            SubjectId.HISTORY -> HistoryTimelineLab(darkTheme)
            SubjectId.GEOGRAPHY -> GeographyAtlasLab(darkTheme)
        }

        Spacer(Modifier.height(24.dp))
    }
}
