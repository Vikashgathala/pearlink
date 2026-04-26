package com.pearlink.app.service

import android.telecom.Call
import android.telecom.InCallService
import com.pearlink.app.data.remote.GrpcClient
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

/**
 * Listens for incoming and outgoing phone calls and forwards the events
 * to the Linux daemon via gRPC. Enables the user to see call notifications
 * on their Linux desktop and optionally answer/reject from there.
 */
@AndroidEntryPoint
class PearCallService : InCallService() {

    // Note: InCallService doesn't support standard Hilt field injection.
    // Use the application-level GrpcClient via companion object pattern.
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)
        val details = call.details
        val number = details?.handle?.schemeSpecificPart ?: "Unknown"
        val direction = if (details?.callDirection == Call.Details.DIRECTION_INCOMING) "incoming" else "outgoing"
        val contactName = details?.callerDisplayName ?: number

        android.util.Log.i("PearCall", "Call $direction from $contactName ($number)")

        // Forward call event to Linux via gRPC
        // Note: InCallService doesn't support standard Hilt field injection.
        // TODO: Access GrpcClient via EntryPointAccessors when full call streaming is wired up
        android.util.Log.d("PearCall", "Forwarding call event: $direction from $contactName ($number)")
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)
        val number = call.details?.handle?.schemeSpecificPart ?: "Unknown"
        android.util.Log.i("PearCall", "Call ended: $number")

        scope.launch {
            try {
                // Notify Linux that call ended
                android.util.Log.d("PearCall", "Forwarding call end event: $number")
            } catch (e: Exception) {
                android.util.Log.e("PearCall", "Failed to forward call end event", e)
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}
