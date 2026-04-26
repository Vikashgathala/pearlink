package com.pearlink.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.pearlink.app.data.local.CertificateManager;
import com.pearlink.app.data.local.PearLinkDataStore;
import com.pearlink.app.data.remote.ConnectionManager;
import com.pearlink.app.data.remote.GrpcClient;
import com.pearlink.app.data.repository.ConnectionRepository;
import com.pearlink.app.data.repository.SettingsRepository;
import com.pearlink.app.di.AppModule_ProvideDataStoreFactory;
import com.pearlink.app.di.AppModule_ProvidePearLinkDataStoreFactory;
import com.pearlink.app.di.NetworkModule_ProvideConnectionManagerFactory;
import com.pearlink.app.di.NetworkModule_ProvideGrpcClientFactory;
import com.pearlink.app.di.ServiceModule_ProvideConnectionRepositoryFactory;
import com.pearlink.app.di.ServiceModule_ProvideSettingsRepositoryFactory;
import com.pearlink.app.service.PearBatteryReporterService;
import com.pearlink.app.service.PearBatteryReporterService_MembersInjector;
import com.pearlink.app.service.PearCallService;
import com.pearlink.app.service.PearClipboardService;
import com.pearlink.app.service.PearClipboardService_MembersInjector;
import com.pearlink.app.service.PearFileProviderService;
import com.pearlink.app.service.PearLinkForegroundService;
import com.pearlink.app.service.PearNotificationListenerService;
import com.pearlink.app.service.PearNotificationListenerService_MembersInjector;
import com.pearlink.app.service.PearScreenCaptureService;
import com.pearlink.app.ui.screens.connection.ConnectionViewModel;
import com.pearlink.app.ui.screens.connection.ConnectionViewModel_HiltModules;
import com.pearlink.app.ui.screens.home.HomeViewModel;
import com.pearlink.app.ui.screens.home.HomeViewModel_HiltModules;
import com.pearlink.app.ui.screens.permissions.PermissionsViewModel;
import com.pearlink.app.ui.screens.permissions.PermissionsViewModel_HiltModules;
import com.pearlink.app.ui.screens.scanner.QRScannerViewModel;
import com.pearlink.app.ui.screens.scanner.QRScannerViewModel_HiltModules;
import com.pearlink.app.ui.screens.settings.SettingsViewModel;
import com.pearlink.app.ui.screens.settings.SettingsViewModel_HiltModules;
import com.pearlink.app.ui.screens.splash.SplashViewModel;
import com.pearlink.app.ui.screens.splash.SplashViewModel_HiltModules;
import com.pearlink.app.ui.screens.terminal.TerminalViewModel;
import com.pearlink.app.ui.screens.terminal.TerminalViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerPearLinkApp_HiltComponents_SingletonC {
  private DaggerPearLinkApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public PearLinkApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements PearLinkApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements PearLinkApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements PearLinkApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements PearLinkApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements PearLinkApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements PearLinkApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements PearLinkApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public PearLinkApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends PearLinkApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends PearLinkApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends PearLinkApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends PearLinkApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_connection_ConnectionViewModel, ConnectionViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_permissions_PermissionsViewModel, PermissionsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_scanner_QRScannerViewModel, QRScannerViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_splash_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_terminal_TerminalViewModel, TerminalViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_pearlink_app_ui_screens_settings_SettingsViewModel = "com.pearlink.app.ui.screens.settings.SettingsViewModel";

      static String com_pearlink_app_ui_screens_scanner_QRScannerViewModel = "com.pearlink.app.ui.screens.scanner.QRScannerViewModel";

      static String com_pearlink_app_ui_screens_terminal_TerminalViewModel = "com.pearlink.app.ui.screens.terminal.TerminalViewModel";

      static String com_pearlink_app_ui_screens_splash_SplashViewModel = "com.pearlink.app.ui.screens.splash.SplashViewModel";

      static String com_pearlink_app_ui_screens_connection_ConnectionViewModel = "com.pearlink.app.ui.screens.connection.ConnectionViewModel";

      static String com_pearlink_app_ui_screens_home_HomeViewModel = "com.pearlink.app.ui.screens.home.HomeViewModel";

      static String com_pearlink_app_ui_screens_permissions_PermissionsViewModel = "com.pearlink.app.ui.screens.permissions.PermissionsViewModel";

      @KeepFieldType
      SettingsViewModel com_pearlink_app_ui_screens_settings_SettingsViewModel2;

      @KeepFieldType
      QRScannerViewModel com_pearlink_app_ui_screens_scanner_QRScannerViewModel2;

      @KeepFieldType
      TerminalViewModel com_pearlink_app_ui_screens_terminal_TerminalViewModel2;

      @KeepFieldType
      SplashViewModel com_pearlink_app_ui_screens_splash_SplashViewModel2;

      @KeepFieldType
      ConnectionViewModel com_pearlink_app_ui_screens_connection_ConnectionViewModel2;

      @KeepFieldType
      HomeViewModel com_pearlink_app_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      PermissionsViewModel com_pearlink_app_ui_screens_permissions_PermissionsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends PearLinkApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<ConnectionViewModel> connectionViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<PermissionsViewModel> permissionsViewModelProvider;

    private Provider<QRScannerViewModel> qRScannerViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private Provider<TerminalViewModel> terminalViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.connectionViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.permissionsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.qRScannerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.terminalViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_connection_ConnectionViewModel, ((Provider) connectionViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_permissions_PermissionsViewModel, ((Provider) permissionsViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_scanner_QRScannerViewModel, ((Provider) qRScannerViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_splash_SplashViewModel, ((Provider) splashViewModelProvider)).put(LazyClassKeyProvider.com_pearlink_app_ui_screens_terminal_TerminalViewModel, ((Provider) terminalViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_pearlink_app_ui_screens_home_HomeViewModel = "com.pearlink.app.ui.screens.home.HomeViewModel";

      static String com_pearlink_app_ui_screens_splash_SplashViewModel = "com.pearlink.app.ui.screens.splash.SplashViewModel";

      static String com_pearlink_app_ui_screens_settings_SettingsViewModel = "com.pearlink.app.ui.screens.settings.SettingsViewModel";

      static String com_pearlink_app_ui_screens_connection_ConnectionViewModel = "com.pearlink.app.ui.screens.connection.ConnectionViewModel";

      static String com_pearlink_app_ui_screens_scanner_QRScannerViewModel = "com.pearlink.app.ui.screens.scanner.QRScannerViewModel";

      static String com_pearlink_app_ui_screens_terminal_TerminalViewModel = "com.pearlink.app.ui.screens.terminal.TerminalViewModel";

      static String com_pearlink_app_ui_screens_permissions_PermissionsViewModel = "com.pearlink.app.ui.screens.permissions.PermissionsViewModel";

      @KeepFieldType
      HomeViewModel com_pearlink_app_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      SplashViewModel com_pearlink_app_ui_screens_splash_SplashViewModel2;

      @KeepFieldType
      SettingsViewModel com_pearlink_app_ui_screens_settings_SettingsViewModel2;

      @KeepFieldType
      ConnectionViewModel com_pearlink_app_ui_screens_connection_ConnectionViewModel2;

      @KeepFieldType
      QRScannerViewModel com_pearlink_app_ui_screens_scanner_QRScannerViewModel2;

      @KeepFieldType
      TerminalViewModel com_pearlink_app_ui_screens_terminal_TerminalViewModel2;

      @KeepFieldType
      PermissionsViewModel com_pearlink_app_ui_screens_permissions_PermissionsViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pearlink.app.ui.screens.connection.ConnectionViewModel 
          return (T) new ConnectionViewModel(singletonCImpl.provideConnectionManagerProvider.get(), singletonCImpl.provideGrpcClientProvider.get(), singletonCImpl.providePearLinkDataStoreProvider.get());

          case 1: // com.pearlink.app.ui.screens.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.provideConnectionRepositoryProvider.get(), singletonCImpl.provideConnectionManagerProvider.get(), singletonCImpl.providePearLinkDataStoreProvider.get());

          case 2: // com.pearlink.app.ui.screens.permissions.PermissionsViewModel 
          return (T) new PermissionsViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.pearlink.app.ui.screens.scanner.QRScannerViewModel 
          return (T) new QRScannerViewModel(singletonCImpl.certificateManagerProvider.get(), singletonCImpl.providePearLinkDataStoreProvider.get(), singletonCImpl.provideGrpcClientProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.pearlink.app.ui.screens.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.provideSettingsRepositoryProvider.get());

          case 5: // com.pearlink.app.ui.screens.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.providePearLinkDataStoreProvider.get());

          case 6: // com.pearlink.app.ui.screens.terminal.TerminalViewModel 
          return (T) new TerminalViewModel();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends PearLinkApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends PearLinkApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectPearBatteryReporterService(PearBatteryReporterService arg0) {
      injectPearBatteryReporterService2(arg0);
    }

    @Override
    public void injectPearCallService(PearCallService arg0) {
    }

    @Override
    public void injectPearClipboardService(PearClipboardService arg0) {
      injectPearClipboardService2(arg0);
    }

    @Override
    public void injectPearFileProviderService(PearFileProviderService arg0) {
    }

    @Override
    public void injectPearLinkForegroundService(PearLinkForegroundService arg0) {
    }

    @Override
    public void injectPearNotificationListenerService(PearNotificationListenerService arg0) {
      injectPearNotificationListenerService2(arg0);
    }

    @Override
    public void injectPearScreenCaptureService(PearScreenCaptureService arg0) {
    }

    @CanIgnoreReturnValue
    private PearBatteryReporterService injectPearBatteryReporterService2(
        PearBatteryReporterService instance) {
      PearBatteryReporterService_MembersInjector.injectDataStore(instance, singletonCImpl.providePearLinkDataStoreProvider.get());
      PearBatteryReporterService_MembersInjector.injectGrpcClient(instance, singletonCImpl.provideGrpcClientProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private PearClipboardService injectPearClipboardService2(PearClipboardService instance2) {
      PearClipboardService_MembersInjector.injectGrpcClient(instance2, singletonCImpl.provideGrpcClientProvider.get());
      PearClipboardService_MembersInjector.injectDataStore(instance2, singletonCImpl.providePearLinkDataStoreProvider.get());
      return instance2;
    }

    @CanIgnoreReturnValue
    private PearNotificationListenerService injectPearNotificationListenerService2(
        PearNotificationListenerService instance3) {
      PearNotificationListenerService_MembersInjector.injectGrpcClient(instance3, singletonCImpl.provideGrpcClientProvider.get());
      PearNotificationListenerService_MembersInjector.injectDataStore(instance3, singletonCImpl.providePearLinkDataStoreProvider.get());
      return instance3;
    }
  }

  private static final class SingletonCImpl extends PearLinkApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<DataStore<Preferences>> provideDataStoreProvider;

    private Provider<PearLinkDataStore> providePearLinkDataStoreProvider;

    private Provider<CertificateManager> certificateManagerProvider;

    private Provider<GrpcClient> provideGrpcClientProvider;

    private Provider<ConnectionManager> provideConnectionManagerProvider;

    private Provider<ConnectionRepository> provideConnectionRepositoryProvider;

    private Provider<SettingsRepository> provideSettingsRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<DataStore<Preferences>>(singletonCImpl, 3));
      this.providePearLinkDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<PearLinkDataStore>(singletonCImpl, 2));
      this.certificateManagerProvider = DoubleCheck.provider(new SwitchingProvider<CertificateManager>(singletonCImpl, 4));
      this.provideGrpcClientProvider = DoubleCheck.provider(new SwitchingProvider<GrpcClient>(singletonCImpl, 1));
      this.provideConnectionManagerProvider = DoubleCheck.provider(new SwitchingProvider<ConnectionManager>(singletonCImpl, 0));
      this.provideConnectionRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ConnectionRepository>(singletonCImpl, 5));
      this.provideSettingsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepository>(singletonCImpl, 6));
    }

    @Override
    public void injectPearLinkApp(PearLinkApp pearLinkApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pearlink.app.data.remote.ConnectionManager 
          return (T) NetworkModule_ProvideConnectionManagerFactory.provideConnectionManager(singletonCImpl.provideGrpcClientProvider.get(), singletonCImpl.providePearLinkDataStoreProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.pearlink.app.data.remote.GrpcClient 
          return (T) NetworkModule_ProvideGrpcClientFactory.provideGrpcClient(singletonCImpl.providePearLinkDataStoreProvider.get(), singletonCImpl.certificateManagerProvider.get());

          case 2: // com.pearlink.app.data.local.PearLinkDataStore 
          return (T) AppModule_ProvidePearLinkDataStoreFactory.providePearLinkDataStore(singletonCImpl.provideDataStoreProvider.get());

          case 3: // androidx.datastore.core.DataStore<androidx.datastore.preferences.core.Preferences> 
          return (T) AppModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.pearlink.app.data.local.CertificateManager 
          return (T) new CertificateManager();

          case 5: // com.pearlink.app.data.repository.ConnectionRepository 
          return (T) ServiceModule_ProvideConnectionRepositoryFactory.provideConnectionRepository(singletonCImpl.provideConnectionManagerProvider.get(), singletonCImpl.providePearLinkDataStoreProvider.get());

          case 6: // com.pearlink.app.data.repository.SettingsRepository 
          return (T) ServiceModule_ProvideSettingsRepositoryFactory.provideSettingsRepository(singletonCImpl.providePearLinkDataStoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
