package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: files.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FileServiceGrpc {

  private FileServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.files.FileService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.ListDirectoryRequest,
      com.pearlink.app.proto.ListDirectoryResponse> getListDirectoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDirectory",
      requestType = com.pearlink.app.proto.ListDirectoryRequest.class,
      responseType = com.pearlink.app.proto.ListDirectoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.ListDirectoryRequest,
      com.pearlink.app.proto.ListDirectoryResponse> getListDirectoryMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.ListDirectoryRequest, com.pearlink.app.proto.ListDirectoryResponse> getListDirectoryMethod;
    if ((getListDirectoryMethod = FileServiceGrpc.getListDirectoryMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getListDirectoryMethod = FileServiceGrpc.getListDirectoryMethod) == null) {
          FileServiceGrpc.getListDirectoryMethod = getListDirectoryMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.ListDirectoryRequest, com.pearlink.app.proto.ListDirectoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDirectory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ListDirectoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ListDirectoryResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getListDirectoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.ReadFileRequest,
      com.pearlink.app.proto.FileChunk> getReadFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReadFile",
      requestType = com.pearlink.app.proto.ReadFileRequest.class,
      responseType = com.pearlink.app.proto.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.ReadFileRequest,
      com.pearlink.app.proto.FileChunk> getReadFileMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.ReadFileRequest, com.pearlink.app.proto.FileChunk> getReadFileMethod;
    if ((getReadFileMethod = FileServiceGrpc.getReadFileMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getReadFileMethod = FileServiceGrpc.getReadFileMethod) == null) {
          FileServiceGrpc.getReadFileMethod = getReadFileMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.ReadFileRequest, com.pearlink.app.proto.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReadFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ReadFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileChunk.getDefaultInstance()))
              .build();
        }
      }
    }
    return getReadFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChunk,
      com.pearlink.app.proto.WriteFileResponse> getWriteFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WriteFile",
      requestType = com.pearlink.app.proto.FileChunk.class,
      responseType = com.pearlink.app.proto.WriteFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChunk,
      com.pearlink.app.proto.WriteFileResponse> getWriteFileMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChunk, com.pearlink.app.proto.WriteFileResponse> getWriteFileMethod;
    if ((getWriteFileMethod = FileServiceGrpc.getWriteFileMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getWriteFileMethod = FileServiceGrpc.getWriteFileMethod) == null) {
          FileServiceGrpc.getWriteFileMethod = getWriteFileMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.FileChunk, com.pearlink.app.proto.WriteFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WriteFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileChunk.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.WriteFileResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getWriteFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.DeleteFileRequest,
      com.pearlink.app.proto.DeleteFileResponse> getDeleteFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteFile",
      requestType = com.pearlink.app.proto.DeleteFileRequest.class,
      responseType = com.pearlink.app.proto.DeleteFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.DeleteFileRequest,
      com.pearlink.app.proto.DeleteFileResponse> getDeleteFileMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.DeleteFileRequest, com.pearlink.app.proto.DeleteFileResponse> getDeleteFileMethod;
    if ((getDeleteFileMethod = FileServiceGrpc.getDeleteFileMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getDeleteFileMethod = FileServiceGrpc.getDeleteFileMethod) == null) {
          FileServiceGrpc.getDeleteFileMethod = getDeleteFileMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.DeleteFileRequest, com.pearlink.app.proto.DeleteFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.DeleteFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.DeleteFileResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getDeleteFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.MoveFileRequest,
      com.pearlink.app.proto.MoveFileResponse> getMoveFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MoveFile",
      requestType = com.pearlink.app.proto.MoveFileRequest.class,
      responseType = com.pearlink.app.proto.MoveFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.MoveFileRequest,
      com.pearlink.app.proto.MoveFileResponse> getMoveFileMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.MoveFileRequest, com.pearlink.app.proto.MoveFileResponse> getMoveFileMethod;
    if ((getMoveFileMethod = FileServiceGrpc.getMoveFileMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getMoveFileMethod = FileServiceGrpc.getMoveFileMethod) == null) {
          FileServiceGrpc.getMoveFileMethod = getMoveFileMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.MoveFileRequest, com.pearlink.app.proto.MoveFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MoveFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.MoveFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.MoveFileResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getMoveFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.CreateDirectoryRequest,
      com.pearlink.app.proto.CreateDirectoryResponse> getCreateDirectoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateDirectory",
      requestType = com.pearlink.app.proto.CreateDirectoryRequest.class,
      responseType = com.pearlink.app.proto.CreateDirectoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.CreateDirectoryRequest,
      com.pearlink.app.proto.CreateDirectoryResponse> getCreateDirectoryMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.CreateDirectoryRequest, com.pearlink.app.proto.CreateDirectoryResponse> getCreateDirectoryMethod;
    if ((getCreateDirectoryMethod = FileServiceGrpc.getCreateDirectoryMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getCreateDirectoryMethod = FileServiceGrpc.getCreateDirectoryMethod) == null) {
          FileServiceGrpc.getCreateDirectoryMethod = getCreateDirectoryMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.CreateDirectoryRequest, com.pearlink.app.proto.CreateDirectoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateDirectory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CreateDirectoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CreateDirectoryResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getCreateDirectoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.GetFileInfoRequest,
      com.pearlink.app.proto.FileInfo> getGetFileInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFileInfo",
      requestType = com.pearlink.app.proto.GetFileInfoRequest.class,
      responseType = com.pearlink.app.proto.FileInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.GetFileInfoRequest,
      com.pearlink.app.proto.FileInfo> getGetFileInfoMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.GetFileInfoRequest, com.pearlink.app.proto.FileInfo> getGetFileInfoMethod;
    if ((getGetFileInfoMethod = FileServiceGrpc.getGetFileInfoMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getGetFileInfoMethod = FileServiceGrpc.getGetFileInfoMethod) == null) {
          FileServiceGrpc.getGetFileInfoMethod = getGetFileInfoMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.GetFileInfoRequest, com.pearlink.app.proto.FileInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFileInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.GetFileInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileInfo.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetFileInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.WatchDirectoryRequest,
      com.pearlink.app.proto.FileEvent> getWatchDirectoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WatchDirectory",
      requestType = com.pearlink.app.proto.WatchDirectoryRequest.class,
      responseType = com.pearlink.app.proto.FileEvent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.WatchDirectoryRequest,
      com.pearlink.app.proto.FileEvent> getWatchDirectoryMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.WatchDirectoryRequest, com.pearlink.app.proto.FileEvent> getWatchDirectoryMethod;
    if ((getWatchDirectoryMethod = FileServiceGrpc.getWatchDirectoryMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getWatchDirectoryMethod = FileServiceGrpc.getWatchDirectoryMethod) == null) {
          FileServiceGrpc.getWatchDirectoryMethod = getWatchDirectoryMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.WatchDirectoryRequest, com.pearlink.app.proto.FileEvent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WatchDirectory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.WatchDirectoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileEvent.getDefaultInstance()))
              .build();
        }
      }
    }
    return getWatchDirectoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChannelMessage,
      com.pearlink.app.proto.FileChannelMessage> getFileChannelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FileChannel",
      requestType = com.pearlink.app.proto.FileChannelMessage.class,
      responseType = com.pearlink.app.proto.FileChannelMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChannelMessage,
      com.pearlink.app.proto.FileChannelMessage> getFileChannelMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.FileChannelMessage, com.pearlink.app.proto.FileChannelMessage> getFileChannelMethod;
    if ((getFileChannelMethod = FileServiceGrpc.getFileChannelMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getFileChannelMethod = FileServiceGrpc.getFileChannelMethod) == null) {
          FileServiceGrpc.getFileChannelMethod = getFileChannelMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.FileChannelMessage, com.pearlink.app.proto.FileChannelMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FileChannel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileChannelMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.FileChannelMessage.getDefaultInstance()))
              .build();
        }
      }
    }
    return getFileChannelMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FileServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceStub>() {
        @java.lang.Override
        public FileServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceStub(channel, callOptions);
        }
      };
    return FileServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FileServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceBlockingStub>() {
        @java.lang.Override
        public FileServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceBlockingStub(channel, callOptions);
        }
      };
    return FileServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FileServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceFutureStub>() {
        @java.lang.Override
        public FileServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceFutureStub(channel, callOptions);
        }
      };
    return FileServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listDirectory(com.pearlink.app.proto.ListDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ListDirectoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDirectoryMethod(), responseObserver);
    }

    /**
     */
    default void readFile(com.pearlink.app.proto.ReadFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadFileMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChunk> writeFile(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.WriteFileResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getWriteFileMethod(), responseObserver);
    }

    /**
     */
    default void deleteFile(com.pearlink.app.proto.DeleteFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.DeleteFileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteFileMethod(), responseObserver);
    }

    /**
     */
    default void moveFile(com.pearlink.app.proto.MoveFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.MoveFileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMoveFileMethod(), responseObserver);
    }

    /**
     */
    default void createDirectory(com.pearlink.app.proto.CreateDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CreateDirectoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateDirectoryMethod(), responseObserver);
    }

    /**
     */
    default void getFileInfo(com.pearlink.app.proto.GetFileInfoRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFileInfoMethod(), responseObserver);
    }

    /**
     */
    default void watchDirectory(com.pearlink.app.proto.WatchDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileEvent> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWatchDirectoryMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChannelMessage> fileChannel(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChannelMessage> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFileChannelMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service FileService.
   */
  public static abstract class FileServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return FileServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service FileService.
   */
  public static final class FileServiceStub
      extends io.grpc.stub.AbstractAsyncStub<FileServiceStub> {
    private FileServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceStub(channel, callOptions);
    }

    /**
     */
    public void listDirectory(com.pearlink.app.proto.ListDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ListDirectoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDirectoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void readFile(com.pearlink.app.proto.ReadFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getReadFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChunk> writeFile(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.WriteFileResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getWriteFileMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void deleteFile(com.pearlink.app.proto.DeleteFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.DeleteFileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void moveFile(com.pearlink.app.proto.MoveFileRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.MoveFileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMoveFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createDirectory(com.pearlink.app.proto.CreateDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CreateDirectoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateDirectoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getFileInfo(com.pearlink.app.proto.GetFileInfoRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFileInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void watchDirectory(com.pearlink.app.proto.WatchDirectoryRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileEvent> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getWatchDirectoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChannelMessage> fileChannel(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChannelMessage> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getFileChannelMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service FileService.
   */
  public static final class FileServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<FileServiceBlockingStub> {
    private FileServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.pearlink.app.proto.ListDirectoryResponse listDirectory(com.pearlink.app.proto.ListDirectoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDirectoryMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.FileChunk> readFile(
        com.pearlink.app.proto.ReadFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getReadFileMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.DeleteFileResponse deleteFile(com.pearlink.app.proto.DeleteFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteFileMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.MoveFileResponse moveFile(com.pearlink.app.proto.MoveFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMoveFileMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CreateDirectoryResponse createDirectory(com.pearlink.app.proto.CreateDirectoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateDirectoryMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.FileInfo getFileInfo(com.pearlink.app.proto.GetFileInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFileInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.FileEvent> watchDirectory(
        com.pearlink.app.proto.WatchDirectoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getWatchDirectoryMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service FileService.
   */
  public static final class FileServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<FileServiceFutureStub> {
    private FileServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.ListDirectoryResponse> listDirectory(
        com.pearlink.app.proto.ListDirectoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDirectoryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.DeleteFileResponse> deleteFile(
        com.pearlink.app.proto.DeleteFileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteFileMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.MoveFileResponse> moveFile(
        com.pearlink.app.proto.MoveFileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMoveFileMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CreateDirectoryResponse> createDirectory(
        com.pearlink.app.proto.CreateDirectoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateDirectoryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.FileInfo> getFileInfo(
        com.pearlink.app.proto.GetFileInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFileInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_DIRECTORY = 0;
  private static final int METHODID_READ_FILE = 1;
  private static final int METHODID_DELETE_FILE = 2;
  private static final int METHODID_MOVE_FILE = 3;
  private static final int METHODID_CREATE_DIRECTORY = 4;
  private static final int METHODID_GET_FILE_INFO = 5;
  private static final int METHODID_WATCH_DIRECTORY = 6;
  private static final int METHODID_WRITE_FILE = 7;
  private static final int METHODID_FILE_CHANNEL = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_DIRECTORY:
          serviceImpl.listDirectory((com.pearlink.app.proto.ListDirectoryRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.ListDirectoryResponse>) responseObserver);
          break;
        case METHODID_READ_FILE:
          serviceImpl.readFile((com.pearlink.app.proto.ReadFileRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChunk>) responseObserver);
          break;
        case METHODID_DELETE_FILE:
          serviceImpl.deleteFile((com.pearlink.app.proto.DeleteFileRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.DeleteFileResponse>) responseObserver);
          break;
        case METHODID_MOVE_FILE:
          serviceImpl.moveFile((com.pearlink.app.proto.MoveFileRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.MoveFileResponse>) responseObserver);
          break;
        case METHODID_CREATE_DIRECTORY:
          serviceImpl.createDirectory((com.pearlink.app.proto.CreateDirectoryRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CreateDirectoryResponse>) responseObserver);
          break;
        case METHODID_GET_FILE_INFO:
          serviceImpl.getFileInfo((com.pearlink.app.proto.GetFileInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileInfo>) responseObserver);
          break;
        case METHODID_WATCH_DIRECTORY:
          serviceImpl.watchDirectory((com.pearlink.app.proto.WatchDirectoryRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileEvent>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_WRITE_FILE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.writeFile(
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.WriteFileResponse>) responseObserver);
        case METHODID_FILE_CHANNEL:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fileChannel(
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.FileChannelMessage>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListDirectoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.ListDirectoryRequest,
              com.pearlink.app.proto.ListDirectoryResponse>(
                service, METHODID_LIST_DIRECTORY)))
        .addMethod(
          getReadFileMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.ReadFileRequest,
              com.pearlink.app.proto.FileChunk>(
                service, METHODID_READ_FILE)))
        .addMethod(
          getWriteFileMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.FileChunk,
              com.pearlink.app.proto.WriteFileResponse>(
                service, METHODID_WRITE_FILE)))
        .addMethod(
          getDeleteFileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.DeleteFileRequest,
              com.pearlink.app.proto.DeleteFileResponse>(
                service, METHODID_DELETE_FILE)))
        .addMethod(
          getMoveFileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.MoveFileRequest,
              com.pearlink.app.proto.MoveFileResponse>(
                service, METHODID_MOVE_FILE)))
        .addMethod(
          getCreateDirectoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.CreateDirectoryRequest,
              com.pearlink.app.proto.CreateDirectoryResponse>(
                service, METHODID_CREATE_DIRECTORY)))
        .addMethod(
          getGetFileInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.GetFileInfoRequest,
              com.pearlink.app.proto.FileInfo>(
                service, METHODID_GET_FILE_INFO)))
        .addMethod(
          getWatchDirectoryMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.WatchDirectoryRequest,
              com.pearlink.app.proto.FileEvent>(
                service, METHODID_WATCH_DIRECTORY)))
        .addMethod(
          getFileChannelMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.FileChannelMessage,
              com.pearlink.app.proto.FileChannelMessage>(
                service, METHODID_FILE_CHANNEL)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (FileServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getListDirectoryMethod())
              .addMethod(getReadFileMethod())
              .addMethod(getWriteFileMethod())
              .addMethod(getDeleteFileMethod())
              .addMethod(getMoveFileMethod())
              .addMethod(getCreateDirectoryMethod())
              .addMethod(getGetFileInfoMethod())
              .addMethod(getWatchDirectoryMethod())
              .addMethod(getFileChannelMethod())
              .build();
        }
      }
    }
    return result;
  }
}
