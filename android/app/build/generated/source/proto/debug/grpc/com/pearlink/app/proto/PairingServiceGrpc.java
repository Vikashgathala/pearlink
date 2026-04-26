package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: pairing.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PairingServiceGrpc {

  private PairingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.pairing.PairingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingRequest,
      com.pearlink.app.proto.PairingChallenge> getInitiatePairingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InitiatePairing",
      requestType = com.pearlink.app.proto.PairingRequest.class,
      responseType = com.pearlink.app.proto.PairingChallenge.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingRequest,
      com.pearlink.app.proto.PairingChallenge> getInitiatePairingMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingRequest, com.pearlink.app.proto.PairingChallenge> getInitiatePairingMethod;
    if ((getInitiatePairingMethod = PairingServiceGrpc.getInitiatePairingMethod) == null) {
      synchronized (PairingServiceGrpc.class) {
        if ((getInitiatePairingMethod = PairingServiceGrpc.getInitiatePairingMethod) == null) {
          PairingServiceGrpc.getInitiatePairingMethod = getInitiatePairingMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.PairingRequest, com.pearlink.app.proto.PairingChallenge>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InitiatePairing"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PairingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PairingChallenge.getDefaultInstance()))
              .build();
        }
      }
    }
    return getInitiatePairingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingChallengeResponse,
      com.pearlink.app.proto.PairingResult> getCompletePairingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CompletePairing",
      requestType = com.pearlink.app.proto.PairingChallengeResponse.class,
      responseType = com.pearlink.app.proto.PairingResult.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingChallengeResponse,
      com.pearlink.app.proto.PairingResult> getCompletePairingMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.PairingChallengeResponse, com.pearlink.app.proto.PairingResult> getCompletePairingMethod;
    if ((getCompletePairingMethod = PairingServiceGrpc.getCompletePairingMethod) == null) {
      synchronized (PairingServiceGrpc.class) {
        if ((getCompletePairingMethod = PairingServiceGrpc.getCompletePairingMethod) == null) {
          PairingServiceGrpc.getCompletePairingMethod = getCompletePairingMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.PairingChallengeResponse, com.pearlink.app.proto.PairingResult>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CompletePairing"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PairingChallengeResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PairingResult.getDefaultInstance()))
              .build();
        }
      }
    }
    return getCompletePairingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.RegisterDeviceRequest,
      com.pearlink.app.proto.PairingResult> getRegisterDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RegisterDevice",
      requestType = com.pearlink.app.proto.RegisterDeviceRequest.class,
      responseType = com.pearlink.app.proto.PairingResult.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.RegisterDeviceRequest,
      com.pearlink.app.proto.PairingResult> getRegisterDeviceMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.RegisterDeviceRequest, com.pearlink.app.proto.PairingResult> getRegisterDeviceMethod;
    if ((getRegisterDeviceMethod = PairingServiceGrpc.getRegisterDeviceMethod) == null) {
      synchronized (PairingServiceGrpc.class) {
        if ((getRegisterDeviceMethod = PairingServiceGrpc.getRegisterDeviceMethod) == null) {
          PairingServiceGrpc.getRegisterDeviceMethod = getRegisterDeviceMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.RegisterDeviceRequest, com.pearlink.app.proto.PairingResult>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RegisterDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.RegisterDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PairingResult.getDefaultInstance()))
              .build();
        }
      }
    }
    return getRegisterDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.HeartbeatRequest,
      com.pearlink.app.proto.HeartbeatResponse> getHeartbeatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Heartbeat",
      requestType = com.pearlink.app.proto.HeartbeatRequest.class,
      responseType = com.pearlink.app.proto.HeartbeatResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.HeartbeatRequest,
      com.pearlink.app.proto.HeartbeatResponse> getHeartbeatMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.HeartbeatRequest, com.pearlink.app.proto.HeartbeatResponse> getHeartbeatMethod;
    if ((getHeartbeatMethod = PairingServiceGrpc.getHeartbeatMethod) == null) {
      synchronized (PairingServiceGrpc.class) {
        if ((getHeartbeatMethod = PairingServiceGrpc.getHeartbeatMethod) == null) {
          PairingServiceGrpc.getHeartbeatMethod = getHeartbeatMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.HeartbeatRequest, com.pearlink.app.proto.HeartbeatResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Heartbeat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.HeartbeatRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.HeartbeatResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getHeartbeatMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PairingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PairingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PairingServiceStub>() {
        @java.lang.Override
        public PairingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PairingServiceStub(channel, callOptions);
        }
      };
    return PairingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PairingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PairingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PairingServiceBlockingStub>() {
        @java.lang.Override
        public PairingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PairingServiceBlockingStub(channel, callOptions);
        }
      };
    return PairingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PairingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PairingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PairingServiceFutureStub>() {
        @java.lang.Override
        public PairingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PairingServiceFutureStub(channel, callOptions);
        }
      };
    return PairingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void initiatePairing(com.pearlink.app.proto.PairingRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingChallenge> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitiatePairingMethod(), responseObserver);
    }

    /**
     */
    default void completePairing(com.pearlink.app.proto.PairingChallengeResponse request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompletePairingMethod(), responseObserver);
    }

    /**
     */
    default void registerDevice(com.pearlink.app.proto.RegisterDeviceRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterDeviceMethod(), responseObserver);
    }

    /**
     */
    default void heartbeat(com.pearlink.app.proto.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHeartbeatMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PairingService.
   */
  public static abstract class PairingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PairingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PairingService.
   */
  public static final class PairingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PairingServiceStub> {
    private PairingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PairingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PairingServiceStub(channel, callOptions);
    }

    /**
     */
    public void initiatePairing(com.pearlink.app.proto.PairingRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingChallenge> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitiatePairingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void completePairing(com.pearlink.app.proto.PairingChallengeResponse request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompletePairingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void registerDevice(com.pearlink.app.proto.RegisterDeviceRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void heartbeat(com.pearlink.app.proto.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PairingService.
   */
  public static final class PairingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PairingServiceBlockingStub> {
    private PairingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PairingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PairingServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.pearlink.app.proto.PairingChallenge initiatePairing(com.pearlink.app.proto.PairingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitiatePairingMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.PairingResult completePairing(com.pearlink.app.proto.PairingChallengeResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompletePairingMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.PairingResult registerDevice(com.pearlink.app.proto.RegisterDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterDeviceMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.HeartbeatResponse heartbeat(com.pearlink.app.proto.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHeartbeatMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PairingService.
   */
  public static final class PairingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PairingServiceFutureStub> {
    private PairingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PairingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PairingServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.PairingChallenge> initiatePairing(
        com.pearlink.app.proto.PairingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitiatePairingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.PairingResult> completePairing(
        com.pearlink.app.proto.PairingChallengeResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompletePairingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.PairingResult> registerDevice(
        com.pearlink.app.proto.RegisterDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterDeviceMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.HeartbeatResponse> heartbeat(
        com.pearlink.app.proto.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INITIATE_PAIRING = 0;
  private static final int METHODID_COMPLETE_PAIRING = 1;
  private static final int METHODID_REGISTER_DEVICE = 2;
  private static final int METHODID_HEARTBEAT = 3;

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
        case METHODID_INITIATE_PAIRING:
          serviceImpl.initiatePairing((com.pearlink.app.proto.PairingRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingChallenge>) responseObserver);
          break;
        case METHODID_COMPLETE_PAIRING:
          serviceImpl.completePairing((com.pearlink.app.proto.PairingChallengeResponse) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult>) responseObserver);
          break;
        case METHODID_REGISTER_DEVICE:
          serviceImpl.registerDevice((com.pearlink.app.proto.RegisterDeviceRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.PairingResult>) responseObserver);
          break;
        case METHODID_HEARTBEAT:
          serviceImpl.heartbeat((com.pearlink.app.proto.HeartbeatRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.HeartbeatResponse>) responseObserver);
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
          getInitiatePairingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.PairingRequest,
              com.pearlink.app.proto.PairingChallenge>(
                service, METHODID_INITIATE_PAIRING)))
        .addMethod(
          getCompletePairingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.PairingChallengeResponse,
              com.pearlink.app.proto.PairingResult>(
                service, METHODID_COMPLETE_PAIRING)))
        .addMethod(
          getRegisterDeviceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.RegisterDeviceRequest,
              com.pearlink.app.proto.PairingResult>(
                service, METHODID_REGISTER_DEVICE)))
        .addMethod(
          getHeartbeatMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.HeartbeatRequest,
              com.pearlink.app.proto.HeartbeatResponse>(
                service, METHODID_HEARTBEAT)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (PairingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getInitiatePairingMethod())
              .addMethod(getCompletePairingMethod())
              .addMethod(getRegisterDeviceMethod())
              .addMethod(getHeartbeatMethod())
              .build();
        }
      }
    }
    return result;
  }
}
