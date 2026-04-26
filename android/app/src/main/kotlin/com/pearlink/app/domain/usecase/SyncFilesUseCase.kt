package com.pearlink.app.domain.usecase

import com.pearlink.app.data.repository.FileRepository
import com.pearlink.app.data.repository.FileEntry
import javax.inject.Inject

class SyncFilesUseCase @Inject constructor(
    private val fileRepository: FileRepository
) {
    suspend fun listFiles(path: String): List<FileEntry> = fileRepository.listDirectory(path)
}
