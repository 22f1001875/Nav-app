package com.passports.presentation;

import com.passports.data.local.dao.PassportsDao;
import com.passports.domain.usecase.ValidateGeofenceUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<PassportsDao> daoProvider;

  private final Provider<ValidateGeofenceUseCase> validateGeofenceUseCaseProvider;

  private MainViewModel_Factory(Provider<PassportsDao> daoProvider,
      Provider<ValidateGeofenceUseCase> validateGeofenceUseCaseProvider) {
    this.daoProvider = daoProvider;
    this.validateGeofenceUseCaseProvider = validateGeofenceUseCaseProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(daoProvider.get(), validateGeofenceUseCaseProvider.get());
  }

  public static MainViewModel_Factory create(Provider<PassportsDao> daoProvider,
      Provider<ValidateGeofenceUseCase> validateGeofenceUseCaseProvider) {
    return new MainViewModel_Factory(daoProvider, validateGeofenceUseCaseProvider);
  }

  public static MainViewModel newInstance(PassportsDao dao,
      ValidateGeofenceUseCase validateGeofenceUseCase) {
    return new MainViewModel(dao, validateGeofenceUseCase);
  }
}
