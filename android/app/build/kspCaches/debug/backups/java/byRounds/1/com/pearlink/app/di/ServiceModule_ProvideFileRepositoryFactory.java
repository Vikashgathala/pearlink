package com.pearlink.app.di;

import com.pearlink.app.data.remote.GrpcClient;
import com.pearlink.app.data.repository.FileRepository;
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
public final class ServiceModule_ProvideFileRepositoryFactory implements Factory<FileRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  public ServiceModule_ProvideFileRepositoryFactory(Provider<GrpcClient> grpcClientProvider) {
    this.grpcClientProvider = grpcClientProvider;
  }

  @Override
  public FileRepository get() {
    return provideFileRepository(grpcClientProvider.get());
  }

  public static ServiceModule_ProvideFileRepositoryFactory create(
      Provider<GrpcClient> grpcClientProvider) {
    return new ServiceModule_ProvideFileRepositoryFactory(grpcClientProvider);
  }

  public static FileRepository provideFileRepository(GrpcClient grpcClient) {
    return Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideFileRepository(grpcClient));
  }
}
