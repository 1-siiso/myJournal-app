package com.example.myjournal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.ui.components.BottomNavigationBar
import com.example.myjournal.ui.navigation.Screen
import com.example.myjournal.ui.screens.*
import com.example.myjournal.ui.screens.home.HomeScreen
import com.example.myjournal.ui.screens.home.HomeViewModel
import com.example.myjournal.ui.screens.insights.InsightsScreen
import com.example.myjournal.ui.screens.insights.InsightsViewModel
import com.example.myjournal.ui.theme.MyJournalTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val homeViewModel: HomeViewModel = hiltViewModel()
            val homeUiState by homeViewModel.uiState.collectAsState()
            val profile = homeUiState.userProfile

            MyJournalTheme(themeMode = profile.themeMode) {
                var isUnlocked by remember { mutableStateOf(false) }

                when {
                    !profile.isSetupCompleted -> {
                        val setupViewModel: FirstLaunchSetupViewModel = hiltViewModel()
                        FirstLaunchSetupScreen(
                            onCompleteSetup = { username, pin, pinLength, profilePictureUri ->
                                setupViewModel.completeSetup(username, pin, pinLength, profilePictureUri) {
                                    isUnlocked = true
                                }
                            }
                        )
                    }
                    profile.isJournalLocked && !isUnlocked -> {
                        PinUnlockScreen(
                            correctPin = profile.pinCode,
                            pinLength = profile.pinLength,
                            onUnlockSuccess = {
                                isUnlocked = true
                            }
                        )
                    }
                    else -> {
                        val navController = rememberNavController()
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentRoute = navBackStackEntry?.destination?.route

                        val showBottomNav = currentRoute in Screen.bottomNavItems.map { it.route }

                        Scaffold(
                            bottomBar = {
                                if (showBottomNav) {
                                    BottomNavigationBar(
                                        currentRoute = currentRoute,
                                        onItemClick = { screen ->
                                            navController.navigate(screen.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        ) { paddingVals ->
                            NavHost(
                                navController = navController,
                                startDestination = Screen.Home.route,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(paddingVals)
                            ) {
                                composable(Screen.Home.route) {
                                    HomeScreen(
                                        uiState = homeUiState,
                                        onNewEntryClick = {
                                            navController.navigate(Screen.Editor.createRoute())
                                        },
                                        onEntryClick = { entryId ->
                                            navController.navigate(Screen.Editor.createRoute(entryId))
                                        },
                                        onDeleteEntry = { entry ->
                                            homeViewModel.deleteEntry(entry)
                                        },
                                        onToggleFavorite = { entry ->
                                            homeViewModel.toggleFavorite(entry)
                                        },
                                        onToggleLock = {
                                            homeViewModel.toggleJournalLock()
                                        },
                                        onArchiveClick = {
                                            navController.navigate(Screen.History.route)
                                        }
                                    )
                                }
                                composable(Screen.Calendar.route) {
                                    val calendarViewModel: com.example.myjournal.ui.screens.calendar.CalendarViewModel = hiltViewModel()
                                    val calendarUiState by calendarViewModel.uiState.collectAsState()

                                    CalendarScreen(
                                        uiState = calendarUiState,
                                        onPrevMonth = { calendarViewModel.prevMonth() },
                                        onNextMonth = { calendarViewModel.nextMonth() },
                                        onDayClick = { day -> calendarViewModel.selectDay(day) },
                                        onEntryClick = { entryId ->
                                            navController.navigate(Screen.Editor.createRoute(entryId))
                                        },
                                        onDeleteEntry = { entry -> calendarViewModel.deleteEntry(entry) },
                                        onToggleFavorite = { entry -> calendarViewModel.toggleFavorite(entry) }
                                    )
                                }
                                composable(Screen.History.route) {
                                    val historyViewModel: com.example.myjournal.ui.screens.history.HistoryViewModel = hiltViewModel()
                                    val historyUiState by historyViewModel.uiState.collectAsState()

                                    HistoryScreen(
                                        uiState = historyUiState,
                                        onSearchChange = { q -> historyViewModel.setSearchQuery(q) },
                                        onSortChange = { s -> historyViewModel.setSortOrder(s) },
                                        onMoodSelect = { m -> historyViewModel.setSelectedMood(m) },
                                        onFavoritesToggle = { historyViewModel.toggleFavoritesOnly() },
                                        onEntryClick = { entryId ->
                                            navController.navigate(Screen.Editor.createRoute(entryId))
                                        },
                                        onDeleteEntry = { entry -> historyViewModel.deleteEntry(entry) },
                                        onToggleFavorite = { entry -> historyViewModel.toggleFavorite(entry) }
                                    )
                                }
                                composable(Screen.Insights.route) {
                                    val viewModel: InsightsViewModel = hiltViewModel()
                                    val uiState by viewModel.uiState.collectAsState()
                                    InsightsScreen(
                                        uiState = uiState,
                                        onPeriodSelected = { period -> viewModel.setPeriod(period) },
                                        onNavigateToEditor = {
                                            navController.navigate(Screen.Editor.createRoute())
                                        },
                                        onPrevMonth = { viewModel.prevMonth() },
                                        onNextMonth = { viewModel.nextMonth() },
                                        onEntryClick = { entryId ->
                                            navController.navigate(Screen.Editor.createRoute(entryId))
                                        }
                                    )
                                }
                                composable(Screen.Settings.route) {
                                    val settingsViewModel: com.example.myjournal.ui.screens.settings.SettingsViewModel = hiltViewModel()
                                    val settingsUiState by settingsViewModel.uiState.collectAsState()

                                    SettingsScreen(
                                        uiState = settingsUiState,
                                        onUpdateUsername = { name -> settingsViewModel.updateUsername(name) },
                                        onUpdateProfilePicture = { uri -> settingsViewModel.updateProfilePicture(uri) },
                                        onToggleLock = { locked -> settingsViewModel.setJournalLocked(locked) },
                                        onToggleBiometric = { enabled -> settingsViewModel.setBiometric(enabled) },
                                        onNavigateToThemes = { navController.navigate(Screen.Themes.route) },
                                        onExportJsonToUri = { uri, cb -> settingsViewModel.exportJsonBackup(uri, cb) },
                                        onExportTextToUri = { uri, cb -> settingsViewModel.exportTextBackup(uri, cb) },
                                        onImportJsonFromUri = { uri, cb -> settingsViewModel.importJsonBackup(uri, cb) },
                                        onDeleteAllData = { settingsViewModel.deleteAllData() }
                                    )
                                }
                                composable(Screen.Themes.route) {
                                    val settingsViewModel: com.example.myjournal.ui.screens.settings.SettingsViewModel = hiltViewModel()
                                    val settingsUiState by settingsViewModel.uiState.collectAsState()

                                    ThemesScreen(
                                        currentTheme = settingsUiState.userProfile.themeMode,
                                        onThemeSelected = { mode -> settingsViewModel.setThemeMode(mode) },
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                                composable(Screen.Editor.route) { backStackEntry ->
                                    val entryId = backStackEntry.arguments?.getString("entryId")?.toLongOrNull() ?: -1L
                                    val editorViewModel: JournalEditorViewModel = hiltViewModel()

                                    LaunchedEffect(entryId) {
                                        editorViewModel.loadEntry(entryId)
                                    }

                                    val currentEntry by editorViewModel.currentEntry.collectAsState()

                                    JournalEditorScreen(
                                        entry = currentEntry,
                                        onSave = { title, content, mood, isFavorite, mediaAttachments ->
                                            editorViewModel.saveEntry(title, content, mood, isFavorite, mediaAttachments) {
                                                navController.popBackStack()
                                            }
                                        },
                                        onBack = { navController.popBackStack() },
                                        onToggleFavoriteDirect = { fav ->
                                            editorViewModel.toggleFavorite(fav)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
