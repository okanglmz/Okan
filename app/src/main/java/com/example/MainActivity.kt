package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.data.local.AppDatabase
import com.example.data.local.repository.RoomVocabRepository
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.data.model.ActivityType
import com.example.data.model.EnglishUnit
import com.example.data.repository.CurriculumRepository
import com.example.data.repository.UserProgressManager
import com.example.ui.screens.ActivitySelectorScreen
import com.example.data.cefr.CefrLevelCode
import com.example.data.cefr.CefrModuleType
import com.example.ui.screens.CefrLevelSelectScreen
import com.example.ui.screens.CefrModuleSelectScreen
import com.example.ui.screens.CefrTopicListScreen
import com.example.ui.screens.FillBlanksScreen
import com.example.ui.screens.Grade8TestsScreen
import com.example.ui.screens.GradeSelectScreen
import com.example.ui.screens.InlineChooserScreen
import com.example.ui.screens.MatchPairsScreen
import com.example.ui.screens.MatchDefinitionsScreen
import com.example.ui.screens.OddOneOutScreen
import com.example.ui.screens.PictureWordMatchScreen
import com.example.ui.screens.ProfileBadgesScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.UnitListScreen
import com.example.ui.screens.VocabQuizScreen
import com.example.ui.theme.MyApplicationTheme

enum class ScreenState {
    SPLASH,
    GRADE_SELECT,
    UNIT_SELECT,
    ACTIVITY_SELECT,
    GAME_VOCAB_QUIZ,
    GAME_MATCH_PAIRS,
    GAME_MATCH_DEFINITIONS,
    GAME_PICTURE_WORD,
    GAME_ODD_ONE_OUT,
    GAME_INLINE_CHOOSER,
    GAME_FILL_BLANKS,
    GAME_TESTS,
    PROFILE_BADGES,
    CEFR_LEVEL_SELECT,
    CEFR_MODULE_SELECT,
    CEFR_TOPIC_LIST
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        enableEdgeToEdge()

        val progressManager = UserProgressManager(this)

        setContent {
            val isDarkMode by progressManager.isDarkMode.collectAsState()
            MyApplicationTheme(darkTheme = isDarkMode) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets.statusBars
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = if (innerPadding.calculateTopPadding() > 38.dp) innerPadding.calculateTopPadding() else 38.dp)
                    ) {
                        EnglishQuestApp(progressManager = progressManager)
                    }
                }
            }
        }
    }
}

