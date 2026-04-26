package com.pearlink.app.proto

import com.pearlink.app.proto.MirroringServiceGrpc.getServiceDescriptor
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
import io.grpc.kotlin.ClientCalls.bidiStreamingRpc
import io.grpc.kotlin.ClientCalls.serverStreamingRpc
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.bidiStreamingServerMethodDefinition
import io.grpc.kotlin.ServerCalls.serverStreamingServerMethodDefinition
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.flow.Flow

/**
 * Holder for Kotlin coroutine-based client and server APIs for pearlink.mirroring.MirroringService.
 */
public object MirroringServiceGrpcKt {
  public const val SERVICE_NAME: String = MirroringServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val startMirroringMethod: MethodDescriptor<StartMirroringRequest, StartMirroringResponse>
    @JvmStatic
    get() = MirroringServiceGrpc.getStartMirroringMethod()

  public val stopMirroringMethod: MethodDescriptor<StopMirroringRequest, StopMirroringResponse>
    @JvmStatic
    get() = MirroringServiceGrpc.getStopMirroringMethod()

  public val videoStreamMethod: MethodDescriptor<VideoStreamRequest, VideoFrame>
    @JvmStatic
    get() = MirroringServiceGrpc.getVideoStreamMethod()

  public val sendInputEventMethod: MethodDescriptor<InputEvent, InputEventResponse>
    @JvmStatic
    get() = MirroringServiceGrpc.getSendInputEventMethod()

  public val getScreenInfoMethod: MethodDescriptor<ScreenInfoRequest, ScreenInfo>
    @JvmStatic
    get() = MirroringServiceGrpc.getGetScreenInfoMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.mirroring.MirroringService service as suspending
   * coroutines.
   */
  @StubFor(MirroringServiceGrpc::class)
  public class MirroringServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<MirroringServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): MirroringServiceCoroutineStub =
        MirroringServiceCoroutineStub(channel, callOptions)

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
    public suspend fun startMirroring(request: StartMirroringRequest, headers: Metadata =
        Metadata()): StartMirroringResponse = unaryRpc(
      channel,
      MirroringServiceGrpc.getStartMirroringMethod(),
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
    public suspend fun stopMirroring(request: StopMirroringRequest, headers: Metadata = Metadata()):
        StopMirroringResponse = unaryRpc(
      channel,
      MirroringServiceGrpc.getStopMirroringMethod(),
      request,
      callOptions,
      headers
    )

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
    public fun videoStream(request: VideoStreamRequest, headers: Metadata = Metadata()):
        Flow<VideoFrame> = serverStreamingRpc(
      channel,
      MirroringServiceGrpc.getVideoStreamMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Returns a [Flow] that, when collected, executes this RPC and emits responses from the
     * server as they arrive.  That flow finishes normally if the server closes its response with
     * [`Status.OK`][io.grpc.Status], and fails by throwing a [StatusException] otherwise.  If
     * collecting the flow downstream fails exceptionally (including via cancellation), the RPC
     * is cancelled with that exception as a cause.
     *
     * The [Flow] of requests is collected once each time the [Flow] of responses is
     * collected. If collection of the [Flow] of responses completes normally or
     * exceptionally before collection of `requests` completes, the collection of
     * `requests` is cancelled.  If the collection of `requests` completes
     * exceptionally for any other reason, then the collection of the [Flow] of responses
     * completes exceptionally for the same reason and the RPC is cancelled with that reason.
     *
     * @param requests A [Flow] of request messages.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return A flow that, when collected, emits the responses from the server.
     */
    public fun sendInputEvent(requests: Flow<InputEvent>, headers: Metadata = Metadata()):
        Flow<InputEventResponse> = bidiStreamingRpc(
      channel,
      MirroringServiceGrpc.getSendInputEventMethod(),
      requests,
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
    public suspend fun getScreenInfo(request: ScreenInfoRequest, headers: Metadata = Metadata()):
        ScreenInfo = unaryRpc(
      channel,
      MirroringServiceGrpc.getGetScreenInfoMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.mirroring.MirroringService service based on Kotlin
   * coroutines.
   */
  public abstract class MirroringServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for pearlink.mirroring.MirroringService.StartMirroring.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun startMirroring(request: StartMirroringRequest): StartMirroringResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.mirroring.MirroringService.StartMirroring is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.mirroring.MirroringService.StopMirroring.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun stopMirroring(request: StopMirroringRequest): StopMirroringResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.mirroring.MirroringService.StopMirroring is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for pearlink.mirroring.MirroringService.VideoStream.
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
    public open fun videoStream(request: VideoStreamRequest): Flow<VideoFrame> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.mirroring.MirroringService.VideoStream is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * pearlink.mirroring.MirroringService.SendInputEvent.
     *
     * If creating or collecting the returned flow fails with a [StatusException], the RPC
     * will fail with the corresponding [io.grpc.Status].  If it fails with a
     * [java.util.concurrent.CancellationException], the RPC will fail with status
     * `Status.CANCELLED`.  If creating
     * or collecting the returned flow fails for any other reason, the RPC will fail with
     * `Status.UNKNOWN` with the exception as a cause.
     *
     * @param requests A [Flow] of requests from the client.  This flow can be
     *        collected only once and throws [java.lang.IllegalStateException] on attempts to
     * collect
     *        it more than once.
     */
    public open fun sendInputEvent(requests: Flow<InputEvent>): Flow<InputEventResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.mirroring.MirroringService.SendInputEvent is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.mirroring.MirroringService.GetScreenInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getScreenInfo(request: ScreenInfoRequest): ScreenInfo = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.mirroring.MirroringService.GetScreenInfo is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = MirroringServiceGrpc.getStartMirroringMethod(),
      implementation = ::startMirroring
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = MirroringServiceGrpc.getStopMirroringMethod(),
      implementation = ::stopMirroring
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = MirroringServiceGrpc.getVideoStreamMethod(),
      implementation = ::videoStream
    ))
      .addMethod(bidiStreamingServerMethodDefinition(
      context = this.context,
      descriptor = MirroringServiceGrpc.getSendInputEventMethod(),
      implementation = ::sendInputEvent
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = MirroringServiceGrpc.getGetScreenInfoMethod(),
      implementation = ::getScreenInfo
    )).build()
  }
}
