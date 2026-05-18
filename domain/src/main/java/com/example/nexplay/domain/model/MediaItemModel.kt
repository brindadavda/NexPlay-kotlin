package com.example.nexplay.domain.model

data class MediaItemModel(
    val id: String,
    val title: String,
    val uri: String,
    val isVideo: Boolean,
    val lastPositionMs: Long = 0L,
    val isFavorite: Boolean = false
)
