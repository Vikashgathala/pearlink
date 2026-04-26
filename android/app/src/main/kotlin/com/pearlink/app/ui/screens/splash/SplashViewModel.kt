package com.pearlink.app.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pearlink.app.data.local.PearLinkDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class SplashDestination { PERMISSIONS, HOME }

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataStore: PearLinkDataStore
) : ViewModel() {
    private val _destination = MutableStateFlow<SplashDestination?>(null)
    val destination: StateFlow<SplashDestination?> = _destination

    init {
        viewModelScope.launch {
            delay(2500) // Let splash animation play
            val paired = dataStore.isPaired.first()
            _destination.value = if (paired) SplashDestination.HOME else SplashDestination.PERMISSIONS
        }
    }
}
