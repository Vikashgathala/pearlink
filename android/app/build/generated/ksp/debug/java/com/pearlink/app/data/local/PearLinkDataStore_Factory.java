package com.pearlink.app.data.local;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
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
public final class PearLinkDataStore_Factory implements Factory<PearLinkDataStore> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public PearLinkDataStore_Factory(Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public PearLinkDataStore get() {
    return newInstance(dataStoreProvider.get());
  }

  public static PearLinkDataStore_Factory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new PearLinkDataStore_Factory(dataStoreProvider);
  }

  public static PearLinkDataStore newInstance(DataStore<Preferences> dataStore) {
    return new PearLinkDataStore(dataStore);
  }
}
