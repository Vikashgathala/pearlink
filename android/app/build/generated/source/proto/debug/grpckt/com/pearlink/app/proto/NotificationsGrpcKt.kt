package com.pearlink.app.proto

import com.pearlink.app.proto.NotificationServiceGrpc.getServiceDescriptor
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
import io.grpc.kotlin.ClientCalls.unaryRpc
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
 * Holder for Kotlin coroutine-based client and server APIs for
 * pearlink.notifications.NotificationService.
 */
public object NotificationServiceGrpcKt {
  public const val SERVICE_NAME: String = NotificationServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val streamNotificationsMethod:
      MethodDescriptor<NotificationStreamRequest, PhoneNotification>
    @JvmStatic
    get() = NotificationServiceGrpc.getStreamNotificationsMethod()

  public val replyToNotificationMethod:
      MethodDescriptor<NotificationReply, NotificationReplyResponse>
    @JvmStatic
    get() = NotificationServiceGrpc.getReplyToNotificationMethod()

  public val dismissNotificationMethod:
      MethodDescriptor<DismissNotificationRequest, DismissNotificationResponse>
    @JvmStatic
    get() = NotificationServiceGrpc.getDismissNotificationMethod()

  public val getActiveNotificationsMethod:
      MethodDescriptor<GetActiveNotificationsRequest, GetActiveNotificationsResponse>
    @JvmStatic
    get() = NotificationServiceGrpc.getGetActiveNotificationsMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.notifications.NotificationService service as
   * suspending coroutines.
   */
  @StubFor(NotificationServiceGrpc::class)
  public class NotificationServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<NotificationServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): NotificationServiceCoroutineStub
        = NotificationServiceCoroutineStub(channel, callOptions)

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
    public fun streamNotifications(request: NotificationStreamRequest, headers: Metadata =
        Metadata()): Flow<PhoneNotification> = serverStreamingRpc(
      channel,
      NotificationServiceGrpc.getStreamNotificationsMethod(),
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
    public suspend fun replyToNotification(request: NotificationReply, headers: Metadata =
        Metadata()): NotificationReplyResponse = unaryRpc(
      channel,
      NotificationServiceGrpc.getReplyToNotificationMethod(),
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
    public suspend fun dismissNotification(request: DismissNotificationRequest, headers: Metadata =
        Metadata()): DismissNotificationResponse = unaryRpc(
      channel,
      NotificationServiceGrpc.getDismissNotificationMethod(),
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
    public suspend fun getActiveNotifications(request: GetActiveNotificationsRequest,
        headers: Metadata = Metadata()): GetActiveNotificationsResponse = unaryRpc(
      channel,
      NotificationServiceGrpc.getGetActiveNotificationsMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.notifications.NotificationService service based on
   * Kotlin coroutines.
   */
  public abstract class NotificationServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns a [Flow] of responses to an RPC for
     * pearlink.notifications.NotificationService.StreamNotifications.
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
    public open fun streamNotifications(request: NotificationStreamRequest): Flow<PhoneNotification>
        = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.notifications.NotificationService.StreamNotifications is unimplemented"))

    /**
     * Returns the response to an RPC for
     * pearlink.notifications.NotificationService.ReplyToNotification.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun replyToNotification(request: NotificationReply):
        NotificationReplyResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.notifications.NotificationService.ReplyToNotification is unimplemented"))

    /**
     * Returns the response to an RPC for
     * pearlink.notifications.NotificationService.DismissNotification.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun dismissNotification(request: DismissNotificationRequest):
        DismissNotificationResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.notifications.NotificationService.DismissNotification is unimplemented"))

    /**
     * Returns the response to an RPC for
     * pearlink.notifications.NotificationService.GetActiveNotifications.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getActiveNotifications(request: GetActiveNotificationsRequest):
        GetActiveNotificationsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.notifications.NotificationService.GetActiveNotifications is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = NotificationServiceGrpc.getStreamNotificationsMethod(),
      implementation = ::streamNotifications
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = NotificationServiceGrpc.getReplyToNotificationMethod(),
      implementation = ::replyToNotification
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = NotificationServiceGrpc.getDismissNotificationMethod(),
      implementation = ::dismissNotification
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = NotificationServiceGrpc.getGetActiveNotificationsMethod(),
      implementation = ::getActiveNotifications
    )).build()
  }
}
