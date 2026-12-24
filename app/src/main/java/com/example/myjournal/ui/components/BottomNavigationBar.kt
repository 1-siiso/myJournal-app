package com.example.myjournal.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.myjournal.ui.navigation.Screen

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onItemClick: (Screen) -> Unit
) {
    val items = Screen.bottomNavItems

    Surface(
        tonalElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { screen ->
                val selected = currentRoute == screen.route
                val accent = getColorForScreen(screen)
                val iconTint = if (selected) accent else accent.copy(alpha = 0.65f)
                val labelColor = if (selected) accent else MaterialTheme.colorScheme.onSurfaceVariant
                val containerColor = if (selected) accent.copy(alpha = 0.16f) else Color.Transparent

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onItemClick(screen) }
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        color = containerColor,
                        shape = MaterialTheme.shapes.extraLarge,
                        modifier = Modifier.size(width = 48.dp, height = 30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = getIconForScreen(screen),
                                contentDescription = screen.title,
                                tint = iconTint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = screen.title,
                        style = MaterialTheme.typography.labelSmall,
                        color = labelColor
                    )
                }
            }
        }
    }
}

private fun getIconForScreen(screen: Screen): ImageVector {
    return when (screen) {
        Screen.Home -> Icons.Default.Home
        Screen.Calendar -> Icons.Default.CalendarMonth
        Screen.History -> Icons.Default.History
        Screen.Insights -> Icons.Default.BarChart
        Screen.Settings -> Icons.Default.Settings
        else -> Icons.Default.Home
    }
}

private fun getColorForScreen(screen: Screen): Color {
    return when (screen) {
        Screen.Home -> Color(0xFF2E9E6B)
        Screen.Calendar -> Color(0xFF4A78B8)
        Screen.History -> Color(0xFFD9822B)
        Screen.Insights -> Color(0xFF7B6BA8)
        Screen.Settings -> Color(0xFF5D7A6E)
        else -> Color(0xFF245B45)
    }
}
