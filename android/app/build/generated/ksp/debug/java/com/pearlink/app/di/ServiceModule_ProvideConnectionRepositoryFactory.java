package com.pearlink.app.di;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
import com.pearlink.app.data.repository.ConnectionRepository;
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
public final class ServiceModule_ProvideConnectionRepositoryFactory implements Factory<ConnectionRepository> {
  private final Provider<ConnectionManager> connectionManagerProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public ServiceModule_ProvideConnectionRepositoryFactory(
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.connectionManagerProvider = connectionManagerProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public ConnectionRepository get() {
    return provideConnectionRepository(connectionManagerProvider.get(), dataStoreProvider.get());
  }

  public static ServiceModule_ProvideConnectionRepositoryFactory create(
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    return new ServiceModule_ProvideConnectionRepositoryFactory(connectionManagerProvider, dataStoreProvider);
  }

  public static ConnectionRepository provideConnectionRepository(
      ConnectionManager connectionManager, PearLinkDataStore dataStore) {
    return Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideConnectionRepository(connectionManager, dataStore));
  }
}
