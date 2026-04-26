package com.pearlink.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.model.ConnectionState
import com.pearlink.app.data.model.ConnectionType
import com.pearlink.app.data.model.Device
import com.pearlink.app.data.remote.ConnectionManager
import com.pearlink.app.data.repository.ConnectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FeatureItem(
    val name: String,
    val icon: String,
    val status: String,
    val color: Long,
    val isEnabled: Boolean = true
)

data class HomeUiState(
    val deviceName: String = "",
    val isConnected: Boolean = false,
    val connectionType: String = "Disconnected",
    val batteryLevel: Int = -1,
    val isCharging: Boolean = false,
    val notificationCount: Int = 0,
    val clipboardSynced: Boolean = false,
    val tlsActive: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val connectionRepository: ConnectionRepository,
    private val connectionManager: ConnectionManager,
    private val dataStore: PearLinkDataStore
) : ViewModel() {
    val connectionState: StateFlow<ConnectionState> = connectionRepository.connectionState

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _features = MutableStateFlow(
        listOf(
            FeatureItem("Files", "📁", "Available", 0xFF4ECDC4, true),
            FeatureItem("Notifications", "🔔", "Active", 0xFFFF6B6B, true),
            FeatureItem("Calls", "📞", "Ready", 0xFF45B7D1, true),
            FeatureItem("Clipboard", "📋", "Synced", 0xFFA78BFA, true),
            FeatureItem("Mirror", "📱", "Available", 0xFFF093FB, true),
            FeatureItem("SSH", "💻", "Connected", 0xFF39FF14, true),
        )
    )
    val features: StateFlow<List<FeatureItem>> = _features

    init {
        // Observe connection state and update UI
        viewModelScope.launch {
            connectionState.collect { state ->
                when (state) {
                    is ConnectionState.Connected -> {
                        val device = state.device
                        _uiState.update {
                            it.copy(
                                deviceName = device.name.ifBlank { "Linux PC" },
                                isConnected = true,
                                connectionType = device.connectionType.displayName,
                                batteryLevel = device.batteryLevel,
                                isCharging = device.isCharging,
                                tlsActive = true
                            )
                        }
                    }
                    is ConnectionState.Connecting -> {
                        _uiState.update { it.copy(connectionType = "Connecting...") }
                    }
                    is ConnectionState.Error -> {
                        _uiState.update {
                            it.copy(isConnected = false, connectionType = "Error")
                        }
                    }
                    else -> {
                        _uiState.update {
                            it.copy(isConnected = false, connectionType = "Disconnected")
                        }
                    }
                }
            }
        }

        // Observe stored data for device name
        viewModelScope.launch {
            dataStore.deviceName.collect { name ->
                if (name.isNotBlank()) {
                    _uiState.update { it.copy(deviceName = name) }
                }
            }
        }

        // Auto-connect on launch if paired
        viewModelScope.launch {
            val isPaired = dataStore.isPaired.first()
            if (isPaired) {
                connectionRepository.connect()
            }
        }
    }

    fun toggleFeature(index: Int) {
        val current = _features.value.toMutableList()
        if (index in current.indices) {
            current[index] = current[index].copy(isEnabled = !current[index].isEnabled)
            _features.value = current
        }
    }
}
