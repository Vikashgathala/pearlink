package com.pearlink.app.di;

import com.pearlink.app.data.local.CertificateManager;
import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.WebSocketClient;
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
public final class NetworkModule_ProvideWebSocketClientFactory implements Factory<WebSocketClient> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<CertificateManager> certificateManagerProvider;

  public NetworkModule_ProvideWebSocketClientFactory(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.certificateManagerProvider = certificateManagerProvider;
  }

  @Override
  public WebSocketClient get() {
    return provideWebSocketClient(dataStoreProvider.get(), certificateManagerProvider.get());
  }

  public static NetworkModule_ProvideWebSocketClientFactory create(
      Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    return new NetworkModule_ProvideWebSocketClientFactory(dataStoreProvider, certificateManagerProvider);
  }

  public static WebSocketClient provideWebSocketClient(PearLinkDataStore dataStore,
      CertificateManager certificateManager) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideWebSocketClient(dataStore, certificateManager));
  }
}
