package com.pearlink.app.data.remote;

import android.content.Context;
import com.pearlink.app.data.local.PearLinkDataStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ConnectionManager_Factory implements Factory<ConnectionManager> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<Context> contextProvider;

  public ConnectionManager_Factory(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider, Provider<Context> contextProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ConnectionManager get() {
    return newInstance(grpcClientProvider.get(), dataStoreProvider.get(), contextProvider.get());
  }

  public static ConnectionManager_Factory create(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider, Provider<Context> contextProvider) {
    return new ConnectionManager_Factory(grpcClientProvider, dataStoreProvider, contextProvider);
  }

  public static ConnectionManager newInstance(GrpcClient grpcClient, PearLinkDataStore dataStore,
      Context context) {
    return new ConnectionManager(grpcClient, dataStore, context);
  }
}
