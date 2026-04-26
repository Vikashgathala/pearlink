package com.pearlink.app.ui.screens.permissions;

import android.content.Context;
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
public final class PermissionsViewModel_Factory implements Factory<PermissionsViewModel> {
  private final Provider<Context> contextProvider;

  public PermissionsViewModel_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PermissionsViewModel get() {
    return newInstance(contextProvider.get());
  }

  public static PermissionsViewModel_Factory create(Provider<Context> contextProvider) {
    return new PermissionsViewModel_Factory(contextProvider);
  }

  public static PermissionsViewModel newInstance(Context context) {
    return new PermissionsViewModel(context);
  }
}
