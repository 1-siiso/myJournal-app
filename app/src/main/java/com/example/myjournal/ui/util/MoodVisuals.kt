package com.example.myjournal.ui.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.MoodBad
import androidx.compose.material.icons.filled.SentimentDissatisfied
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.myjournal.domain.model.Mood

fun Mood.icon(): ImageVector = when (this) {
    Mood.HAPPY -> Icons.Default.SentimentSatisfied
    Mood.CALM -> Icons.Default.Spa
    Mood.SAD -> Icons.Default.SentimentDissatisfied
    Mood.ANGRY -> Icons.Default.MoodBad
    Mood.ANXIOUS -> Icons.Default.Air
    Mood.EXCITED -> Icons.Default.Celebration
    Mood.GRATEFUL -> Icons.Default.VolunteerActivism
    Mood.TIRED -> Icons.Default.Bedtime
}

fun Mood.accentColor(): Color = when (this) {
    Mood.HAPPY -> Color(0xFF2E9E6B)
    Mood.CALM -> Color(0xFF245B45)
    Mood.SAD -> Color(0xFF4A78B8)
    Mood.ANGRY -> Color(0xFFD04A3F)
    Mood.ANXIOUS -> Color(0xFFD9822B)
    Mood.EXCITED -> Color(0xFFD9A21B)
    Mood.GRATEFUL -> Color(0xFFB8872B)
    Mood.TIRED -> Color(0xFF7B6BA8)
}
