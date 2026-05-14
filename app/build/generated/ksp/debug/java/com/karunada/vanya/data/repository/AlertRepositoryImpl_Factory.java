package com.karunada.vanya.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.karunada.vanya.data.local.AppDatabase;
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
public final class AlertRepositoryImpl_Factory implements Factory<AlertRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseStorage> storageProvider;

  private final Provider<AppDatabase> dbProvider;

  public AlertRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseStorage> storageProvider, Provider<AppDatabase> dbProvider) {
    this.firestoreProvider = firestoreProvider;
    this.storageProvider = storageProvider;
    this.dbProvider = dbProvider;
  }

  @Override
  public AlertRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), storageProvider.get(), dbProvider.get());
  }

  public static AlertRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseStorage> storageProvider, Provider<AppDatabase> dbProvider) {
    return new AlertRepositoryImpl_Factory(firestoreProvider, storageProvider, dbProvider);
  }

  public static AlertRepositoryImpl newInstance(FirebaseFirestore firestore,
      FirebaseStorage storage, AppDatabase db) {
    return new AlertRepositoryImpl(firestore, storage, db);
  }
}
