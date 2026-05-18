package com.example.nexplay.domain.usecase

import com.example.nexplay.domain.repository.MediaRepository
import javax.inject.Inject

class GetLibraryUseCase @Inject constructor(
    private val repository: MediaRepository
) {
    operator fun invoke() = repository.observeLibrary()
}
