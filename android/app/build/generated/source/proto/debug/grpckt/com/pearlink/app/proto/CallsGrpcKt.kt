package com.pearlink.app.proto

import com.pearlink.app.proto.CallServiceGrpc.getServiceDescriptor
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
 * Holder for Kotlin coroutine-based client and server APIs for pearlink.calls.CallService.
 */
public object CallServiceGrpcKt {
  public const val SERVICE_NAME: String = CallServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val streamCallEventsMethod: MethodDescriptor<CallStreamRequest, CallEvent>
    @JvmStatic
    get() = CallServiceGrpc.getStreamCallEventsMethod()

  public val answerCallMethod: MethodDescriptor<AnswerCallRequest, CallActionResponse>
    @JvmStatic
    get() = CallServiceGrpc.getAnswerCallMethod()

  public val rejectCallMethod: MethodDescriptor<RejectCallRequest, CallActionResponse>
    @JvmStatic
    get() = CallServiceGrpc.getRejectCallMethod()

  public val endCallMethod: MethodDescriptor<EndCallRequest, CallActionResponse>
    @JvmStatic
    get() = CallServiceGrpc.getEndCallMethod()

  public val dialNumberMethod: MethodDescriptor<DialNumberRequest, CallActionResponse>
    @JvmStatic
    get() = CallServiceGrpc.getDialNumberMethod()

  public val audioStreamMethod: MethodDescriptor<AudioChunk, AudioChunk>
    @JvmStatic
    get() = CallServiceGrpc.getAudioStreamMethod()

  public val setMuteMethod: MethodDescriptor<SetMuteRequest, CallActionResponse>
    @JvmStatic
    get() = CallServiceGrpc.getSetMuteMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.calls.CallService service as suspending coroutines.
   */
  @StubFor(CallServiceGrpc::class)
  public class CallServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<CallServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): CallServiceCoroutineStub =
        CallServiceCoroutineStub(channel, callOptions)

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
    public fun streamCallEvents(request: CallStreamRequest, headers: Metadata = Metadata()):
        Flow<CallEvent> = serverStreamingRpc(
      channel,
      CallServiceGrpc.getStreamCallEventsMethod(),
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
    public suspend fun answerCall(request: AnswerCallRequest, headers: Metadata = Metadata()):
        CallActionResponse = unaryRpc(
      channel,
      CallServiceGrpc.getAnswerCallMethod(),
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
    public suspend fun rejectCall(request: RejectCallRequest, headers: Metadata = Metadata()):
        CallActionResponse = unaryRpc(
      channel,
      CallServiceGrpc.getRejectCallMethod(),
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
    public suspend fun endCall(request: EndCallRequest, headers: Metadata = Metadata()):
        CallActionResponse = unaryRpc(
      channel,
      CallServiceGrpc.getEndCallMethod(),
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
    public suspend fun dialNumber(request: DialNumberRequest, headers: Metadata = Metadata()):
        CallActionResponse = unaryRpc(
      channel,
      CallServiceGrpc.getDialNumberMethod(),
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
    public fun audioStream(requests: Flow<AudioChunk>, headers: Metadata = Metadata()):
        Flow<AudioChunk> = bidiStreamingRpc(
      channel,
      CallServiceGrpc.getAudioStreamMethod(),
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
    public suspend fun setMute(request: SetMuteRequest, headers: Metadata = Metadata()):
        CallActionResponse = unaryRpc(
      channel,
      CallServiceGrpc.getSetMuteMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.calls.CallService service based on Kotlin coroutines.
   */
  public abstract class CallServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns a [Flow] of responses to an RPC for pearlink.calls.CallService.StreamCallEvents.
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
    public open fun streamCallEvents(request: CallStreamRequest): Flow<CallEvent> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.StreamCallEvents is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.calls.CallService.AnswerCall.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun answerCall(request: AnswerCallRequest): CallActionResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.AnswerCall is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.calls.CallService.RejectCall.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun rejectCall(request: RejectCallRequest): CallActionResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.RejectCall is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.calls.CallService.EndCall.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun endCall(request: EndCallRequest): CallActionResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.EndCall is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.calls.CallService.DialNumber.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun dialNumber(request: DialNumberRequest): CallActionResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.DialNumber is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for pearlink.calls.CallService.AudioStream.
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
    public open fun audioStream(requests: Flow<AudioChunk>): Flow<AudioChunk> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.AudioStream is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.calls.CallService.SetMute.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun setMute(request: SetMuteRequest): CallActionResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.calls.CallService.SetMute is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getStreamCallEventsMethod(),
      implementation = ::streamCallEvents
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getAnswerCallMethod(),
      implementation = ::answerCall
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getRejectCallMethod(),
      implementation = ::rejectCall
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getEndCallMethod(),
      implementation = ::endCall
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getDialNumberMethod(),
      implementation = ::dialNumber
    ))
      .addMethod(bidiStreamingServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getAudioStreamMethod(),
      implementation = ::audioStream
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = CallServiceGrpc.getSetMuteMethod(),
      implementation = ::setMute
    )).build()
  }
}
