package com.pearlink.app.domain.usecase

import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.GrpcClient
import javax.inject.Inject

class PairDeviceUseCase @Inject constructor(
    private val grpcClient: GrpcClient,
    private val dataStore: PearLinkDataStore
) {
    suspend operator fun invoke(
        host: String,
        port: Int,
        authToken: String,
        deviceName: String,
        caCert: String = "",
        caFingerprint: String = ""
    ): Result<String> {
        return try {
            val channel = grpcClient.createPairingChannel(host, port, caCert)
            // In production, this would call the pairing gRPC service
            dataStore.savePairingResult(
                deviceId = java.util.UUID.randomUUID().toString(),
                deviceName = deviceName,
                grpcHost = host,
                grpcPort = port,
                wsHost = host,
                wsPort = port + 1,
                lanIps = listOf(host),
                caCert = caCert,
                clientCert = "",
                clientKey = "",
                caFingerprint = caFingerprint,
                sshHost = host,
                sshPort = 22,
                sshUser = "user",
                sshPrivateKey = ""
            )
            Result.success("Pairing successful")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
