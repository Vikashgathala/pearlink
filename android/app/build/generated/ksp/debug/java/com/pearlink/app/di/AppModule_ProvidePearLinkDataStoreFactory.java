package com.pearlink.app.di;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.pearlink.app.data.local.PearLinkDataStore;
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
public final class AppModule_ProvidePearLinkDataStoreFactory implements Factory<PearLinkDataStore> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public AppModule_ProvidePearLinkDataStoreFactory(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public PearLinkDataStore get() {
    return providePearLinkDataStore(dataStoreProvider.get());
  }

  public static AppModule_ProvidePearLinkDataStoreFactory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new AppModule_ProvidePearLinkDataStoreFactory(dataStoreProvider);
  }

  public static PearLinkDataStore providePearLinkDataStore(DataStore<Preferences> dataStore) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePearLinkDataStore(dataStore));
  }
}
