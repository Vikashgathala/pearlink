package com.pearlink.app.domain.usecase;

import com.pearlink.app.data.repository.ClipboardRepository;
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
public final class SyncClipboardUseCase_Factory implements Factory<SyncClipboardUseCase> {
  private final Provider<ClipboardRepository> clipboardRepositoryProvider;

  public SyncClipboardUseCase_Factory(Provider<ClipboardRepository> clipboardRepositoryProvider) {
    this.clipboardRepositoryProvider = clipboardRepositoryProvider;
  }

  @Override
  public SyncClipboardUseCase get() {
    return newInstance(clipboardRepositoryProvider.get());
  }

  public static SyncClipboardUseCase_Factory create(
      Provider<ClipboardRepository> clipboardRepositoryProvider) {
    return new SyncClipboardUseCase_Factory(clipboardRepositoryProvider);
  }

  public static SyncClipboardUseCase newInstance(ClipboardRepository clipboardRepository) {
    return new SyncClipboardUseCase(clipboardRepository);
  }
}
