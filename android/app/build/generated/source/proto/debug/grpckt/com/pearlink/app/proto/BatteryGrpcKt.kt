package com.pearlink.app.proto

import com.pearlink.app.proto.BatteryServiceGrpc.getServiceDescriptor
import io.grpc.CallOptions
import io.grpc.CallOptions.DEFAULT
import io.grpc.Channel
import io.grpc.Metadata
import io.grpc.MethodDescriptor
import io.grpc.ServerServiceDefinition
import io.grpc.ServerServiceDefinition.builder
import io.grpc.ServiceDescriptor
import io.grpc.Status.UNIMPLEMENTED
import io.grpc.StatusException
import io.grpc.kotlin.AbstractCoroutineServerImpl
import io.grpc.kotlin.AbstractCoroutineStub
import io.grpc.kotlin.ClientCalls.serverStreamingRpc
import io.grpc.kotlin.ServerCalls.serverStreamingServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.flow.Flow

/**
 * Holder for Kotlin coroutine-based client and server APIs for pearlink.battery.BatteryService.
 */
public object BatteryServiceGrpcKt {
  public const val SERVICE_NAME: String = BatteryServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val streamBatteryInfoMethod: MethodDescriptor<BatteryStreamRequest, BatteryUpdate>
    @JvmStatic
    get() = BatteryServiceGrpc.getStreamBatteryInfoMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.battery.BatteryService service as suspending
   * coroutines.
   */
  @StubFor(BatteryServiceGrpc::class)
  public class BatteryServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<BatteryServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): BatteryServiceCoroutineStub =
        BatteryServiceCoroutineStub(channel, callOptions)

    /**
     * Returns a [Flow] that, when collected, executes this RPC and emits responses from the
     * server as they arrive.  That flow finishes normally if the server closes its response with
     * [`Status.OK`][io.grpc.Status], and fails by throwing a [StatusException] otherwise.  If
     * collecting the flow downstream fails exceptionally (including via cancellation), the RPC
     * is cancelled with that exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return A flow that, when collected, emits the responses from the server.
     */
    public fun streamBatteryInfo(request: BatteryStreamRequest, headers: Metadata = Metadata()):
        Flow<BatteryUpdate> = serverStreamingRpc(
      channel,
      BatteryServiceGrpc.getStreamBatteryInfoMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.battery.BatteryService service based on Kotlin
   * coroutines.
   */
  public abstract class BatteryServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns a [Flow] of responses to an RPC for
     * pearlink.battery.BatteryService.StreamBatteryInfo.
     *
     * If creating or collecting the returned flow fails with a [StatusException], the RPC
     * will fail with the corresponding [io.grpc.Status].  If it fails with a
     * [java.util.concurrent.CancellationException], the RPC will fail with status
     * `Status.CANCELLED`.  If creating
     * or collecting the returned flow fails for any other reason, the RPC will fail with
     * `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open fun streamBatteryInfo(request: BatteryStreamRequest): Flow<BatteryUpdate> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.battery.BatteryService.StreamBatteryInfo is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = BatteryServiceGrpc.getStreamBatteryInfoMethod(),
      implementation = ::streamBatteryInfo
    )).build()
  }
}
