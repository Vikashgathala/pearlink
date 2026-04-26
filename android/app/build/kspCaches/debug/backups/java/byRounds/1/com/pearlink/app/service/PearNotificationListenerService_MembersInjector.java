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
public final class PearNotificationListenerService_MembersInjector implements MembersInjector<PearNotificationListenerService> {
  private final Provider<GrpcClient> grpcClientProvider;

  private final Provider<PearLinkDataStore> dataStoreProvider;

  public PearNotificationListenerService_MembersInjector(Provider<GrpcClient> grpcClientProvider,
      Provider<PearLinkDataStore> dataStoreProvider) {
    this.grpcClientProvider = grpcClientProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  public static MembersInjector<PearNotificationListenerService> create(
      Provider<GrpcClient> grpcClientProvider, Provider<PearLinkDataStore> dataStoreProvider) {
    return new PearNotificationListenerService_MembersInjector(grpcClientProvider, dataStoreProvider);
  }

  @Override
  public void injectMembers(PearNotificationListenerService instance) {
    injectGrpcClient(instance, grpcClientProvider.get());
    injectDataStore(instance, dataStoreProvider.get());
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearNotificationListenerService.grpcClient")
  public static void injectGrpcClient(PearNotificationListenerService instance,
      GrpcClient grpcClient) {
    instance.grpcClient = grpcClient;
  }

  @InjectedFieldSignature("com.pearlink.app.service.PearNotificationListenerService.dataStore")
  public static void injectDataStore(PearNotificationListenerService instance,
      PearLinkDataStore dataStore) {
    instance.dataStore = dataStore;
  }
}
