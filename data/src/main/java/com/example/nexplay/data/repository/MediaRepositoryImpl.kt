package com.example.nexplay.data.repository

import com.example.nexplay.domain.model.MediaItemModel
import com.example.nexplay.domain.repository.MediaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class MediaRepositoryImpl @Inject constructor() : MediaRepository {
    override fun observeLibrary(): Flow<List<MediaItemModel>> = flowOf(
        listOf(
            MediaItemModel("1", "Sintel 4K", "https://example.com/sintel.m3u8", true),
            MediaItemModel("2", "Deep Focus", "file:///storage/emulated/0/Music/deep_focus.mp3", false)
        )
    )
}
