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
public final class FileRepository_Factory implements Factory<FileRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  public FileRepository_Factory(Provider<GrpcClient> grpcClientProvider) {
    this.grpcClientProvider = grpcClientProvider;
  }

  @Override
  public FileRepository get() {
    return newInstance(grpcClientProvider.get());
  }

  public static FileRepository_Factory create(Provider<GrpcClient> grpcClientProvider) {
    return new FileRepository_Factory(grpcClientProvider);
  }

  public static FileRepository newInstance(GrpcClient grpcClient) {
    return new FileRepository(grpcClient);
  }
}
