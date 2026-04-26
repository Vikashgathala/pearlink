package com.pearlink.app.domain.usecase;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.GrpcClient;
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
public final class PairDeviceUseCase_Factory implements Factory<PairDeviceUseCase> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public PairDeviceUseCase_Factory(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public PairDeviceUseCase get() {
    return newInstance(grpcClientProvider.get(), dataStoreProvider.get());
  }

  public static PairDeviceUseCase_Factory create(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    return new PairDeviceUseCase_Factory(grpcClientProvider, dataStoreProvider);
  }

  public static PairDeviceUseCase newInstance(GrpcClient grpcClient, PearLinkDataStore dataStore) {
    return new PairDeviceUseCase(grpcClient, dataStore);
  }
}
