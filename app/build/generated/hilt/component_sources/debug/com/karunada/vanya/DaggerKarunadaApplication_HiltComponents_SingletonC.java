package com.karunada.vanya;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.karunada.vanya.data.local.AppDatabase;
import com.karunada.vanya.data.remote.gemini.GeminiApi;
import com.karunada.vanya.data.repository.AiRepositoryImpl;
import com.karunada.vanya.data.repository.AlertRepositoryImpl;
import com.karunada.vanya.data.repository.AuthRepositoryImpl;
import com.karunada.vanya.data.repository.SettingsRepositoryImpl;
import com.karunada.vanya.data.repository.WildlifeRepositoryImpl;
import com.karunada.vanya.di.DatabaseModule_ProvideDatabaseFactory;
import com.karunada.vanya.di.FirebaseModule_ProvideAuthFactory;
import com.karunada.vanya.di.FirebaseModule_ProvideFirestoreFactory;
import com.karunada.vanya.di.FirebaseModule_ProvideStorageFactory;
import com.karunada.vanya.di.NetworkModule_ProvideGeminiApiFactory;
import com.karunada.vanya.di.NetworkModule_ProvideMoshiFactory;
import com.karunada.vanya.di.NetworkModule_ProvideOkHttpFactory;
import com.karunada.vanya.di.NetworkModule_ProvideRetrofitFactory;
import com.karunada.vanya.presentation.MainActivity;
import com.karunada.vanya.presentation.viewmodel.AiViewModel;
import com.karunada.vanya.presentation.viewmodel.AiViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.AlertsViewModel;
import com.karunada.vanya.presentation.viewmodel.AlertsViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.MainViewModel;
import com.karunada.vanya.presentation.viewmodel.MainViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.PostAlertViewModel;
import com.karunada.vanya.presentation.viewmodel.PostAlertViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.QuizViewModel;
import com.karunada.vanya.presentation.viewmodel.QuizViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.SettingsViewModel;
import com.karunada.vanya.presentation.viewmodel.SettingsViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.SoundsViewModel;
import com.karunada.vanya.presentation.viewmodel.SoundsViewModel_HiltModules;
import com.karunada.vanya.presentation.viewmodel.WikiViewModel;
import com.karunada.vanya.presentation.viewmodel.WikiViewModel_HiltModules;
import com.squareup.moshi.Moshi;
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
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerKarunadaApplication_HiltComponents_SingletonC {
  private DaggerKarunadaApplication_HiltComponents_SingletonC() {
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

    public KarunadaApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements KarunadaApplication_HiltComponents.ActivityRetainedC.Builder {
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
    public KarunadaApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements KarunadaApplication_HiltComponents.ActivityC.Builder {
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
    public KarunadaApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements KarunadaApplication_HiltComponents.FragmentC.Builder {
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
    public KarunadaApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements KarunadaApplication_HiltComponents.ViewWithFragmentC.Builder {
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
    public KarunadaApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements KarunadaApplication_HiltComponents.ViewC.Builder {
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
    public KarunadaApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements KarunadaApplication_HiltComponents.ViewModelC.Builder {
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
    public KarunadaApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements KarunadaApplication_HiltComponents.ServiceC.Builder {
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
    public KarunadaApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends KarunadaApplication_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends KarunadaApplication_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends KarunadaApplication_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends KarunadaApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(8).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_AiViewModel, AiViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_AlertsViewModel, AlertsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_MainViewModel, MainViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_PostAlertViewModel, PostAlertViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_QuizViewModel, QuizViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_SoundsViewModel, SoundsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_WikiViewModel, WikiViewModel_HiltModules.KeyModule.provide()).build());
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
      static String com_karunada_vanya_presentation_viewmodel_MainViewModel = "com.karunada.vanya.presentation.viewmodel.MainViewModel";

      static String com_karunada_vanya_presentation_viewmodel_WikiViewModel = "com.karunada.vanya.presentation.viewmodel.WikiViewModel";

      static String com_karunada_vanya_presentation_viewmodel_QuizViewModel = "com.karunada.vanya.presentation.viewmodel.QuizViewModel";

      static String com_karunada_vanya_presentation_viewmodel_AiViewModel = "com.karunada.vanya.presentation.viewmodel.AiViewModel";

      static String com_karunada_vanya_presentation_viewmodel_SoundsViewModel = "com.karunada.vanya.presentation.viewmodel.SoundsViewModel";

      static String com_karunada_vanya_presentation_viewmodel_SettingsViewModel = "com.karunada.vanya.presentation.viewmodel.SettingsViewModel";

      static String com_karunada_vanya_presentation_viewmodel_PostAlertViewModel = "com.karunada.vanya.presentation.viewmodel.PostAlertViewModel";

      static String com_karunada_vanya_presentation_viewmodel_AlertsViewModel = "com.karunada.vanya.presentation.viewmodel.AlertsViewModel";

      @KeepFieldType
      MainViewModel com_karunada_vanya_presentation_viewmodel_MainViewModel2;

      @KeepFieldType
      WikiViewModel com_karunada_vanya_presentation_viewmodel_WikiViewModel2;

      @KeepFieldType
      QuizViewModel com_karunada_vanya_presentation_viewmodel_QuizViewModel2;

      @KeepFieldType
      AiViewModel com_karunada_vanya_presentation_viewmodel_AiViewModel2;

      @KeepFieldType
      SoundsViewModel com_karunada_vanya_presentation_viewmodel_SoundsViewModel2;

      @KeepFieldType
      SettingsViewModel com_karunada_vanya_presentation_viewmodel_SettingsViewModel2;

      @KeepFieldType
      PostAlertViewModel com_karunada_vanya_presentation_viewmodel_PostAlertViewModel2;

      @KeepFieldType
      AlertsViewModel com_karunada_vanya_presentation_viewmodel_AlertsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends KarunadaApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AiViewModel> aiViewModelProvider;

    private Provider<AlertsViewModel> alertsViewModelProvider;

    private Provider<MainViewModel> mainViewModelProvider;

    private Provider<PostAlertViewModel> postAlertViewModelProvider;

    private Provider<QuizViewModel> quizViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<SoundsViewModel> soundsViewModelProvider;

    private Provider<WikiViewModel> wikiViewModelProvider;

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
      this.aiViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.alertsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.mainViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.postAlertViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.quizViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.soundsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.wikiViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(8).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_AiViewModel, ((Provider) aiViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_AlertsViewModel, ((Provider) alertsViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_MainViewModel, ((Provider) mainViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_PostAlertViewModel, ((Provider) postAlertViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_QuizViewModel, ((Provider) quizViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_SoundsViewModel, ((Provider) soundsViewModelProvider)).put(LazyClassKeyProvider.com_karunada_vanya_presentation_viewmodel_WikiViewModel, ((Provider) wikiViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_karunada_vanya_presentation_viewmodel_AiViewModel = "com.karunada.vanya.presentation.viewmodel.AiViewModel";

      static String com_karunada_vanya_presentation_viewmodel_AlertsViewModel = "com.karunada.vanya.presentation.viewmodel.AlertsViewModel";

      static String com_karunada_vanya_presentation_viewmodel_SettingsViewModel = "com.karunada.vanya.presentation.viewmodel.SettingsViewModel";

      static String com_karunada_vanya_presentation_viewmodel_MainViewModel = "com.karunada.vanya.presentation.viewmodel.MainViewModel";

      static String com_karunada_vanya_presentation_viewmodel_PostAlertViewModel = "com.karunada.vanya.presentation.viewmodel.PostAlertViewModel";

      static String com_karunada_vanya_presentation_viewmodel_QuizViewModel = "com.karunada.vanya.presentation.viewmodel.QuizViewModel";

      static String com_karunada_vanya_presentation_viewmodel_WikiViewModel = "com.karunada.vanya.presentation.viewmodel.WikiViewModel";

      static String com_karunada_vanya_presentation_viewmodel_SoundsViewModel = "com.karunada.vanya.presentation.viewmodel.SoundsViewModel";

      @KeepFieldType
      AiViewModel com_karunada_vanya_presentation_viewmodel_AiViewModel2;

      @KeepFieldType
      AlertsViewModel com_karunada_vanya_presentation_viewmodel_AlertsViewModel2;

      @KeepFieldType
      SettingsViewModel com_karunada_vanya_presentation_viewmodel_SettingsViewModel2;

      @KeepFieldType
      MainViewModel com_karunada_vanya_presentation_viewmodel_MainViewModel2;

      @KeepFieldType
      PostAlertViewModel com_karunada_vanya_presentation_viewmodel_PostAlertViewModel2;

      @KeepFieldType
      QuizViewModel com_karunada_vanya_presentation_viewmodel_QuizViewModel2;

      @KeepFieldType
      WikiViewModel com_karunada_vanya_presentation_viewmodel_WikiViewModel2;

      @KeepFieldType
      SoundsViewModel com_karunada_vanya_presentation_viewmodel_SoundsViewModel2;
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
          case 0: // com.karunada.vanya.presentation.viewmodel.AiViewModel 
          return (T) new AiViewModel(singletonCImpl.aiRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get());

          case 1: // com.karunada.vanya.presentation.viewmodel.AlertsViewModel 
          return (T) new AlertsViewModel(singletonCImpl.alertRepositoryImplProvider.get());

          case 2: // com.karunada.vanya.presentation.viewmodel.MainViewModel 
          return (T) new MainViewModel(singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.settingsRepositoryImplProvider.get());

          case 3: // com.karunada.vanya.presentation.viewmodel.PostAlertViewModel 
          return (T) new PostAlertViewModel(singletonCImpl.alertRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.karunada.vanya.presentation.viewmodel.QuizViewModel 
          return (T) new QuizViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideMoshiProvider.get());

          case 5: // com.karunada.vanya.presentation.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.settingsRepositoryImplProvider.get());

          case 6: // com.karunada.vanya.presentation.viewmodel.SoundsViewModel 
          return (T) new SoundsViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // com.karunada.vanya.presentation.viewmodel.WikiViewModel 
          return (T) new WikiViewModel(singletonCImpl.wildlifeRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends KarunadaApplication_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends KarunadaApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends KarunadaApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<OkHttpClient> provideOkHttpProvider;

    private Provider<Moshi> provideMoshiProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<GeminiApi> provideGeminiApiProvider;

    private Provider<AiRepositoryImpl> aiRepositoryImplProvider;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<FirebaseStorage> provideStorageProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<AlertRepositoryImpl> alertRepositoryImplProvider;

    private Provider<FirebaseAuth> provideAuthProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<SettingsRepositoryImpl> settingsRepositoryImplProvider;

    private Provider<WildlifeRepositoryImpl> wildlifeRepositoryImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideOkHttpProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideMoshiProvider = DoubleCheck.provider(new SwitchingProvider<Moshi>(singletonCImpl, 4));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideGeminiApiProvider = DoubleCheck.provider(new SwitchingProvider<GeminiApi>(singletonCImpl, 1));
      this.aiRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AiRepositoryImpl>(singletonCImpl, 0));
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 6));
      this.provideStorageProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseStorage>(singletonCImpl, 7));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 8));
      this.alertRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AlertRepositoryImpl>(singletonCImpl, 5));
      this.provideAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 10));
      this.authRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepositoryImpl>(singletonCImpl, 9));
      this.settingsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepositoryImpl>(singletonCImpl, 11));
      this.wildlifeRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<WildlifeRepositoryImpl>(singletonCImpl, 12));
    }

    @Override
    public void injectKarunadaApplication(KarunadaApplication karunadaApplication) {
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
          case 0: // com.karunada.vanya.data.repository.AiRepositoryImpl 
          return (T) new AiRepositoryImpl(singletonCImpl.provideGeminiApiProvider.get());

          case 1: // com.karunada.vanya.data.remote.gemini.GeminiApi 
          return (T) NetworkModule_ProvideGeminiApiFactory.provideGeminiApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpProvider.get(), singletonCImpl.provideMoshiProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpFactory.provideOkHttp();

          case 4: // com.squareup.moshi.Moshi 
          return (T) NetworkModule_ProvideMoshiFactory.provideMoshi();

          case 5: // com.karunada.vanya.data.repository.AlertRepositoryImpl 
          return (T) new AlertRepositoryImpl(singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.provideStorageProvider.get(), singletonCImpl.provideDatabaseProvider.get());

          case 6: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirestoreFactory.provideFirestore();

          case 7: // com.google.firebase.storage.FirebaseStorage 
          return (T) FirebaseModule_ProvideStorageFactory.provideStorage();

          case 8: // com.karunada.vanya.data.local.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.karunada.vanya.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.provideAuthProvider.get());

          case 10: // com.google.firebase.auth.FirebaseAuth 
          return (T) FirebaseModule_ProvideAuthFactory.provideAuth();

          case 11: // com.karunada.vanya.data.repository.SettingsRepositoryImpl 
          return (T) new SettingsRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 12: // com.karunada.vanya.data.repository.WildlifeRepositoryImpl 
          return (T) new WildlifeRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideDatabaseProvider.get(), singletonCImpl.provideMoshiProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
