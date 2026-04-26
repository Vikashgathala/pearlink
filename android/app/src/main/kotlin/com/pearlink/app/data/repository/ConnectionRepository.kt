package com.pearlink.app.data.repository

import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.model.ConnectionState
import com.pearlink.app.data.model.ConnectionType
import com.pearlink.app.data.remote.ConnectionManager
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConnectionRepository @Inject constructor(
    private val connectionManager: ConnectionManager,
    private val dataStore: PearLinkDataStore
) {
    val connectionState: StateFlow<ConnectionState> = connectionManager.connectionState
    val connectionType: StateFlow<ConnectionType> = connectionManager.connectionType

    suspend fun connect() = connectionManager.connect()
    fun disconnect() = connectionManager.disconnect()
}
