package com.pearlink.app.ui.screens.terminal;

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
public final class TerminalViewModel_Factory implements Factory<TerminalViewModel> {
  @Override
  public TerminalViewModel get() {
    return newInstance();
  }

  public static TerminalViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TerminalViewModel newInstance() {
    return new TerminalViewModel();
  }

  private static final class InstanceHolder {
    private static final TerminalViewModel_Factory INSTANCE = new TerminalViewModel_Factory();
  }
}
