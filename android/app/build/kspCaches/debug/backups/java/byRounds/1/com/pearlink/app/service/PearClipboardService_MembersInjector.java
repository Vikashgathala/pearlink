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
public final class PearClipboardService_MembersInjector implements MembersInjector<PearClipboardService> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public PearClipboardService_MembersInjector(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  public static MembersInjector<PearClipboardService> create(
      Provider<GrpcClient> grpcClientProvider, Provider<PearLinkDataStore> dataStoreProvider) {
    return new PearClipboardService_MembersInjector(grpcClientProvider, dataStoreProvider);
  }

  @Override
  public void injectMembers(PearClipboardService instance) {
    injectGrpcClient(instance, grpcClientProvider.get());
    injectDataStore(instance, dataStoreProvider.get());
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearClipboardService.grpcClient")
  public static void injectGrpcClient(PearClipboardService instance, GrpcClient grpcClient) {
    instance.grpcClient = grpcClient;
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearClipboardService.dataStore")
  public static void injectDataStore(PearClipboardService instance, PearLinkDataStore dataStore) {
    instance.dataStore = dataStore;
  }
}