@Composable
fun EnglishQuestApp(progressManager: UserProgressManager) {
    val context = LocalContext.current
    val roomVocabRepository = remember {
        val db = AppDatabase.getInstance(context)
        RoomVocabRepository(db)
    }

    LaunchedEffect(Unit) {
        roomVocabRepository.seedDatabaseIfEmpty()
    }

    val stats by progressManager.stats.collectAsState()

    var currentScreen by remember { mutableStateOf(ScreenState.SPLASH) }
    var selectedGradeId by remember { mutableIntStateOf(2) } // default 2nd grade
    var selectedBook by remember { mutableIntStateOf(1) }
    var selectedUnit by remember {
        mutableStateOf<EnglishUnit>(
            CurriculumRepository.getUnit(2, 1, 1) ?: CurriculumRepository.getUnitsForGrade(2, 1).first()
        )
    }
    var selectedCefrLevel by remember { mutableStateOf(CefrLevelCode.A1) }
    var selectedCefrModule by remember { mutableStateOf(CefrModuleType.VOCABULARY) }
    var isFromCefr by remember { mutableStateOf(false) }

    // Previous screen tracking for BackHandler
    var previousScreenBeforeBadges by remember { mutableStateOf(ScreenState.GRADE_SELECT) }

    when (currentScreen) {
        ScreenState.SPLASH -> {
            SplashScreen(
                onStartClick = {
                    currentScreen = ScreenState.GRADE_SELECT
                }
            )
        }

        ScreenState.GRADE_SELECT -> {
            BackHandler {
                currentScreen = ScreenState.SPLASH
            }
            GradeSelectScreen(
                stats = stats,
                onGradeSelected = { gradeId, book ->
                    isFromCefr = false
                    selectedGradeId = gradeId
                    selectedBook = book
                    selectedUnit = CurriculumRepository.getUnitsForGrade(gradeId, book).firstOrNull()
                        ?: CurriculumRepository.getUnit(2, 1, 1)!!
                    currentScreen = ScreenState.UNIT_SELECT
                },
                onCefrLevelSelected = { levelCode ->
                    selectedCefrLevel = levelCode
                    currentScreen = ScreenState.CEFR_MODULE_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.GRADE_SELECT
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.UNIT_SELECT -> {
            BackHandler {
                currentScreen = ScreenState.GRADE_SELECT
            }
            UnitListScreen(
                gradeId = selectedGradeId,
                initialBook = selectedBook,
                stats = stats,
                onUnitSelected = { unit ->
                    selectedUnit = unit
                    val isDirectExamUnit = unit.id == "g12_tests_unit" || unit.id.contains("yks_past") || unit.id.contains("cikmis") || unit.grade == 110 || unit.id.startsWith("lvl10_")
                    if (isDirectExamUnit) {
                        currentScreen = ScreenState.GAME_TESTS
                    } else {
                        currentScreen = ScreenState.ACTIVITY_SELECT
                    }
                },
                onBackClick = {
                    currentScreen = ScreenState.GRADE_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.UNIT_SELECT
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.ACTIVITY_SELECT -> {
            BackHandler {
                currentScreen = if (isFromCefr) ScreenState.CEFR_TOPIC_LIST else ScreenState.UNIT_SELECT
            }
            ActivitySelectorScreen(
                unit = selectedUnit,
                stats = stats,
                onActivitySelected = { activityType ->
                    if (selectedUnit.words.isEmpty() && selectedUnit.grade in 9..12) {
                        val sampleWords = com.example.data.highschool.HighSchoolCurriculumRepository.getSampleWordsForTheme(
                            selectedUnit.grade,
                            selectedUnit.unitNumber
                        )
                        selectedUnit = selectedUnit.copy(words = sampleWords)
                    }
                    currentScreen = when (activityType) {
                        ActivityType.VOCAB_QUIZ -> ScreenState.GAME_VOCAB_QUIZ
                        ActivityType.MATCH_PAIRS -> ScreenState.GAME_MATCH_PAIRS
                        ActivityType.MATCH_DEFINITIONS -> ScreenState.GAME_MATCH_DEFINITIONS
                        ActivityType.PICTURE_WORD -> ScreenState.GAME_PICTURE_WORD
                        ActivityType.ODD_ONE_OUT -> ScreenState.GAME_ODD_ONE_OUT
                        ActivityType.INLINE_CHOOSER -> ScreenState.GAME_INLINE_CHOOSER
                        ActivityType.FILL_BLANKS -> ScreenState.GAME_FILL_BLANKS
                        ActivityType.TESTS -> ScreenState.GAME_TESTS
                    }
                },
                onBackClick = {
                    currentScreen = if (isFromCefr) ScreenState.CEFR_TOPIC_LIST else ScreenState.UNIT_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.ACTIVITY_SELECT
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_VOCAB_QUIZ -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            VocabQuizScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.VOCAB_QUIZ, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_MATCH_PAIRS -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            MatchPairsScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.MATCH_PAIRS, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_MATCH_DEFINITIONS -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            MatchDefinitionsScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.MATCH_DEFINITIONS, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_PICTURE_WORD -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            PictureWordMatchScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.PICTURE_WORD, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_ODD_ONE_OUT -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            OddOneOutScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.ODD_ONE_OUT, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_INLINE_CHOOSER -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            InlineChooserScreen(
                unit = selectedUnit,
                stats = stats,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.INLINE_CHOOSER, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_FILL_BLANKS -> {
            BackHandler {
                currentScreen = ScreenState.ACTIVITY_SELECT
            }
            FillBlanksScreen(
                unit = selectedUnit,
                stats = stats,
                progressManager = progressManager,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.FILL_BLANKS, stars)
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.GAME_TESTS -> {
            val isDirectTestGrade = selectedUnit.id == "g12_tests_unit" || selectedUnit.id.contains("yks_past") || selectedUnit.id.contains("cikmis") || selectedUnit.grade == 110 || selectedUnit.id.startsWith("lvl10_")
            BackHandler {
                currentScreen = if (isDirectTestGrade) ScreenState.UNIT_SELECT else ScreenState.ACTIVITY_SELECT
            }
            Grade8TestsScreen(
                unit = selectedUnit,
                stats = stats,
                progressManager = progressManager,
                onFinish = { _, stars ->
                    progressManager.completeActivity(selectedUnit.id, ActivityType.TESTS, stars)
                    currentScreen = if (isDirectTestGrade) ScreenState.UNIT_SELECT else ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = if (isDirectTestGrade) ScreenState.UNIT_SELECT else ScreenState.ACTIVITY_SELECT
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.PROFILE_BADGES -> {
            BackHandler {
                currentScreen = previousScreenBeforeBadges
            }
            ProfileBadgesScreen(
                stats = stats,
                badges = progressManager.getAllBadges(),
                onBackClick = {
                    currentScreen = previousScreenBeforeBadges
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.CEFR_LEVEL_SELECT -> {
            BackHandler {
                currentScreen = ScreenState.GRADE_SELECT
            }
            CefrLevelSelectScreen(
                stats = stats,
                onLevelSelected = { levelCode ->
                    selectedCefrLevel = levelCode
                    currentScreen = ScreenState.CEFR_MODULE_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.GRADE_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.CEFR_LEVEL_SELECT
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.CEFR_MODULE_SELECT -> {
            BackHandler {
                currentScreen = ScreenState.GRADE_SELECT
            }
            CefrModuleSelectScreen(
                levelCode = selectedCefrLevel,
                stats = stats,
                onModuleSelected = { moduleType ->
                    selectedCefrModule = moduleType
                    if (moduleType == CefrModuleType.VOCABULARY) {
                        currentScreen = ScreenState.CEFR_TOPIC_LIST
                    }
                },
                onBackClick = {
                    currentScreen = ScreenState.GRADE_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.CEFR_MODULE_SELECT
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }

        ScreenState.CEFR_TOPIC_LIST -> {
            BackHandler {
                currentScreen = ScreenState.CEFR_MODULE_SELECT
            }
            CefrTopicListScreen(
                levelCode = selectedCefrLevel,
                moduleType = selectedCefrModule,
                stats = stats,
                onTopicSelected = { cefrTopic ->
                    selectedUnit = cefrTopic.toEnglishUnit()
                    isFromCefr = true
                    currentScreen = ScreenState.ACTIVITY_SELECT
                },
                onBackClick = {
                    currentScreen = ScreenState.CEFR_MODULE_SELECT
                },
                onBadgesClick = {
                    previousScreenBeforeBadges = ScreenState.CEFR_TOPIC_LIST
                    currentScreen = ScreenState.PROFILE_BADGES
                },
                onToggleTheme = {
                    progressManager.toggleDarkMode()
                }
            )
        }
    }
}
