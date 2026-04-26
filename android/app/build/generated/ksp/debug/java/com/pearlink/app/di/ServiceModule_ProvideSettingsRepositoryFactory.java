package com.pearlink.app.di;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.repository.SettingsRepository;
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
public final class ServiceModule_ProvideSettingsRepositoryFactory implements Factory<SettingsRepository> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  public ServiceModule_ProvideSettingsRepositoryFactory(
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public SettingsRepository get() {
    return provideSettingsRepository(dataStoreProvider.get());
  }

  public static ServiceModule_ProvideSettingsRepositoryFactory create(
      Provider<PearLinkDataStore> dataStoreProvider) {
    return new ServiceModule_ProvideSettingsRepositoryFactory(dataStoreProvider);
  }

  public static SettingsRepository provideSettingsRepository(PearLinkDataStore dataStore) {
    return Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideSettingsRepository(dataStore));
  }
}
