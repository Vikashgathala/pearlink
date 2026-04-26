package com.pearlink.app.domain.usecase;

import com.pearlink.app.data.repository.FileRepository;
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
public final class SyncFilesUseCase_Factory implements Factory<SyncFilesUseCase> {
  private final Provider<FileRepository> fileRepositoryProvider;

  public SyncFilesUseCase_Factory(Provider<FileRepository> fileRepositoryProvider) {
    this.fileRepositoryProvider = fileRepositoryProvider;
  }

  @Override
  public SyncFilesUseCase get() {
    return newInstance(fileRepositoryProvider.get());
  }

  public static SyncFilesUseCase_Factory create(Provider<FileRepository> fileRepositoryProvider) {
    return new SyncFilesUseCase_Factory(fileRepositoryProvider);
  }

  public static SyncFilesUseCase newInstance(FileRepository fileRepository) {
    return new SyncFilesUseCase(fileRepository);
  }
}
