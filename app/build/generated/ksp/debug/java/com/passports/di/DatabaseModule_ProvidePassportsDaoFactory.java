package com.passports.di;

import com.passports.data.local.PassportsDatabase;
import com.passports.data.local.dao.PassportsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DatabaseModule_ProvidePassportsDaoFactory implements Factory<PassportsDao> {
  private final Provider<PassportsDatabase> databaseProvider;

  private DatabaseModule_ProvidePassportsDaoFactory(Provider<PassportsDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PassportsDao get() {
    return providePassportsDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvidePassportsDaoFactory create(
      Provider<PassportsDatabase> databaseProvider) {
    return new DatabaseModule_ProvidePassportsDaoFactory(databaseProvider);
  }

  public static PassportsDao providePassportsDao(PassportsDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePassportsDao(database));
  }
}
