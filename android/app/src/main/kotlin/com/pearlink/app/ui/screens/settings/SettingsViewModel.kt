package com.pearlink.app.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pearlink.app.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    val notificationsEnabled = settingsRepository.notificationsEnabled
    val callsEnabled = settingsRepository.callsEnabled
    val clipboardEnabled = settingsRepository.clipboardEnabled
    val mirroringEnabled = settingsRepository.mirroringEnabled
    val filesEnabled = settingsRepository.filesEnabled

    fun unlinkDevice() {
        viewModelScope.launch { settingsRepository.clearAll() }
    }
}
