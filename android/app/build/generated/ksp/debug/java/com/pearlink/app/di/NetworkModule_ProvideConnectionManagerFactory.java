package com.pearlink.app.di;

import android.content.Context;
import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
import com.pearlink.app.data.remote.GrpcClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class NetworkModule_ProvideConnectionManagerFactory implements Factory<ConnectionManager> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<Context> contextProvider;

  public NetworkModule_ProvideConnectionManagerFactory(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider, Provider<Context> contextProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ConnectionManager get() {
    return provideConnectionManager(grpcClientProvider.get(), dataStoreProvider.get(), contextProvider.get());
  }

  public static NetworkModule_ProvideConnectionManagerFactory create(
      Provider<GrpcClient> grpcClientProvider, Provider<PearLinkDataStore> dataStoreProvider,
      Provider<Context> contextProvider) {
    return new NetworkModule_ProvideConnectionManagerFactory(grpcClientProvider, dataStoreProvider, contextProvider);
  }

  public static ConnectionManager provideConnectionManager(GrpcClient grpcClient,
      PearLinkDataStore dataStore, Context context) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideConnectionManager(grpcClient, dataStore, context));
  }
}
