package com.pearlink.app.di;

import com.pearlink.app.data.remote.GrpcClient;
import com.pearlink.app.data.repository.NotificationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class ServiceModule_ProvideNotificationRepositoryFactory implements Factory<NotificationRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  public ServiceModule_ProvideNotificationRepositoryFactory(
      Provider<GrpcClient> grpcClientProvider) {
    this.grpcClientProvider = grpcClientProvider;
  }

  @Override
  public NotificationRepository get() {
    return provideNotificationRepository(grpcClientProvider.get());
  }

  public static ServiceModule_ProvideNotificationRepositoryFactory create(
      Provider<GrpcClient> grpcClientProvider) {
    return new ServiceModule_ProvideNotificationRepositoryFactory(grpcClientProvider);
  }

  public static NotificationRepository provideNotificationRepository(GrpcClient grpcClient) {
    return Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideNotificationRepository(grpcClient));
  }
}
