package com.karunada.vanya.presentation.viewmodel;

import android.content.Context;
import com.karunada.vanya.domain.repository.AlertRepository;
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
public final class PostAlertViewModel_Factory implements Factory<PostAlertViewModel> {
  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<Context> contextProvider;

  public PostAlertViewModel_Factory(Provider<AlertRepository> alertRepositoryProvider,
      Provider<Context> contextProvider) {
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public PostAlertViewModel get() {
    return newInstance(alertRepositoryProvider.get(), contextProvider.get());
  }

  public static PostAlertViewModel_Factory create(Provider<AlertRepository> alertRepositoryProvider,
      Provider<Context> contextProvider) {
    return new PostAlertViewModel_Factory(alertRepositoryProvider, contextProvider);
  }

  public static PostAlertViewModel newInstance(AlertRepository alertRepository, Context context) {
    return new PostAlertViewModel(alertRepository, context);
  }
}
