package com.example.myjournal.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.ui.components.*
import com.example.myjournal.ui.screens.settings.SettingsUiState

@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    onUpdateUsername: (String) -> Unit,
    onUpdateProfilePicture: (String?) -> Unit = {},
    onToggleLock: (Boolean) -> Unit,
    onToggleBiometric: (Boolean) -> Unit,
    onThemeSelected: (com.example.myjournal.domain.model.AppThemeMode) -> Unit,
    onExportJsonToUri: (Uri, (Boolean, String) -> Unit) -> Unit = { _, cb -> cb(false, "Unavailable") },
    onExportTextToUri: (Uri, (Boolean, String) -> Unit) -> Unit = { _, cb -> cb(false, "Unavailable") },
    onImportJsonFromUri: (Uri, (Boolean, String) -> Unit) -> Unit = { _, cb -> cb(false, "Unavailable") },
    onDeleteAllData: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingVals ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.displayLarge
                )
            }

            item {
                ProfileSection(
                    userProfile = uiState.userProfile,
                    onUpdateUsername = onUpdateUsername,
                    onUpdateProfilePicture = onUpdateProfilePicture
                )
            }

            item {
                SecuritySection(
                    userProfile = uiState.userProfile,
                    onToggleLock = onToggleLock,
                    onToggleBiometric = onToggleBiometric
                )
            }

            item {
                AppearanceSection(
                    userProfile = uiState.userProfile,
                    onThemeSelected = onThemeSelected
                )
            }

            item {
                DataManagementSection(
                    onExportJsonToUri = onExportJsonToUri,
                    onExportTextToUri = onExportTextToUri,
                    onImportJsonFromUri = onImportJsonFromUri,
                    onDeleteAllData = onDeleteAllData
                )
            }

            item {
                AboutSection(
                    appVersion = uiState.appVersion
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
