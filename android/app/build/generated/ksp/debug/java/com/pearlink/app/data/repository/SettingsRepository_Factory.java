package com.pearlink.app.data.repository;

import com.pearlink.app.data.local.PearLinkDataStore;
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
public final class SettingsRepository_Factory implements Factory<SettingsRepository> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  public SettingsRepository_Factory(Provider<PearLinkDataStore> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public SettingsRepository get() {
    return newInstance(dataStoreProvider.get());
  }

  public static SettingsRepository_Factory create(Provider<PearLinkDataStore> dataStoreProvider) {
    return new SettingsRepository_Factory(dataStoreProvider);
  }

  public static SettingsRepository newInstance(PearLinkDataStore dataStore) {
    return new SettingsRepository(dataStore);
  }
}
