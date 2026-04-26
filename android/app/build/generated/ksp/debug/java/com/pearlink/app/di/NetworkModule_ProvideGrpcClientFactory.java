package com.pearlink.app.di;

import com.pearlink.app.data.local.CertificateManager;
import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.GrpcClient;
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
public final class NetworkModule_ProvideGrpcClientFactory implements Factory<GrpcClient> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<CertificateManager> certificateManagerProvider;

  public NetworkModule_ProvideGrpcClientFactory(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.certificateManagerProvider = certificateManagerProvider;
  }

  @Override
  public GrpcClient get() {
    return provideGrpcClient(dataStoreProvider.get(), certificateManagerProvider.get());
  }

  public static NetworkModule_ProvideGrpcClientFactory create(
      Provider<PearLinkDataStore> dataStoreProvider,
      Provider<CertificateManager> certificateManagerProvider) {
    return new NetworkModule_ProvideGrpcClientFactory(dataStoreProvider, certificateManagerProvider);
  }

  public static GrpcClient provideGrpcClient(PearLinkDataStore dataStore,
      CertificateManager certificateManager) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideGrpcClient(dataStore, certificateManager));
  }
}
