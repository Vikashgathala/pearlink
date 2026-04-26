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
public final class GrpcClient_Factory implements Factory<GrpcClient> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<CertificateManager> certificateManagerProvider;

  public GrpcClient_Factory(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.certificateManagerProvider = certificateManagerProvider;
  }

  @Override
  public GrpcClient get() {
    return newInstance(dataStoreProvider.get(), certificateManagerProvider.get());
  }

  public static GrpcClient_Factory create(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    return new GrpcClient_Factory(dataStoreProvider, certificateManagerProvider);
  }

  public static GrpcClient newInstance(PearLinkDataStore dataStore,
      CertificateManager certificateManager) {
    return new GrpcClient(dataStore, certificateManager);
  }
}
