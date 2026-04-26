package com.pearlink.app.di;

import android.content.Context;
import com.pearlink.app.data.remote.GrpcClient;
import com.pearlink.app.data.repository.ClipboardRepository;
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
public final class ServiceModule_ProvideClipboardRepositoryFactory implements Factory<ClipboardRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<Context> contextProvider;

  public ServiceModule_ProvideClipboardRepositoryFactory(Provider<GrpcClient> grpcClientProvider,
      Provider<Context> contextProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ClipboardRepository get() {
    return provideClipboardRepository(grpcClientProvider.get(), contextProvider.get());
  }

  public static ServiceModule_ProvideClipboardRepositoryFactory create(
      Provider<GrpcClient> grpcClientProvider, Provider<Context> contextProvider) {
    return new ServiceModule_ProvideClipboardRepositoryFactory(grpcClientProvider, contextProvider);
  }

  public static ClipboardRepository provideClipboardRepository(GrpcClient grpcClient,
      Context context) {
    return Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideClipboardRepository(grpcClient, context));
  }
}
