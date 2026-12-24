package com.example.myjournal.ui.navigation

sealed class Screen(val route: String, val title: String, val iconName: String) {
    object Home : Screen("home", "Home", "home")
    object Calendar : Screen("calendar", "Calendar", "calendar_month")
    object History : Screen("history", "History", "history")
    object Insights : Screen("insights", "Insights", "bar_chart")
    object Settings : Screen("settings", "Settings", "settings")
    object Themes : Screen("themes", "Themes", "palette")
    object Editor : Screen("editor?entryId={entryId}", "Editor", "edit") {
        fun createRoute(entryId: Long = -1L) = "editor?entryId=$entryId"
    }

    companion object {
        val bottomNavItems = listOf(Home, Calendar, History, Insights, Settings)
    }
}
