package com.example.myjournal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.ui.theme.*

/**
 * Data class representing color palette and details for a selectable app theme.
 */
data class ThemeItemInfo(
    val mode: AppThemeMode,
    val name: String,
    val bg: Color,
    val surface: Color,
    val primary: Color,
    val accent: Color,
    val text: Color
)

/**
 * List of available themes supported by MyJournal.
 */
val availableThemesList = listOf(
    ThemeItemInfo(AppThemeMode.LIGHT, "Light", LightBg, LightSurfaceColor, LightPrimaryColor, LightAccentColor, LightTextColor),
    ThemeItemInfo(AppThemeMode.BLACK, "Black", BlackBg, BlackSurfaceColor, BlackPrimaryColor, BlackAccentColor, BlackTextColor),
    ThemeItemInfo(AppThemeMode.FOREST, "Forest", ForestBg, ForestSurfaceColor, ForestPrimaryColor, ForestAccentColor, ForestTextColor),
    ThemeItemInfo(AppThemeMode.OCEAN, "Ocean", OceanBg, OceanSurfaceColor, OceanPrimaryColor, OceanAccentColor, OceanTextColor),
    ThemeItemInfo(AppThemeMode.LAVENDER, "Lavender", LavenderBg, LavenderSurfaceColor, LavenderPrimaryColor, LavenderAccentColor, LavenderTextColor),
    ThemeItemInfo(AppThemeMode.ROSE, "Rose", RoseBg, RoseSurfaceColor, RosePrimaryColor, RoseAccentColor, RoseTextColor),
    ThemeItemInfo(AppThemeMode.SAND, "Sand", SandBg, SandSurfaceColor, SandPrimaryColor, SandAccentColor, SandTextColor),
)

/**
 * ThemesScreen allows users to choose from 7 distinct color themes with live color palette previews
 * and instant theme switching persistence.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemesScreen(
    currentTheme: AppThemeMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Themes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    navigationIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingVals ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Choose an appearance for your journal.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(1),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(availableThemesList) { themeInfo ->
                    val isSelected = currentTheme == themeInfo.mode
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = themeInfo.surface
                        ),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onThemeSelected(themeInfo.mode) }
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) themeInfo.primary else themeInfo.primary.copy(alpha = 0.3f),
                                shape = MaterialTheme.shapes.large
                            )
                            .semantics {
                                contentDescription = "${themeInfo.name} theme, ${if (isSelected) "selected" else "unselected"}"
                            }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = themeInfo.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = themeInfo.text
                                )
                                // Color Palette Preview
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    listOf(themeInfo.bg, themeInfo.surface, themeInfo.primary, themeInfo.accent, themeInfo.text).forEach { color ->
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(color)
                                                .border(1.dp, themeInfo.text.copy(alpha = 0.2f), CircleShape)
                                        )
                                    }
                                }
                            }

                            if (isSelected) {
                                Surface(
                                    shape = CircleShape,
                                    color = themeInfo.primary,
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = themeInfo.bg,
                                            modifier = Modifier.size(18.dp)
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
}
