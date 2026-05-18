package com.example.nexplay.domain.repository

import com.example.nexplay.domain.model.MediaItemModel
import kotlinx.coroutines.flow.Flow

interface MediaRepository {
    fun observeLibrary(): Flow<List<MediaItemModel>>
}
