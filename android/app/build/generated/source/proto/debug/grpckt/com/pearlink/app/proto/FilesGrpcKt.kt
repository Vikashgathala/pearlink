package com.pearlink.app.proto

import com.pearlink.app.proto.FileServiceGrpc.getServiceDescriptor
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
import io.grpc.kotlin.ClientCalls.clientStreamingRpc
import io.grpc.kotlin.ClientCalls.serverStreamingRpc
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.bidiStreamingServerMethodDefinition
import io.grpc.kotlin.ServerCalls.clientStreamingServerMethodDefinition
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
 * Holder for Kotlin coroutine-based client and server APIs for pearlink.files.FileService.
 */
public object FileServiceGrpcKt {
  public const val SERVICE_NAME: String = FileServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listDirectoryMethod: MethodDescriptor<ListDirectoryRequest, ListDirectoryResponse>
    @JvmStatic
    get() = FileServiceGrpc.getListDirectoryMethod()

  public val readFileMethod: MethodDescriptor<ReadFileRequest, FileChunk>
    @JvmStatic
    get() = FileServiceGrpc.getReadFileMethod()

  public val writeFileMethod: MethodDescriptor<FileChunk, WriteFileResponse>
    @JvmStatic
    get() = FileServiceGrpc.getWriteFileMethod()

  public val deleteFileMethod: MethodDescriptor<DeleteFileRequest, DeleteFileResponse>
    @JvmStatic
    get() = FileServiceGrpc.getDeleteFileMethod()

  public val moveFileMethod: MethodDescriptor<MoveFileRequest, MoveFileResponse>
    @JvmStatic
    get() = FileServiceGrpc.getMoveFileMethod()

  public val createDirectoryMethod:
      MethodDescriptor<CreateDirectoryRequest, CreateDirectoryResponse>
    @JvmStatic
    get() = FileServiceGrpc.getCreateDirectoryMethod()

  public val getFileInfoMethod: MethodDescriptor<GetFileInfoRequest, FileInfo>
    @JvmStatic
    get() = FileServiceGrpc.getGetFileInfoMethod()

  public val watchDirectoryMethod: MethodDescriptor<WatchDirectoryRequest, FileEvent>
    @JvmStatic
    get() = FileServiceGrpc.getWatchDirectoryMethod()

  public val fileChannelMethod: MethodDescriptor<FileChannelMessage, FileChannelMessage>
    @JvmStatic
    get() = FileServiceGrpc.getFileChannelMethod()

  /**
   * A stub for issuing RPCs to a(n) pearlink.files.FileService service as suspending coroutines.
   */
  @StubFor(FileServiceGrpc::class)
  public class FileServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<FileServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): FileServiceCoroutineStub =
        FileServiceCoroutineStub(channel, callOptions)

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
    public suspend fun listDirectory(request: ListDirectoryRequest, headers: Metadata = Metadata()):
        ListDirectoryResponse = unaryRpc(
      channel,
      FileServiceGrpc.getListDirectoryMethod(),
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
    public fun readFile(request: ReadFileRequest, headers: Metadata = Metadata()): Flow<FileChunk> =
        serverStreamingRpc(
      channel,
      FileServiceGrpc.getReadFileMethod(),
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
     * This function collects the [Flow] of requests.  If the server terminates the RPC
     * for any reason before collection of requests is complete, the collection of requests
     * will be cancelled.  If the collection of requests completes exceptionally for any other
     * reason, the RPC will be cancelled for that reason and this method will throw that
     * exception.
     *
     * @param requests A [Flow] of request messages.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun writeFile(requests: Flow<FileChunk>, headers: Metadata = Metadata()):
        WriteFileResponse = clientStreamingRpc(
      channel,
      FileServiceGrpc.getWriteFileMethod(),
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
    public suspend fun deleteFile(request: DeleteFileRequest, headers: Metadata = Metadata()):
        DeleteFileResponse = unaryRpc(
      channel,
      FileServiceGrpc.getDeleteFileMethod(),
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
    public suspend fun moveFile(request: MoveFileRequest, headers: Metadata = Metadata()):
        MoveFileResponse = unaryRpc(
      channel,
      FileServiceGrpc.getMoveFileMethod(),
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
    public suspend fun createDirectory(request: CreateDirectoryRequest, headers: Metadata =
        Metadata()): CreateDirectoryResponse = unaryRpc(
      channel,
      FileServiceGrpc.getCreateDirectoryMethod(),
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
    public suspend fun getFileInfo(request: GetFileInfoRequest, headers: Metadata = Metadata()):
        FileInfo = unaryRpc(
      channel,
      FileServiceGrpc.getGetFileInfoMethod(),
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
    public fun watchDirectory(request: WatchDirectoryRequest, headers: Metadata = Metadata()):
        Flow<FileEvent> = serverStreamingRpc(
      channel,
      FileServiceGrpc.getWatchDirectoryMethod(),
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
    public fun fileChannel(requests: Flow<FileChannelMessage>, headers: Metadata = Metadata()):
        Flow<FileChannelMessage> = bidiStreamingRpc(
      channel,
      FileServiceGrpc.getFileChannelMethod(),
      requests,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the pearlink.files.FileService service based on Kotlin coroutines.
   */
  public abstract class FileServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for pearlink.files.FileService.ListDirectory.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listDirectory(request: ListDirectoryRequest): ListDirectoryResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.ListDirectory is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for pearlink.files.FileService.ReadFile.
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
    public open fun readFile(request: ReadFileRequest): Flow<FileChunk> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.ReadFile is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.files.FileService.WriteFile.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param requests A [Flow] of requests from the client.  This flow can be
     *        collected only once and throws [java.lang.IllegalStateException] on attempts to
     * collect
     *        it more than once.
     */
    public open suspend fun writeFile(requests: Flow<FileChunk>): WriteFileResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.WriteFile is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.files.FileService.DeleteFile.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteFile(request: DeleteFileRequest): DeleteFileResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.DeleteFile is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.files.FileService.MoveFile.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun moveFile(request: MoveFileRequest): MoveFileResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.MoveFile is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.files.FileService.CreateDirectory.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createDirectory(request: CreateDirectoryRequest):
        CreateDirectoryResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.CreateDirectory is unimplemented"))

    /**
     * Returns the response to an RPC for pearlink.files.FileService.GetFileInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getFileInfo(request: GetFileInfoRequest): FileInfo = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.GetFileInfo is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for pearlink.files.FileService.WatchDirectory.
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
    public open fun watchDirectory(request: WatchDirectoryRequest): Flow<FileEvent> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.WatchDirectory is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for pearlink.files.FileService.FileChannel.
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
    public open fun fileChannel(requests: Flow<FileChannelMessage>): Flow<FileChannelMessage> =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method pearlink.files.FileService.FileChannel is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getListDirectoryMethod(),
      implementation = ::listDirectory
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getReadFileMethod(),
      implementation = ::readFile
    ))
      .addMethod(clientStreamingServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getWriteFileMethod(),
      implementation = ::writeFile
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getDeleteFileMethod(),
      implementation = ::deleteFile
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getMoveFileMethod(),
      implementation = ::moveFile
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getCreateDirectoryMethod(),
      implementation = ::createDirectory
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getGetFileInfoMethod(),
      implementation = ::getFileInfo
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getWatchDirectoryMethod(),
      implementation = ::watchDirectory
    ))
      .addMethod(bidiStreamingServerMethodDefinition(
      context = this.context,
      descriptor = FileServiceGrpc.getFileChannelMethod(),
      implementation = ::fileChannel
    )).build()
  }
}
