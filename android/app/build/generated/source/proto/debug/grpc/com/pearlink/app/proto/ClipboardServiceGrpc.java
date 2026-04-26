package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: clipboard.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ClipboardServiceGrpc {

  private ClipboardServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.clipboard.ClipboardService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.ClipboardContent,
      com.pearlink.app.proto.ClipboardContent> getSyncClipboardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyncClipboard",
      requestType = com.pearlink.app.proto.ClipboardContent.class,
      responseType = com.pearlink.app.proto.ClipboardContent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.ClipboardContent,
      com.pearlink.app.proto.ClipboardContent> getSyncClipboardMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.ClipboardContent, com.pearlink.app.proto.ClipboardContent> getSyncClipboardMethod;
    if ((getSyncClipboardMethod = ClipboardServiceGrpc.getSyncClipboardMethod) == null) {
      synchronized (ClipboardServiceGrpc.class) {
        if ((getSyncClipboardMethod = ClipboardServiceGrpc.getSyncClipboardMethod) == null) {
          ClipboardServiceGrpc.getSyncClipboardMethod = getSyncClipboardMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.ClipboardContent, com.pearlink.app.proto.ClipboardContent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyncClipboard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ClipboardContent.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ClipboardContent.getDefaultInstance()))
              .build();
        }
      }
    }
    return getSyncClipboardMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ClipboardServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceStub>() {
        @java.lang.Override
        public ClipboardServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClipboardServiceStub(channel, callOptions);
        }
      };
    return ClipboardServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ClipboardServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceBlockingStub>() {
        @java.lang.Override
        public ClipboardServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClipboardServiceBlockingStub(channel, callOptions);
        }
      };
    return ClipboardServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ClipboardServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClipboardServiceFutureStub>() {
        @java.lang.Override
        public ClipboardServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClipboardServiceFutureStub(channel, callOptions);
        }
      };
    return ClipboardServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default io.grpc.stub.StreamObserver<com.pearlink.app.proto.ClipboardContent> syncClipboard(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ClipboardContent> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSyncClipboardMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ClipboardService.
   */
  public static abstract class ClipboardServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ClipboardServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ClipboardService.
   */
  public static final class ClipboardServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ClipboardServiceStub> {
    private ClipboardServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClipboardServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClipboardServiceStub(channel, callOptions);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.pearlink.app.proto.ClipboardContent> syncClipboard(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ClipboardContent> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getSyncClipboardMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ClipboardService.
   */
  public static final class ClipboardServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ClipboardServiceBlockingStub> {
    private ClipboardServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClipboardServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClipboardServiceBlockingStub(channel, callOptions);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ClipboardService.
   */
  public static final class ClipboardServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ClipboardServiceFutureStub> {
    private ClipboardServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClipboardServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClipboardServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_SYNC_CLIPBOARD = 0;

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
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC_CLIPBOARD:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.syncClipboard(
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.ClipboardContent>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getSyncClipboardMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.ClipboardContent,
              com.pearlink.app.proto.ClipboardContent>(
                service, METHODID_SYNC_CLIPBOARD)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ClipboardServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getSyncClipboardMethod())
              .build();
        }
      }
    }
    return result;
  }
}
