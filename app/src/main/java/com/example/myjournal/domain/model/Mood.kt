package com.example.myjournal.domain.model

enum class Mood(
    val title: String,
    val iconName: String,
    val colorHex: String
) {
    CALM("Calm", "spa", "#245B45"),
    GRATEFUL("Grateful", "volunteer_activism", "#D6B56D"),
    HAPPY("Happy", "sentiment_satisfied", "#A9BFA9"),
    EXCITED("Excited", "celebration", "#A9BFA9"),
    TIRED("Tired", "bedtime", "#A9BFA9"),
    ANXIOUS("Anxious", "air", "#A9BFA9"),
    SAD("Sad", "sentiment_dissatisfied", "#A9BFA9"),
    ANGRY("Angry", "mood_bad", "#E5E1D5");

    companion object {
        fun fromTitle(title: String): Mood {
            return entries.find { it.title.equals(title, ignoreCase = true) } ?: CALM
        }
    }
}
