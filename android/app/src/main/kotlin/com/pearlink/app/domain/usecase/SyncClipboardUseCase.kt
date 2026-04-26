package com.pearlink.app.domain.usecase

import com.pearlink.app.data.repository.ClipboardRepository
import javax.inject.Inject

class SyncClipboardUseCase @Inject constructor(
    private val clipboardRepository: ClipboardRepository
) {
    fun getClipboard(): String = clipboardRepository.getCurrentClipboard()
    fun setClipboard(text: String) = clipboardRepository.setClipboard(text)
}
