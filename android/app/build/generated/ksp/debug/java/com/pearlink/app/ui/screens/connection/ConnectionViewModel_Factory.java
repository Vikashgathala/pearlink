package com.pearlink.app.ui.screens.connection;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
import com.pearlink.app.data.remote.GrpcClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ConnectionViewModel_Factory implements Factory<ConnectionViewModel> {
  private final Provider<ConnectionManager> connectionManagerProvider;

  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public ConnectionViewModel_Factory(Provider<ConnectionManager> connectionManagerProvider,
      Provider<GrpcClient> grpcClientProvider, Provider<PearLinkDataStore> dataStoreProvider) {
    this.connectionManagerProvider = connectionManagerProvider;
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public ConnectionViewModel get() {
    return newInstance(connectionManagerProvider.get(), grpcClientProvider.get(), dataStoreProvider.get());
  }

  public static ConnectionViewModel_Factory create(
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<GrpcClient> grpcClientProvider, Provider<PearLinkDataStore> dataStoreProvider) {
    return new ConnectionViewModel_Factory(connectionManagerProvider, grpcClientProvider, dataStoreProvider);
  }

  public static ConnectionViewModel newInstance(ConnectionManager connectionManager,
      GrpcClient grpcClient, PearLinkDataStore dataStore) {
    return new ConnectionViewModel(connectionManager, grpcClient, dataStore);
  }
}
