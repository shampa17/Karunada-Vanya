package com.karunada.vanya.data.repository;

import android.content.Context;
import com.karunada.vanya.data.local.AppDatabase;
import com.squareup.moshi.Moshi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class WildlifeRepositoryImpl_Factory implements Factory<WildlifeRepositoryImpl> {
  private final Provider<Context> contextProvider;

  private final Provider<AppDatabase> dbProvider;

  private final Provider<Moshi> moshiProvider;

  public WildlifeRepositoryImpl_Factory(Provider<Context> contextProvider,
      Provider<AppDatabase> dbProvider, Provider<Moshi> moshiProvider) {
    this.contextProvider = contextProvider;
    this.dbProvider = dbProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public WildlifeRepositoryImpl get() {
    return newInstance(contextProvider.get(), dbProvider.get(), moshiProvider.get());
  }

  public static WildlifeRepositoryImpl_Factory create(Provider<Context> contextProvider,
      Provider<AppDatabase> dbProvider, Provider<Moshi> moshiProvider) {
    return new WildlifeRepositoryImpl_Factory(contextProvider, dbProvider, moshiProvider);
  }

  public static WildlifeRepositoryImpl newInstance(Context context, AppDatabase db, Moshi moshi) {
    return new WildlifeRepositoryImpl(context, db, moshi);
  }
}
