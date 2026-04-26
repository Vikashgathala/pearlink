package com.pearlink.app.ui.screens.home;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
import com.pearlink.app.data.repository.ConnectionRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ConnectionRepository> connectionRepositoryProvider;

  private final Provider<ConnectionManager> connectionManagerProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public HomeViewModel_Factory(Provider<ConnectionRepository> connectionRepositoryProvider,
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.connectionRepositoryProvider = connectionRepositoryProvider;
    this.connectionManagerProvider = connectionManagerProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(connectionRepositoryProvider.get(), connectionManagerProvider.get(), dataStoreProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<ConnectionRepository> connectionRepositoryProvider,
      Provider<ConnectionManager> connectionManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    return new HomeViewModel_Factory(connectionRepositoryProvider, connectionManagerProvider, dataStoreProvider);
  }

  public static HomeViewModel newInstance(ConnectionRepository connectionRepository,
      ConnectionManager connectionManager, PearLinkDataStore dataStore) {
    return new HomeViewModel(connectionRepository, connectionManager, dataStore);
  }
}
