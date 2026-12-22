package com.example.myjournal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.myjournal.ui.components.BottomNavigationBar
import com.example.myjournal.ui.navigation.Screen
import com.example.myjournal.ui.screens.*
import com.example.myjournal.ui.screens.home.HomeScreen
import com.example.myjournal.ui.screens.insights.InsightsScreen
import com.example.myjournal.ui.screens.insights.InsightsViewModel
import com.example.myjournal.ui.theme.MyJournalTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyJournalTheme {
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
                            // Collect entries from local DB via Home/Insights VM or shared ViewModel
                            val insightsViewModel: InsightsViewModel = hiltViewModel()
                            val insightsUiState by insightsViewModel.uiState.collectAsState()
                            // For home, we can list dummy or real entries from insightsUiState or create a simple shared VM
                            // Let's pass empty list or query entries
                            HomeScreen(
                                entries = emptyList(), // Will be wired to entries flow
                                onNewEntryClick = {
                                    navController.navigate(Screen.Editor.createRoute())
                                },
                                onEntryClick = { entryId ->
                                    navController.navigate(Screen.Editor.createRoute(entryId))
                                }
                            )
                        }
                        composable(Screen.Calendar.route) {
                            CalendarScreen()
                        }
                        composable(Screen.History.route) {
                            HistoryScreen()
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
                            SettingsScreen()
                        }
                        composable(Screen.Editor.route) { backStackEntry ->
                            val entryId = backStackEntry.arguments?.getString("entryId")?.toLongOrNull() ?: -1L
                            JournalEditorScreen(
                                entry = null,
                                onSave = { title, content, mood, isFavorite ->
                                    // Save entry logic
                                    navController.popBackStack()
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
