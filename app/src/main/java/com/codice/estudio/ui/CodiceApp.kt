package com.codice.estudio.ui

import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codice.estudio.data.curriculum.CurriculumCatalog
import com.codice.estudio.domain.model.SubjectId
import com.codice.estudio.ui.labs.LabsHubScreen
import com.codice.estudio.ui.screens.ExamAndErrorsScreen
import com.codice.estudio.ui.screens.HomeScreen
import com.codice.estudio.ui.screens.ReviewScreen
import com.codice.estudio.ui.screens.SubjectDetailScreen
import com.codice.estudio.ui.screens.SubjectsLibraryScreen
import com.codice.estudio.ui.screens.UnitStudyScreen
import com.codice.estudio.ui.theme.CodiceTheme

private enum class TopTab(val label: String, val icon: ImageVector) {
    HOME("Hoy", Icons.Rounded.Home),
    SUBJECTS("Materias", Icons.Rounded.MenuBook),
    REVIEW("Repaso", Icons.Rounded.Style),
    LABS("Labs", Icons.Rounded.Science),
    EXAMS("Examen", Icons.Rounded.Quiz)
}

@Composable
fun CodiceApp(viewModel: MainViewModel = viewModel()) {
    val snapshot by viewModel.snapshot.collectAsStateWithLifecycle()
    val dashboard by viewModel.dashboard.collectAsStateWithLifecycle()
    val darkTheme = snapshot.preferences.darkTheme

    var currentTab by remember { mutableStateOf(TopTab.HOME) }
    var activeSubjectDetail by remember { mutableStateOf<SubjectId?>(null) }
    var activeUnitId by remember { mutableStateOf<String?>(null) }
    var activeLabSubject by remember { mutableStateOf(SubjectId.MATH) }
    var examInitialTab by remember { mutableIntStateOf(0) }

    CodiceTheme(darkTheme = darkTheme) {
        val openedUnit = activeUnitId?.let { CurriculumCatalog.unitById(it) }

        when {
            openedUnit != null -> {
                BackHandler { activeUnitId = null }
                UnitStudyScreen(
                    unit = openedUnit,
                    snapshot = snapshot,
                    darkTheme = darkTheme,
                    onBack = { activeUnitId = null },
                    onOpenOtherUnit = { targetId -> activeUnitId = targetId },
                    onOpenLab = { subj ->
                        activeUnitId = null
                        activeSubjectDetail = null
                        activeLabSubject = subj
                        currentTab = TopTab.LABS
                    },
                    onMarkUnitRead = viewModel::markUnitRead,
                    onRecordAttempt = viewModel::recordQuestionAttempt,
                    onSaveFeynman = viewModel::saveFeynman,
                    onReviewFlashcard = viewModel::recordFlashcardReview
                )
            }

            activeSubjectDetail != null -> {
                BackHandler { activeSubjectDetail = null }
                SubjectDetailScreen(
                    subjectId = activeSubjectDetail!!,
                    snapshot = snapshot,
                    darkTheme = darkTheme,
                    onBack = { activeSubjectDetail = null },
                    onOpenUnit = { unitId -> activeUnitId = unitId },
                    onOpenLab = { subj ->
                        activeSubjectDetail = null
                        activeLabSubject = subj
                        currentTab = TopTab.LABS
                    }
                )
            }

            else -> {
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            TopTab.entries.forEach { tab ->
                                NavigationBarItem(
                                    selected = currentTab == tab,
                                    onClick = { currentTab = tab },
                                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                                    label = { Text(tab.label) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    when (currentTab) {
                        TopTab.HOME -> HomeScreen(
                            dashboard = dashboard,
                            darkTheme = darkTheme,
                            contentPadding = innerPadding,
                            onToggleTheme = viewModel::toggleDarkTheme,
                            onOpenUnit = { unitId -> activeUnitId = unitId },
                            onOpenSubject = { subj -> activeSubjectDetail = subj },
                            onOpenReview = { currentTab = TopTab.REVIEW },
                            onOpenExam = {
                                examInitialTab = 0
                                currentTab = TopTab.EXAMS
                            },
                            onOpenErrors = {
                                examInitialTab = 1
                                currentTab = TopTab.EXAMS
                            },
                            onOpenFocusTimer = {
                                examInitialTab = 2
                                currentTab = TopTab.EXAMS
                            }
                        )

                        TopTab.SUBJECTS -> SubjectsLibraryScreen(
                            snapshot = snapshot,
                            darkTheme = darkTheme,
                            contentPadding = innerPadding,
                            onOpenSubject = { subj -> activeSubjectDetail = subj },
                            onOpenLab = { subj ->
                                activeLabSubject = subj
                                currentTab = TopTab.LABS
                            }
                        )

                        TopTab.REVIEW -> ReviewScreen(
                            snapshot = snapshot,
                            darkTheme = darkTheme,
                            contentPadding = innerPadding,
                            onReviewCard = viewModel::recordFlashcardReview,
                            onOpenUnit = { unitId -> activeUnitId = unitId }
                        )

                        TopTab.LABS -> LabsHubScreen(
                            initialSubject = activeLabSubject,
                            darkTheme = darkTheme,
                            contentPadding = innerPadding
                        )

                        TopTab.EXAMS -> ExamAndErrorsScreen(
                            initialTab = examInitialTab,
                            snapshot = snapshot,
                            darkTheme = darkTheme,
                            contentPadding = innerPadding,
                            onRecordAttempt = viewModel::recordQuestionAttempt,
                            onUpdateErrorNote = viewModel::updateErrorNote,
                            onLogStudyMinutes = viewModel::logStudyMinutes,
                            onOpenUnit = { unitId -> activeUnitId = unitId }
                        )
                    }
                }
            }
        }
    }
}
