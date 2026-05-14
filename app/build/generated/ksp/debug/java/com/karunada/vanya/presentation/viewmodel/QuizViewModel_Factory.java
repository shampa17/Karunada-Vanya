package com.karunada.vanya.presentation.viewmodel;

import android.content.Context;
import com.squareup.moshi.Moshi;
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
public final class QuizViewModel_Factory implements Factory<QuizViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<Moshi> moshiProvider;

  public QuizViewModel_Factory(Provider<Context> contextProvider, Provider<Moshi> moshiProvider) {
    this.contextProvider = contextProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public QuizViewModel get() {
    return newInstance(contextProvider.get(), moshiProvider.get());
  }

  public static QuizViewModel_Factory create(Provider<Context> contextProvider,
      Provider<Moshi> moshiProvider) {
    return new QuizViewModel_Factory(contextProvider, moshiProvider);
  }

  public static QuizViewModel newInstance(Context context, Moshi moshi) {
    return new QuizViewModel(context, moshi);
  }
}
