package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: battery.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BatteryServiceGrpc {

  private BatteryServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.battery.BatteryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.BatteryStreamRequest,
      com.pearlink.app.proto.BatteryUpdate> getStreamBatteryInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamBatteryInfo",
      requestType = com.pearlink.app.proto.BatteryStreamRequest.class,
      responseType = com.pearlink.app.proto.BatteryUpdate.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.BatteryStreamRequest,
      com.pearlink.app.proto.BatteryUpdate> getStreamBatteryInfoMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.BatteryStreamRequest, com.pearlink.app.proto.BatteryUpdate> getStreamBatteryInfoMethod;
    if ((getStreamBatteryInfoMethod = BatteryServiceGrpc.getStreamBatteryInfoMethod) == null) {
      synchronized (BatteryServiceGrpc.class) {
        if ((getStreamBatteryInfoMethod = BatteryServiceGrpc.getStreamBatteryInfoMethod) == null) {
          BatteryServiceGrpc.getStreamBatteryInfoMethod = getStreamBatteryInfoMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.BatteryStreamRequest, com.pearlink.app.proto.BatteryUpdate>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamBatteryInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.BatteryStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.BatteryUpdate.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStreamBatteryInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BatteryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatteryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatteryServiceStub>() {
        @java.lang.Override
        public BatteryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatteryServiceStub(channel, callOptions);
        }
      };
    return BatteryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BatteryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatteryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatteryServiceBlockingStub>() {
        @java.lang.Override
        public BatteryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatteryServiceBlockingStub(channel, callOptions);
        }
      };
    return BatteryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BatteryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatteryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatteryServiceFutureStub>() {
        @java.lang.Override
        public BatteryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatteryServiceFutureStub(channel, callOptions);
        }
      };
    return BatteryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void streamBatteryInfo(com.pearlink.app.proto.BatteryStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.BatteryUpdate> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamBatteryInfoMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BatteryService.
   */
  public static abstract class BatteryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BatteryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BatteryService.
   */
  public static final class BatteryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BatteryServiceStub> {
    private BatteryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatteryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatteryServiceStub(channel, callOptions);
    }

    /**
     */
    public void streamBatteryInfo(com.pearlink.app.proto.BatteryStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.BatteryUpdate> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamBatteryInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BatteryService.
   */
  public static final class BatteryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BatteryServiceBlockingStub> {
    private BatteryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatteryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatteryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.BatteryUpdate> streamBatteryInfo(
        com.pearlink.app.proto.BatteryStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamBatteryInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BatteryService.
   */
  public static final class BatteryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BatteryServiceFutureStub> {
    private BatteryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatteryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatteryServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_STREAM_BATTERY_INFO = 0;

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
        case METHODID_STREAM_BATTERY_INFO:
          serviceImpl.streamBatteryInfo((com.pearlink.app.proto.BatteryStreamRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.BatteryUpdate>) responseObserver);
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
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getStreamBatteryInfoMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.BatteryStreamRequest,
              com.pearlink.app.proto.BatteryUpdate>(
                service, METHODID_STREAM_BATTERY_INFO)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (BatteryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getStreamBatteryInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
