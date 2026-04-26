package com.pearlink.app.data.remote

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.model.ConnectionState
import com.pearlink.app.data.model.ConnectionType
import com.pearlink.app.data.model.Device
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConnectionManager @Inject constructor(
    private val grpcClient: GrpcClient,
    private val dataStore: PearLinkDataStore,
    @ApplicationContext private val context: Context
) {
    private val _connectionState = MutableStateFlow<ConnectionState>(ConnectionState.Disconnected)
    val connectionState: StateFlow<ConnectionState> = _connectionState.asStateFlow()

    private val _connectionType = MutableStateFlow(ConnectionType.DISCONNECTED)
    val connectionType: StateFlow<ConnectionType> = _connectionType.asStateFlow()

    private var reconnectJob: Job? = null
    private var heartbeatJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    suspend fun connect() {
        _connectionState.value = ConnectionState.Connecting
        try {
            val channel = grpcClient.getChannel()
            val device = Device(
                deviceId = dataStore.deviceId.first(),
                name = dataStore.deviceName.first(),
                grpcHost = dataStore.grpcHost.first(),
                grpcPort = dataStore.grpcPort.first(),
                connectionType = ConnectionType.WIFI
            )
            _connectionState.value = ConnectionState.Connected(device)
            _connectionType.value = ConnectionType.WIFI
            startHeartbeat()
        } catch (e: Exception) {
            _connectionState.value = ConnectionState.Error(e.message ?: "Connection failed")
            scheduleReconnect()
        }
    }

    fun disconnect() {
        reconnectJob?.cancel()
        heartbeatJob?.cancel()
        grpcClient.shutdown()
        _connectionState.value = ConnectionState.Disconnected
        _connectionType.value = ConnectionType.DISCONNECTED
    }

    private fun startHeartbeat() {
        heartbeatJob?.cancel()
        heartbeatJob = scope.launch {
            while (isActive) {
                delay(30_000)
                try {
                    val channel = grpcClient.getChannel()
                    val stub = com.pearlink.app.proto.PairingServiceGrpc.newBlockingStub(channel)

                    // Get REAL battery info from system
                    val batteryInfo = getRealBatteryInfo()

                    val deviceId = dataStore.deviceId.first()
                    val request = com.pearlink.app.proto.HeartbeatRequest.newBuilder()
                        .setDeviceId(deviceId)
                        .setTimestamp(System.currentTimeMillis())
                        .setBattery(batteryInfo)
                        .setConnectionType(_connectionType.value.name.lowercase())
                        .setUptimeMs(android.os.SystemClock.elapsedRealtime())
                        .build()

                    val response = stub.heartbeat(request)
                    if (!response.acknowledged) {
                        _connectionState.value = ConnectionState.Disconnected
                        scheduleReconnect()
                        break
                    }
                } catch (e: Exception) {
                    _connectionState.value = ConnectionState.Disconnected
                    scheduleReconnect()
                    break
                }
            }
        }
    }

    private fun getRealBatteryInfo(): com.pearlink.app.proto.BatteryInfo {
        val batteryStatus: Intent? = try {
            context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        } catch (e: Exception) {
            null
        }

        var level = -1
        var isCharging = false
        var temperature = 0f

        batteryStatus?.let {
            val levelRaw = it.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = it.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            level = if (scale > 0) (levelRaw * 100) / scale else -1

            val status = it.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL

            temperature = it.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f
        }

        return com.pearlink.app.proto.BatteryInfo.newBuilder()
            .setLevel(level)
            .setIsCharging(isCharging)
            .setChargeType(if (isCharging) "ac" else "none")
            .setTemperature(temperature)
            .build()
    }

    private fun scheduleReconnect() {
        reconnectJob?.cancel()
        reconnectJob = scope.launch {
            var delay = 1000L
            val maxDelay = 30_000L

            while (isActive) {
                delay(delay)
                try {
                    connect()
                    if (_connectionState.value is ConnectionState.Connected) {
                        break
                    }
                } catch (e: Exception) {
                    // Continue retrying
                }
                delay = (delay * 2).coerceAtMost(maxDelay)
            }
        }
    }
}
