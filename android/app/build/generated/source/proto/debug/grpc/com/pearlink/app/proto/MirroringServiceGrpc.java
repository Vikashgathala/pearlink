package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: mirroring.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MirroringServiceGrpc {

  private MirroringServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.mirroring.MirroringService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.StartMirroringRequest,
      com.pearlink.app.proto.StartMirroringResponse> getStartMirroringMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartMirroring",
      requestType = com.pearlink.app.proto.StartMirroringRequest.class,
      responseType = com.pearlink.app.proto.StartMirroringResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.StartMirroringRequest,
      com.pearlink.app.proto.StartMirroringResponse> getStartMirroringMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.StartMirroringRequest, com.pearlink.app.proto.StartMirroringResponse> getStartMirroringMethod;
    if ((getStartMirroringMethod = MirroringServiceGrpc.getStartMirroringMethod) == null) {
      synchronized (MirroringServiceGrpc.class) {
        if ((getStartMirroringMethod = MirroringServiceGrpc.getStartMirroringMethod) == null) {
          MirroringServiceGrpc.getStartMirroringMethod = getStartMirroringMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.StartMirroringRequest, com.pearlink.app.proto.StartMirroringResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartMirroring"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.StartMirroringRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.StartMirroringResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStartMirroringMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.StopMirroringRequest,
      com.pearlink.app.proto.StopMirroringResponse> getStopMirroringMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StopMirroring",
      requestType = com.pearlink.app.proto.StopMirroringRequest.class,
      responseType = com.pearlink.app.proto.StopMirroringResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.StopMirroringRequest,
      com.pearlink.app.proto.StopMirroringResponse> getStopMirroringMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.StopMirroringRequest, com.pearlink.app.proto.StopMirroringResponse> getStopMirroringMethod;
    if ((getStopMirroringMethod = MirroringServiceGrpc.getStopMirroringMethod) == null) {
      synchronized (MirroringServiceGrpc.class) {
        if ((getStopMirroringMethod = MirroringServiceGrpc.getStopMirroringMethod) == null) {
          MirroringServiceGrpc.getStopMirroringMethod = getStopMirroringMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.StopMirroringRequest, com.pearlink.app.proto.StopMirroringResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StopMirroring"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.StopMirroringRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.StopMirroringResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStopMirroringMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.VideoStreamRequest,
      com.pearlink.app.proto.VideoFrame> getVideoStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VideoStream",
      requestType = com.pearlink.app.proto.VideoStreamRequest.class,
      responseType = com.pearlink.app.proto.VideoFrame.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.VideoStreamRequest,
      com.pearlink.app.proto.VideoFrame> getVideoStreamMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.VideoStreamRequest, com.pearlink.app.proto.VideoFrame> getVideoStreamMethod;
    if ((getVideoStreamMethod = MirroringServiceGrpc.getVideoStreamMethod) == null) {
      synchronized (MirroringServiceGrpc.class) {
        if ((getVideoStreamMethod = MirroringServiceGrpc.getVideoStreamMethod) == null) {
          MirroringServiceGrpc.getVideoStreamMethod = getVideoStreamMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.VideoStreamRequest, com.pearlink.app.proto.VideoFrame>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VideoStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.VideoStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.VideoFrame.getDefaultInstance()))
              .build();
        }
      }
    }
    return getVideoStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.InputEvent,
      com.pearlink.app.proto.InputEventResponse> getSendInputEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendInputEvent",
      requestType = com.pearlink.app.proto.InputEvent.class,
      responseType = com.pearlink.app.proto.InputEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.InputEvent,
      com.pearlink.app.proto.InputEventResponse> getSendInputEventMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.InputEvent, com.pearlink.app.proto.InputEventResponse> getSendInputEventMethod;
    if ((getSendInputEventMethod = MirroringServiceGrpc.getSendInputEventMethod) == null) {
      synchronized (MirroringServiceGrpc.class) {
        if ((getSendInputEventMethod = MirroringServiceGrpc.getSendInputEventMethod) == null) {
          MirroringServiceGrpc.getSendInputEventMethod = getSendInputEventMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.InputEvent, com.pearlink.app.proto.InputEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendInputEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.InputEvent.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.InputEventResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getSendInputEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.ScreenInfoRequest,
      com.pearlink.app.proto.ScreenInfo> getGetScreenInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetScreenInfo",
      requestType = com.pearlink.app.proto.ScreenInfoRequest.class,
      responseType = com.pearlink.app.proto.ScreenInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.ScreenInfoRequest,
      com.pearlink.app.proto.ScreenInfo> getGetScreenInfoMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.ScreenInfoRequest, com.pearlink.app.proto.ScreenInfo> getGetScreenInfoMethod;
    if ((getGetScreenInfoMethod = MirroringServiceGrpc.getGetScreenInfoMethod) == null) {
      synchronized (MirroringServiceGrpc.class) {
        if ((getGetScreenInfoMethod = MirroringServiceGrpc.getGetScreenInfoMethod) == null) {
          MirroringServiceGrpc.getGetScreenInfoMethod = getGetScreenInfoMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.ScreenInfoRequest, com.pearlink.app.proto.ScreenInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetScreenInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ScreenInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.ScreenInfo.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetScreenInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MirroringServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MirroringServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MirroringServiceStub>() {
        @java.lang.Override
        public MirroringServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MirroringServiceStub(channel, callOptions);
        }
      };
    return MirroringServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MirroringServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MirroringServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MirroringServiceBlockingStub>() {
        @java.lang.Override
        public MirroringServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MirroringServiceBlockingStub(channel, callOptions);
        }
      };
    return MirroringServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MirroringServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MirroringServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MirroringServiceFutureStub>() {
        @java.lang.Override
        public MirroringServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MirroringServiceFutureStub(channel, callOptions);
        }
      };
    return MirroringServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void startMirroring(com.pearlink.app.proto.StartMirroringRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.StartMirroringResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartMirroringMethod(), responseObserver);
    }

    /**
     */
    default void stopMirroring(com.pearlink.app.proto.StopMirroringRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.StopMirroringResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMirroringMethod(), responseObserver);
    }

    /**
     */
    default void videoStream(com.pearlink.app.proto.VideoStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.VideoFrame> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVideoStreamMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.pearlink.app.proto.InputEvent> sendInputEvent(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.InputEventResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSendInputEventMethod(), responseObserver);
    }

    /**
     */
    default void getScreenInfo(com.pearlink.app.proto.ScreenInfoRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ScreenInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetScreenInfoMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service MirroringService.
   */
  public static abstract class MirroringServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return MirroringServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service MirroringService.
   */
  public static final class MirroringServiceStub
      extends io.grpc.stub.AbstractAsyncStub<MirroringServiceStub> {
    private MirroringServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MirroringServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MirroringServiceStub(channel, callOptions);
    }

    /**
     */
    public void startMirroring(com.pearlink.app.proto.StartMirroringRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.StartMirroringResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartMirroringMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void stopMirroring(com.pearlink.app.proto.StopMirroringRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.StopMirroringResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopMirroringMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void videoStream(com.pearlink.app.proto.VideoStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.VideoFrame> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getVideoStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.pearlink.app.proto.InputEvent> sendInputEvent(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.InputEventResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getSendInputEventMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void getScreenInfo(com.pearlink.app.proto.ScreenInfoRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.ScreenInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetScreenInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service MirroringService.
   */
  public static final class MirroringServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<MirroringServiceBlockingStub> {
    private MirroringServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MirroringServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MirroringServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.pearlink.app.proto.StartMirroringResponse startMirroring(com.pearlink.app.proto.StartMirroringRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartMirroringMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.StopMirroringResponse stopMirroring(com.pearlink.app.proto.StopMirroringRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopMirroringMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.VideoFrame> videoStream(
        com.pearlink.app.proto.VideoStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getVideoStreamMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.ScreenInfo getScreenInfo(com.pearlink.app.proto.ScreenInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetScreenInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MirroringService.
   */
  public static final class MirroringServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<MirroringServiceFutureStub> {
    private MirroringServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MirroringServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MirroringServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.StartMirroringResponse> startMirroring(
        com.pearlink.app.proto.StartMirroringRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartMirroringMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.StopMirroringResponse> stopMirroring(
        com.pearlink.app.proto.StopMirroringRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopMirroringMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.ScreenInfo> getScreenInfo(
        com.pearlink.app.proto.ScreenInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetScreenInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_START_MIRRORING = 0;
  private static final int METHODID_STOP_MIRRORING = 1;
  private static final int METHODID_VIDEO_STREAM = 2;
  private static final int METHODID_GET_SCREEN_INFO = 3;
  private static final int METHODID_SEND_INPUT_EVENT = 4;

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
        case METHODID_START_MIRRORING:
          serviceImpl.startMirroring((com.pearlink.app.proto.StartMirroringRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.StartMirroringResponse>) responseObserver);
          break;
        case METHODID_STOP_MIRRORING:
          serviceImpl.stopMirroring((com.pearlink.app.proto.StopMirroringRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.StopMirroringResponse>) responseObserver);
          break;
        case METHODID_VIDEO_STREAM:
          serviceImpl.videoStream((com.pearlink.app.proto.VideoStreamRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.VideoFrame>) responseObserver);
          break;
        case METHODID_GET_SCREEN_INFO:
          serviceImpl.getScreenInfo((com.pearlink.app.proto.ScreenInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.ScreenInfo>) responseObserver);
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
        case METHODID_SEND_INPUT_EVENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.sendInputEvent(
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.InputEventResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getStartMirroringMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.StartMirroringRequest,
              com.pearlink.app.proto.StartMirroringResponse>(
                service, METHODID_START_MIRRORING)))
        .addMethod(
          getStopMirroringMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.StopMirroringRequest,
              com.pearlink.app.proto.StopMirroringResponse>(
                service, METHODID_STOP_MIRRORING)))
        .addMethod(
          getVideoStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.VideoStreamRequest,
              com.pearlink.app.proto.VideoFrame>(
                service, METHODID_VIDEO_STREAM)))
        .addMethod(
          getSendInputEventMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.InputEvent,
              com.pearlink.app.proto.InputEventResponse>(
                service, METHODID_SEND_INPUT_EVENT)))
        .addMethod(
          getGetScreenInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.ScreenInfoRequest,
              com.pearlink.app.proto.ScreenInfo>(
                service, METHODID_GET_SCREEN_INFO)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (MirroringServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getStartMirroringMethod())
              .addMethod(getStopMirroringMethod())
              .addMethod(getVideoStreamMethod())
              .addMethod(getSendInputEventMethod())
              .addMethod(getGetScreenInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
