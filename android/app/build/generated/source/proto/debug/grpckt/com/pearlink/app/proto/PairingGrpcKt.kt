package com.pearlink.app.proto

import com.pearlink.app.proto.PairingServiceGrpc.getServiceDescriptor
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
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic

/**
 * Holder for Kotlin coroutine-based client and server APIs for pearlink.pairing.PairingService.
 */
public object PairingServiceGrpcKt {
  public const val SERVICE_NAME: String = PairingServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val initiatePairingMethod: MethodDescriptor<PairingRequest, PairingChallenge>
    @JvmStatic
    get() = PairingServiceGrpc.getInitiatePairingMethod()

  public val completePairingMethod: MethodDescriptor<PairingChallengeResponse, PairingResult>
    @JvmStatic
    get() = PairingServiceGrpc.getCompletePairingMethod()

  public val registerDeviceMethod: MethodDescriptor<RegisterDeviceRequest, PairingResult>
    @JvmStatic
    get() = PairingServiceGrpc.getRegisterDeviceMethod()

  public val heartbeatMethod: MethodDescriptor<HeartbeatRequest, HeartbeatResponse>
    @JvmStatic
    get() = PairingServiceGrpc.getHeartbeatMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.pairing.PairingService service as suspending
   * coroutines.
   */
  @StubFor(PairingServiceGrpc::class)
  public class PairingServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<PairingServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): PairingServiceCoroutineStub =
        PairingServiceCoroutineStub(channel, callOptions)

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun initiatePairing(request: PairingRequest, headers: Metadata = Metadata()):
        PairingChallenge = unaryRpc(
      channel,
      PairingServiceGrpc.getInitiatePairingMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun completePairing(request: PairingChallengeResponse, headers: Metadata =
        Metadata()): PairingResult = unaryRpc(
      channel,
      PairingServiceGrpc.getCompletePairingMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun registerDevice(request: RegisterDeviceRequest, headers: Metadata =
        Metadata()): PairingResult = unaryRpc(
      channel,
      PairingServiceGrpc.getRegisterDeviceMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun heartbeat(request: HeartbeatRequest, headers: Metadata = Metadata()):
        HeartbeatResponse = unaryRpc(
      channel,
      PairingServiceGrpc.getHeartbeatMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.pairing.PairingService service based on Kotlin
   * coroutines.
   */
  public abstract class PairingServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for pearlink.pairing.PairingService.InitiatePairing.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun initiatePairing(request: PairingRequest): PairingChallenge = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.pairing.PairingService.InitiatePairing is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.pairing.PairingService.CompletePairing.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun completePairing(request: PairingChallengeResponse): PairingResult =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.pairing.PairingService.CompletePairing is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.pairing.PairingService.RegisterDevice.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun registerDevice(request: RegisterDeviceRequest): PairingResult = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.pairing.PairingService.RegisterDevice is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.pairing.PairingService.Heartbeat.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun heartbeat(request: HeartbeatRequest): HeartbeatResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.pairing.PairingService.Heartbeat is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PairingServiceGrpc.getInitiatePairingMethod(),
      implementation = ::initiatePairing
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PairingServiceGrpc.getCompletePairingMethod(),
      implementation = ::completePairing
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PairingServiceGrpc.getRegisterDeviceMethod(),
      implementation = ::registerDevice
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PairingServiceGrpc.getHeartbeatMethod(),
      implementation = ::heartbeat
    )).build()
  }
}
