package com.tiyu.app.domain.model

data class TrainingSession(
    val id: Long,
    val title: String,
    val detail: String,
    val dayLabel: String,
    val durationLabel: String,
    val iconRes: Int,
    val repetitions: Int
)
