package com.pearlink.app.service;

import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.GrpcClient;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class PearBatteryReporterService_MembersInjector implements MembersInjector<PearBatteryReporterService> {
  private final Provider<PearLinkDataStore> dataStoreProvider;

  private final Provider<GrpcClient> grpcClientProvider;

  public PearBatteryReporterService_MembersInjector(Provider<PearLinkDataStore> dataStoreProvider,
      Provider<GrpcClient> grpcClientProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.grpcClientProvider = grpcClientProvider;
  }

  public static MembersInjector<PearBatteryReporterService> create(
      Provider<PearLinkDataStore> dataStoreProvider, Provider<GrpcClient> grpcClientProvider) {
    return new PearBatteryReporterService_MembersInjector(dataStoreProvider, grpcClientProvider);
  }

  @Override
  public void injectMembers(PearBatteryReporterService instance) {
    injectDataStore(instance, dataStoreProvider.get());
    injectGrpcClient(instance, grpcClientProvider.get());
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearBatteryReporterService.dataStore")
  public static void injectDataStore(PearBatteryReporterService instance,
      PearLinkDataStore dataStore) {
    instance.dataStore = dataStore;
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearBatteryReporterService.grpcClient")
  public static void injectGrpcClient(PearBatteryReporterService instance, GrpcClient grpcClient) {
    instance.grpcClient = grpcClient;
  }
}
