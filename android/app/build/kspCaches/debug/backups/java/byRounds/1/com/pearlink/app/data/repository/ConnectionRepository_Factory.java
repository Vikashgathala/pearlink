package com.pearlink.app.data.repository;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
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
public final class ConnectionRepository_Factory implements Factory<ConnectionRepository> {
  private final Provider<ConnectionManager> connectionManagerProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public ConnectionRepository_Factory(Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.connectionManagerProvider = connectionManagerProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public ConnectionRepository get() {
    return newInstance(connectionManagerProvider.get(), dataStoreProvider.get());
  }

  public static ConnectionRepository_Factory create(
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    return new ConnectionRepository_Factory(connectionManagerProvider, dataStoreProvider);
  }

  public static ConnectionRepository newInstance(ConnectionManager connectionManager,
      PearLinkDataStore dataStore) {
    return new ConnectionRepository(connectionManager, dataStore);
  }
}
