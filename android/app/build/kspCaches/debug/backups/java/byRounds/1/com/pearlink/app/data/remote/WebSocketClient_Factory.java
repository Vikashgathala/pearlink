package com.pearlink.app.data.remote;

import com.pearlink.app.data.local.CertificateManager;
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
public final class WebSocketClient_Factory implements Factory<WebSocketClient> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<CertificateManager> certificateManagerProvider;

  public WebSocketClient_Factory(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.certificateManagerProvider = certificateManagerProvider;
  }

  @Override
  public WebSocketClient get() {
    return newInstance(dataStoreProvider.get(), certificateManagerProvider.get());
  }

  public static WebSocketClient_Factory create(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    return new WebSocketClient_Factory(dataStoreProvider, certificateManagerProvider);
  }

  public static WebSocketClient newInstance(PearLinkDataStore dataStore,
      CertificateManager certificateManager) {
    return new WebSocketClient(dataStore, certificateManager);
  }
}
