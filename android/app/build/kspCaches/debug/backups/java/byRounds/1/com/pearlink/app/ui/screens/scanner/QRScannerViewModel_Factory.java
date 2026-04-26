package com.pearlink.app.ui.screens.scanner;

import android.content.Context;
import com.pearlink.app.data.local.CertificateManager;
import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.GrpcClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class QRScannerViewModel_Factory implements Factory<QRScannerViewModel> {
  private final Provider<CertificateManager> certificateManagerProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<Context> contextProvider;

  public QRScannerViewModel_Factory(Provider<CertificateManager> certificateManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider, Provider<GrpcClient> grpcClientProvider,
      Provider<Context> contextProvider) {
    this.certificateManagerProvider = certificateManagerProvider;
    this.dataStoreProvider = dataStoreProvider;
    this.grpcClientProvider = grpcClientProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public QRScannerViewModel get() {
    return newInstance(certificateManagerProvider.get(), dataStoreProvider.get(), grpcClientProvider.get(), contextProvider.get());
  }

  public static QRScannerViewModel_Factory create(
      Provider<CertificateManager> certificateManagerProvider,
      Provider<PearLinkDataStore> dataStoreProvider, Provider<GrpcClient> grpcClientProvider,
      Provider<Context> contextProvider) {
    return new QRScannerViewModel_Factory(certificateManagerProvider, dataStoreProvider, grpcClientProvider, contextProvider);
  }

  public static QRScannerViewModel newInstance(CertificateManager certificateManager,
      PearLinkDataStore dataStore, GrpcClient grpcClient, Context context) {
    return new QRScannerViewModel(certificateManager, dataStore, grpcClient, context);
  }
}
