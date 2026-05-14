package com.karunada.vanya.presentation.viewmodel;

import com.karunada.vanya.domain.repository.WildlifeRepository;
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
public final class WikiViewModel_Factory implements Factory<WikiViewModel> {
  private final Provider<WildlifeRepository> wildlifeRepositoryProvider;

  public WikiViewModel_Factory(Provider<WildlifeRepository> wildlifeRepositoryProvider) {
    this.wildlifeRepositoryProvider = wildlifeRepositoryProvider;
  }

  @Override
  public WikiViewModel get() {
    return newInstance(wildlifeRepositoryProvider.get());
  }

  public static WikiViewModel_Factory create(
      Provider<WildlifeRepository> wildlifeRepositoryProvider) {
    return new WikiViewModel_Factory(wildlifeRepositoryProvider);
  }

  public static WikiViewModel newInstance(WildlifeRepository wildlifeRepository) {
    return new WikiViewModel(wildlifeRepository);
  }
}
