package com.pearlink.app.domain.usecase;

import com.pearlink.app.data.repository.NotificationRepository;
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
public final class SendNotificationUseCase_Factory implements Factory<SendNotificationUseCase> {
  private final Provider<NotificationRepository> notificationRepositoryProvider;

  public SendNotificationUseCase_Factory(
      Provider<NotificationRepository> notificationRepositoryProvider) {
    this.notificationRepositoryProvider = notificationRepositoryProvider;
  }

  @Override
  public SendNotificationUseCase get() {
    return newInstance(notificationRepositoryProvider.get());
  }

  public static SendNotificationUseCase_Factory create(
      Provider<NotificationRepository> notificationRepositoryProvider) {
    return new SendNotificationUseCase_Factory(notificationRepositoryProvider);
  }

  public static SendNotificationUseCase newInstance(NotificationRepository notificationRepository) {
    return new SendNotificationUseCase(notificationRepository);
  }
}
