package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: calls.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CallServiceGrpc {

  private CallServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.calls.CallService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.CallStreamRequest,
      com.pearlink.app.proto.CallEvent> getStreamCallEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamCallEvents",
      requestType = com.pearlink.app.proto.CallStreamRequest.class,
      responseType = com.pearlink.app.proto.CallEvent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.CallStreamRequest,
      com.pearlink.app.proto.CallEvent> getStreamCallEventsMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.CallStreamRequest, com.pearlink.app.proto.CallEvent> getStreamCallEventsMethod;
    if ((getStreamCallEventsMethod = CallServiceGrpc.getStreamCallEventsMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getStreamCallEventsMethod = CallServiceGrpc.getStreamCallEventsMethod) == null) {
          CallServiceGrpc.getStreamCallEventsMethod = getStreamCallEventsMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.CallStreamRequest, com.pearlink.app.proto.CallEvent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamCallEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallEvent.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStreamCallEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.AnswerCallRequest,
      com.pearlink.app.proto.CallActionResponse> getAnswerCallMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AnswerCall",
      requestType = com.pearlink.app.proto.AnswerCallRequest.class,
      responseType = com.pearlink.app.proto.CallActionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.AnswerCallRequest,
      com.pearlink.app.proto.CallActionResponse> getAnswerCallMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.AnswerCallRequest, com.pearlink.app.proto.CallActionResponse> getAnswerCallMethod;
    if ((getAnswerCallMethod = CallServiceGrpc.getAnswerCallMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getAnswerCallMethod = CallServiceGrpc.getAnswerCallMethod) == null) {
          CallServiceGrpc.getAnswerCallMethod = getAnswerCallMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.AnswerCallRequest, com.pearlink.app.proto.CallActionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AnswerCall"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.AnswerCallRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallActionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getAnswerCallMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.RejectCallRequest,
      com.pearlink.app.proto.CallActionResponse> getRejectCallMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RejectCall",
      requestType = com.pearlink.app.proto.RejectCallRequest.class,
      responseType = com.pearlink.app.proto.CallActionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.RejectCallRequest,
      com.pearlink.app.proto.CallActionResponse> getRejectCallMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.RejectCallRequest, com.pearlink.app.proto.CallActionResponse> getRejectCallMethod;
    if ((getRejectCallMethod = CallServiceGrpc.getRejectCallMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getRejectCallMethod = CallServiceGrpc.getRejectCallMethod) == null) {
          CallServiceGrpc.getRejectCallMethod = getRejectCallMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.RejectCallRequest, com.pearlink.app.proto.CallActionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RejectCall"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.RejectCallRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallActionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getRejectCallMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.EndCallRequest,
      com.pearlink.app.proto.CallActionResponse> getEndCallMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EndCall",
      requestType = com.pearlink.app.proto.EndCallRequest.class,
      responseType = com.pearlink.app.proto.CallActionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.EndCallRequest,
      com.pearlink.app.proto.CallActionResponse> getEndCallMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.EndCallRequest, com.pearlink.app.proto.CallActionResponse> getEndCallMethod;
    if ((getEndCallMethod = CallServiceGrpc.getEndCallMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getEndCallMethod = CallServiceGrpc.getEndCallMethod) == null) {
          CallServiceGrpc.getEndCallMethod = getEndCallMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.EndCallRequest, com.pearlink.app.proto.CallActionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EndCall"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.EndCallRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallActionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getEndCallMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.DialNumberRequest,
      com.pearlink.app.proto.CallActionResponse> getDialNumberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DialNumber",
      requestType = com.pearlink.app.proto.DialNumberRequest.class,
      responseType = com.pearlink.app.proto.CallActionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.DialNumberRequest,
      com.pearlink.app.proto.CallActionResponse> getDialNumberMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.DialNumberRequest, com.pearlink.app.proto.CallActionResponse> getDialNumberMethod;
    if ((getDialNumberMethod = CallServiceGrpc.getDialNumberMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getDialNumberMethod = CallServiceGrpc.getDialNumberMethod) == null) {
          CallServiceGrpc.getDialNumberMethod = getDialNumberMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.DialNumberRequest, com.pearlink.app.proto.CallActionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DialNumber"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.DialNumberRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallActionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getDialNumberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.AudioChunk,
      com.pearlink.app.proto.AudioChunk> getAudioStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AudioStream",
      requestType = com.pearlink.app.proto.AudioChunk.class,
      responseType = com.pearlink.app.proto.AudioChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.AudioChunk,
      com.pearlink.app.proto.AudioChunk> getAudioStreamMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.AudioChunk, com.pearlink.app.proto.AudioChunk> getAudioStreamMethod;
    if ((getAudioStreamMethod = CallServiceGrpc.getAudioStreamMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getAudioStreamMethod = CallServiceGrpc.getAudioStreamMethod) == null) {
          CallServiceGrpc.getAudioStreamMethod = getAudioStreamMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.AudioChunk, com.pearlink.app.proto.AudioChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AudioStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.AudioChunk.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.AudioChunk.getDefaultInstance()))
              .build();
        }
      }
    }
    return getAudioStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.SetMuteRequest,
      com.pearlink.app.proto.CallActionResponse> getSetMuteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMute",
      requestType = com.pearlink.app.proto.SetMuteRequest.class,
      responseType = com.pearlink.app.proto.CallActionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.SetMuteRequest,
      com.pearlink.app.proto.CallActionResponse> getSetMuteMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.SetMuteRequest, com.pearlink.app.proto.CallActionResponse> getSetMuteMethod;
    if ((getSetMuteMethod = CallServiceGrpc.getSetMuteMethod) == null) {
      synchronized (CallServiceGrpc.class) {
        if ((getSetMuteMethod = CallServiceGrpc.getSetMuteMethod) == null) {
          CallServiceGrpc.getSetMuteMethod = getSetMuteMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.SetMuteRequest, com.pearlink.app.proto.CallActionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMute"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.SetMuteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.CallActionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getSetMuteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CallServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CallServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CallServiceStub>() {
        @java.lang.Override
        public CallServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CallServiceStub(channel, callOptions);
        }
      };
    return CallServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CallServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CallServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CallServiceBlockingStub>() {
        @java.lang.Override
        public CallServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CallServiceBlockingStub(channel, callOptions);
        }
      };
    return CallServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CallServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CallServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CallServiceFutureStub>() {
        @java.lang.Override
        public CallServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CallServiceFutureStub(channel, callOptions);
        }
      };
    return CallServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void streamCallEvents(com.pearlink.app.proto.CallStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallEvent> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamCallEventsMethod(), responseObserver);
    }

    /**
     */
    default void answerCall(com.pearlink.app.proto.AnswerCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAnswerCallMethod(), responseObserver);
    }

    /**
     */
    default void rejectCall(com.pearlink.app.proto.RejectCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRejectCallMethod(), responseObserver);
    }

    /**
     */
    default void endCall(com.pearlink.app.proto.EndCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEndCallMethod(), responseObserver);
    }

    /**
     */
    default void dialNumber(com.pearlink.app.proto.DialNumberRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDialNumberMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.pearlink.app.proto.AudioChunk> audioStream(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.AudioChunk> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getAudioStreamMethod(), responseObserver);
    }

    /**
     */
    default void setMute(com.pearlink.app.proto.SetMuteRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMuteMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CallService.
   */
  public static abstract class CallServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CallServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CallService.
   */
  public static final class CallServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CallServiceStub> {
    private CallServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CallServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CallServiceStub(channel, callOptions);
    }

    /**
     */
    public void streamCallEvents(com.pearlink.app.proto.CallStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallEvent> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamCallEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void answerCall(com.pearlink.app.proto.AnswerCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAnswerCallMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void rejectCall(com.pearlink.app.proto.RejectCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRejectCallMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void endCall(com.pearlink.app.proto.EndCallRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEndCallMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void dialNumber(com.pearlink.app.proto.DialNumberRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDialNumberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.pearlink.app.proto.AudioChunk> audioStream(
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.AudioChunk> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getAudioStreamMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void setMute(com.pearlink.app.proto.SetMuteRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CallService.
   */
  public static final class CallServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CallServiceBlockingStub> {
    private CallServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CallServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CallServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.CallEvent> streamCallEvents(
        com.pearlink.app.proto.CallStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamCallEventsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CallActionResponse answerCall(com.pearlink.app.proto.AnswerCallRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAnswerCallMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CallActionResponse rejectCall(com.pearlink.app.proto.RejectCallRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRejectCallMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CallActionResponse endCall(com.pearlink.app.proto.EndCallRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEndCallMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CallActionResponse dialNumber(com.pearlink.app.proto.DialNumberRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDialNumberMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.CallActionResponse setMute(com.pearlink.app.proto.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMuteMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CallService.
   */
  public static final class CallServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CallServiceFutureStub> {
    private CallServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CallServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CallServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CallActionResponse> answerCall(
        com.pearlink.app.proto.AnswerCallRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAnswerCallMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CallActionResponse> rejectCall(
        com.pearlink.app.proto.RejectCallRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRejectCallMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CallActionResponse> endCall(
        com.pearlink.app.proto.EndCallRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEndCallMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CallActionResponse> dialNumber(
        com.pearlink.app.proto.DialNumberRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDialNumberMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.CallActionResponse> setMute(
        com.pearlink.app.proto.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_STREAM_CALL_EVENTS = 0;
  private static final int METHODID_ANSWER_CALL = 1;
  private static final int METHODID_REJECT_CALL = 2;
  private static final int METHODID_END_CALL = 3;
  private static final int METHODID_DIAL_NUMBER = 4;
  private static final int METHODID_SET_MUTE = 5;
  private static final int METHODID_AUDIO_STREAM = 6;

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
        case METHODID_STREAM_CALL_EVENTS:
          serviceImpl.streamCallEvents((com.pearlink.app.proto.CallStreamRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallEvent>) responseObserver);
          break;
        case METHODID_ANSWER_CALL:
          serviceImpl.answerCall((com.pearlink.app.proto.AnswerCallRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse>) responseObserver);
          break;
        case METHODID_REJECT_CALL:
          serviceImpl.rejectCall((com.pearlink.app.proto.RejectCallRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse>) responseObserver);
          break;
        case METHODID_END_CALL:
          serviceImpl.endCall((com.pearlink.app.proto.EndCallRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse>) responseObserver);
          break;
        case METHODID_DIAL_NUMBER:
          serviceImpl.dialNumber((com.pearlink.app.proto.DialNumberRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse>) responseObserver);
          break;
        case METHODID_SET_MUTE:
          serviceImpl.setMute((com.pearlink.app.proto.SetMuteRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.CallActionResponse>) responseObserver);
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
        case METHODID_AUDIO_STREAM:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.audioStream(
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.AudioChunk>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getStreamCallEventsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.CallStreamRequest,
              com.pearlink.app.proto.CallEvent>(
                service, METHODID_STREAM_CALL_EVENTS)))
        .addMethod(
          getAnswerCallMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.AnswerCallRequest,
              com.pearlink.app.proto.CallActionResponse>(
                service, METHODID_ANSWER_CALL)))
        .addMethod(
          getRejectCallMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.RejectCallRequest,
              com.pearlink.app.proto.CallActionResponse>(
                service, METHODID_REJECT_CALL)))
        .addMethod(
          getEndCallMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.EndCallRequest,
              com.pearlink.app.proto.CallActionResponse>(
                service, METHODID_END_CALL)))
        .addMethod(
          getDialNumberMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.DialNumberRequest,
              com.pearlink.app.proto.CallActionResponse>(
                service, METHODID_DIAL_NUMBER)))
        .addMethod(
          getAudioStreamMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.AudioChunk,
              com.pearlink.app.proto.AudioChunk>(
                service, METHODID_AUDIO_STREAM)))
        .addMethod(
          getSetMuteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.SetMuteRequest,
              com.pearlink.app.proto.CallActionResponse>(
                service, METHODID_SET_MUTE)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CallServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getStreamCallEventsMethod())
              .addMethod(getAnswerCallMethod())
              .addMethod(getRejectCallMethod())
              .addMethod(getEndCallMethod())
              .addMethod(getDialNumberMethod())
              .addMethod(getAudioStreamMethod())
              .addMethod(getSetMuteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
