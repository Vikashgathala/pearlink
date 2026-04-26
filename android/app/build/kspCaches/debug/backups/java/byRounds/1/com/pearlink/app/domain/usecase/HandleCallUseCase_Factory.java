package com.pearlink.app.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class HandleCallUseCase_Factory implements Factory<HandleCallUseCase> {
  @Override
  public HandleCallUseCase get() {
    return newInstance();
  }

  public static HandleCallUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static HandleCallUseCase newInstance() {
    return new HandleCallUseCase();
  }

  private static final class InstanceHolder {
    private static final HandleCallUseCase_Factory INSTANCE = new HandleCallUseCase_Factory();
  }
}
