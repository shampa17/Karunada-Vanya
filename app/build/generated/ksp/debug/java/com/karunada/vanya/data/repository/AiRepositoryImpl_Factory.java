package com.karunada.vanya.data.repository;

import com.karunada.vanya.data.remote.gemini.GeminiApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AiRepositoryImpl_Factory implements Factory<AiRepositoryImpl> {
  private final Provider<GeminiApi> apiProvider;

  public AiRepositoryImpl_Factory(Provider<GeminiApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public AiRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static AiRepositoryImpl_Factory create(Provider<GeminiApi> apiProvider) {
    return new AiRepositoryImpl_Factory(apiProvider);
  }

  public static AiRepositoryImpl newInstance(GeminiApi api) {
    return new AiRepositoryImpl(api);
  }
}
