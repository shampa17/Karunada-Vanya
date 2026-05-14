package com.karunada.vanya.presentation.viewmodel;

import com.karunada.vanya.domain.repository.AiRepository;
import com.karunada.vanya.domain.repository.AlertRepository;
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
public final class AiViewModel_Factory implements Factory<AiViewModel> {
  private final Provider<AiRepository> aiRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  public AiViewModel_Factory(Provider<AiRepository> aiRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    this.aiRepositoryProvider = aiRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
  }

  @Override
  public AiViewModel get() {
    return newInstance(aiRepositoryProvider.get(), alertRepositoryProvider.get());
  }

  public static AiViewModel_Factory create(Provider<AiRepository> aiRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    return new AiViewModel_Factory(aiRepositoryProvider, alertRepositoryProvider);
  }

  public static AiViewModel newInstance(AiRepository aiRepository,
      AlertRepository alertRepository) {
    return new AiViewModel(aiRepository, alertRepository);
  }
}
