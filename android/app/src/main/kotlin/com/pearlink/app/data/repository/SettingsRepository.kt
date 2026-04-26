package com.pearlink.app.data.repository

import com.pearlink.app.data.local.PearLinkDataStore
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(private val dataStore: PearLinkDataStore) {
    val isPaired: Flow<Boolean> = dataStore.isPaired
    val deviceName: Flow<String> = dataStore.deviceName
    val onboardingCompleted: Flow<Boolean> = dataStore.onboardingCompleted
    val notificationsEnabled: Flow<Boolean> = dataStore.notificationsEnabled
    val callsEnabled: Flow<Boolean> = dataStore.callsEnabled
    val clipboardEnabled: Flow<Boolean> = dataStore.clipboardEnabled
    val mirroringEnabled: Flow<Boolean> = dataStore.mirroringEnabled
    val filesEnabled: Flow<Boolean> = dataStore.filesEnabled
    val batteryEnabled: Flow<Boolean> = dataStore.batteryEnabled

    suspend fun setOnboardingCompleted() = dataStore.setOnboardingCompleted()
    suspend fun clearAll() = dataStore.clearAll()
}
