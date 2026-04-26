package com.pearlink.app.data.repository;

import com.pearlink.app.data.remote.GrpcClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class NotificationRepository_Factory implements Factory<NotificationRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  public NotificationRepository_Factory(Provider<GrpcClient> grpcClientProvider) {
    this.grpcClientProvider = grpcClientProvider;
  }

  @Override
  public NotificationRepository get() {
    return newInstance(grpcClientProvider.get());
  }

  public static NotificationRepository_Factory create(Provider<GrpcClient> grpcClientProvider) {
    return new NotificationRepository_Factory(grpcClientProvider);
  }

  public static NotificationRepository newInstance(GrpcClient grpcClient) {
    return new NotificationRepository(grpcClient);
  }
}
