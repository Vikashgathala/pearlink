package com.pearlink.app.data.local;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class CertificateManager_Factory implements Factory<CertificateManager> {
  @Override
  public CertificateManager get() {
    return newInstance();
  }

  public static CertificateManager_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CertificateManager newInstance() {
    return new CertificateManager();
  }

  private static final class InstanceHolder {
    private static final CertificateManager_Factory INSTANCE = new CertificateManager_Factory();
  }
}
