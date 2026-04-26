package com.pearlink.app.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.2)",
    comments = "Source: notifications.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class NotificationServiceGrpc {

  private NotificationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "pearlink.notifications.NotificationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationStreamRequest,
      com.pearlink.app.proto.PhoneNotification> getStreamNotificationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamNotifications",
      requestType = com.pearlink.app.proto.NotificationStreamRequest.class,
      responseType = com.pearlink.app.proto.PhoneNotification.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationStreamRequest,
      com.pearlink.app.proto.PhoneNotification> getStreamNotificationsMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationStreamRequest, com.pearlink.app.proto.PhoneNotification> getStreamNotificationsMethod;
    if ((getStreamNotificationsMethod = NotificationServiceGrpc.getStreamNotificationsMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getStreamNotificationsMethod = NotificationServiceGrpc.getStreamNotificationsMethod) == null) {
          NotificationServiceGrpc.getStreamNotificationsMethod = getStreamNotificationsMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.NotificationStreamRequest, com.pearlink.app.proto.PhoneNotification>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamNotifications"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.NotificationStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.PhoneNotification.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStreamNotificationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationReply,
      com.pearlink.app.proto.NotificationReplyResponse> getReplyToNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReplyToNotification",
      requestType = com.pearlink.app.proto.NotificationReply.class,
      responseType = com.pearlink.app.proto.NotificationReplyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationReply,
      com.pearlink.app.proto.NotificationReplyResponse> getReplyToNotificationMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.NotificationReply, com.pearlink.app.proto.NotificationReplyResponse> getReplyToNotificationMethod;
    if ((getReplyToNotificationMethod = NotificationServiceGrpc.getReplyToNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getReplyToNotificationMethod = NotificationServiceGrpc.getReplyToNotificationMethod) == null) {
          NotificationServiceGrpc.getReplyToNotificationMethod = getReplyToNotificationMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.NotificationReply, com.pearlink.app.proto.NotificationReplyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReplyToNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.NotificationReply.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.NotificationReplyResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getReplyToNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.DismissNotificationRequest,
      com.pearlink.app.proto.DismissNotificationResponse> getDismissNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DismissNotification",
      requestType = com.pearlink.app.proto.DismissNotificationRequest.class,
      responseType = com.pearlink.app.proto.DismissNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.DismissNotificationRequest,
      com.pearlink.app.proto.DismissNotificationResponse> getDismissNotificationMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.DismissNotificationRequest, com.pearlink.app.proto.DismissNotificationResponse> getDismissNotificationMethod;
    if ((getDismissNotificationMethod = NotificationServiceGrpc.getDismissNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getDismissNotificationMethod = NotificationServiceGrpc.getDismissNotificationMethod) == null) {
          NotificationServiceGrpc.getDismissNotificationMethod = getDismissNotificationMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.DismissNotificationRequest, com.pearlink.app.proto.DismissNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DismissNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.DismissNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.DismissNotificationResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getDismissNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.pearlink.app.proto.GetActiveNotificationsRequest,
      com.pearlink.app.proto.GetActiveNotificationsResponse> getGetActiveNotificationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetActiveNotifications",
      requestType = com.pearlink.app.proto.GetActiveNotificationsRequest.class,
      responseType = com.pearlink.app.proto.GetActiveNotificationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.pearlink.app.proto.GetActiveNotificationsRequest,
      com.pearlink.app.proto.GetActiveNotificationsResponse> getGetActiveNotificationsMethod() {
    io.grpc.MethodDescriptor<com.pearlink.app.proto.GetActiveNotificationsRequest, com.pearlink.app.proto.GetActiveNotificationsResponse> getGetActiveNotificationsMethod;
    if ((getGetActiveNotificationsMethod = NotificationServiceGrpc.getGetActiveNotificationsMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getGetActiveNotificationsMethod = NotificationServiceGrpc.getGetActiveNotificationsMethod) == null) {
          NotificationServiceGrpc.getGetActiveNotificationsMethod = getGetActiveNotificationsMethod =
              io.grpc.MethodDescriptor.<com.pearlink.app.proto.GetActiveNotificationsRequest, com.pearlink.app.proto.GetActiveNotificationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetActiveNotifications"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.GetActiveNotificationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.pearlink.app.proto.GetActiveNotificationsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetActiveNotificationsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NotificationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceStub>() {
        @java.lang.Override
        public NotificationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceStub(channel, callOptions);
        }
      };
    return NotificationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NotificationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingStub>() {
        @java.lang.Override
        public NotificationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceBlockingStub(channel, callOptions);
        }
      };
    return NotificationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NotificationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceFutureStub>() {
        @java.lang.Override
        public NotificationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceFutureStub(channel, callOptions);
        }
      };
    return NotificationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void streamNotifications(com.pearlink.app.proto.NotificationStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PhoneNotification> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamNotificationsMethod(), responseObserver);
    }

    /**
     */
    default void replyToNotification(com.pearlink.app.proto.NotificationReply request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.NotificationReplyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReplyToNotificationMethod(), responseObserver);
    }

    /**
     */
    default void dismissNotification(com.pearlink.app.proto.DismissNotificationRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.DismissNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDismissNotificationMethod(), responseObserver);
    }

    /**
     */
    default void getActiveNotifications(com.pearlink.app.proto.GetActiveNotificationsRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.GetActiveNotificationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetActiveNotificationsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service NotificationService.
   */
  public static abstract class NotificationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return NotificationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service NotificationService.
   */
  public static final class NotificationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<NotificationServiceStub> {
    private NotificationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceStub(channel, callOptions);
    }

    /**
     */
    public void streamNotifications(com.pearlink.app.proto.NotificationStreamRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.PhoneNotification> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamNotificationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void replyToNotification(com.pearlink.app.proto.NotificationReply request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.NotificationReplyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReplyToNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void dismissNotification(com.pearlink.app.proto.DismissNotificationRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.DismissNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDismissNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getActiveNotifications(com.pearlink.app.proto.GetActiveNotificationsRequest request,
        io.grpc.stub.StreamObserver<com.pearlink.app.proto.GetActiveNotificationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetActiveNotificationsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service NotificationService.
   */
  public static final class NotificationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<NotificationServiceBlockingStub> {
    private NotificationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.pearlink.app.proto.PhoneNotification> streamNotifications(
        com.pearlink.app.proto.NotificationStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamNotificationsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.NotificationReplyResponse replyToNotification(com.pearlink.app.proto.NotificationReply request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReplyToNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.DismissNotificationResponse dismissNotification(com.pearlink.app.proto.DismissNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDismissNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.pearlink.app.proto.GetActiveNotificationsResponse getActiveNotifications(com.pearlink.app.proto.GetActiveNotificationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetActiveNotificationsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service NotificationService.
   */
  public static final class NotificationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<NotificationServiceFutureStub> {
    private NotificationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.NotificationReplyResponse> replyToNotification(
        com.pearlink.app.proto.NotificationReply request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReplyToNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.DismissNotificationResponse> dismissNotification(
        com.pearlink.app.proto.DismissNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDismissNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.pearlink.app.proto.GetActiveNotificationsResponse> getActiveNotifications(
        com.pearlink.app.proto.GetActiveNotificationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetActiveNotificationsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_STREAM_NOTIFICATIONS = 0;
  private static final int METHODID_REPLY_TO_NOTIFICATION = 1;
  private static final int METHODID_DISMISS_NOTIFICATION = 2;
  private static final int METHODID_GET_ACTIVE_NOTIFICATIONS = 3;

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
        case METHODID_STREAM_NOTIFICATIONS:
          serviceImpl.streamNotifications((com.pearlink.app.proto.NotificationStreamRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.PhoneNotification>) responseObserver);
          break;
        case METHODID_REPLY_TO_NOTIFICATION:
          serviceImpl.replyToNotification((com.pearlink.app.proto.NotificationReply) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.NotificationReplyResponse>) responseObserver);
          break;
        case METHODID_DISMISS_NOTIFICATION:
          serviceImpl.dismissNotification((com.pearlink.app.proto.DismissNotificationRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.DismissNotificationResponse>) responseObserver);
          break;
        case METHODID_GET_ACTIVE_NOTIFICATIONS:
          serviceImpl.getActiveNotifications((com.pearlink.app.proto.GetActiveNotificationsRequest) request,
              (io.grpc.stub.StreamObserver<com.pearlink.app.proto.GetActiveNotificationsResponse>) responseObserver);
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
          getStreamNotificationsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.pearlink.app.proto.NotificationStreamRequest,
              com.pearlink.app.proto.PhoneNotification>(
                service, METHODID_STREAM_NOTIFICATIONS)))
        .addMethod(
          getReplyToNotificationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.NotificationReply,
              com.pearlink.app.proto.NotificationReplyResponse>(
                service, METHODID_REPLY_TO_NOTIFICATION)))
        .addMethod(
          getDismissNotificationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.DismissNotificationRequest,
              com.pearlink.app.proto.DismissNotificationResponse>(
                service, METHODID_DISMISS_NOTIFICATION)))
        .addMethod(
          getGetActiveNotificationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.pearlink.app.proto.GetActiveNotificationsRequest,
              com.pearlink.app.proto.GetActiveNotificationsResponse>(
                service, METHODID_GET_ACTIVE_NOTIFICATIONS)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (NotificationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getStreamNotificationsMethod())
              .addMethod(getReplyToNotificationMethod())
              .addMethod(getDismissNotificationMethod())
              .addMethod(getGetActiveNotificationsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
