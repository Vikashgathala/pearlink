package com.pearlink.app.data.repository;

import android.content.Context;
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
public final class ClipboardRepository_Factory implements Factory<ClipboardRepository> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<Context> contextProvider;

  public ClipboardRepository_Factory(Provider<GrpcClient> grpcClientProvider,
      Provider<Context> contextProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ClipboardRepository get() {
    return newInstance(grpcClientProvider.get(), contextProvider.get());
  }

  public static ClipboardRepository_Factory create(Provider<GrpcClient> grpcClientProvider,
      Provider<Context> contextProvider) {
    return new ClipboardRepository_Factory(grpcClientProvider, contextProvider);
  }

  public static ClipboardRepository newInstance(GrpcClient grpcClient, Context context) {
    return new ClipboardRepository(grpcClient, context);
  }
}
