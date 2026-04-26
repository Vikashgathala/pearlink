package com.pearlink.app.ui.screens.splash;

import com.pearlink.app.data.local.PearLinkDataStore;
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
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  public SplashViewModel_Factory(Provider<PearLinkDataStore> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(dataStoreProvider.get());
  }

  public static SplashViewModel_Factory create(Provider<PearLinkDataStore> dataStoreProvider) {
    return new SplashViewModel_Factory(dataStoreProvider);
  }

  public static SplashViewModel newInstance(PearLinkDataStore dataStore) {
    return new SplashViewModel(dataStore);
  }
}
