package com.passports.domain.usecase;

import com.passports.data.local.dao.PassportsDao;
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
    "cast"
})
public final class ValidateGeofenceUseCase_Factory implements Factory<ValidateGeofenceUseCase> {
  private final Provider<PassportsDao> daoProvider;

  public ValidateGeofenceUseCase_Factory(Provider<PassportsDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ValidateGeofenceUseCase get() {
    return newInstance(daoProvider.get());
  }

  public static ValidateGeofenceUseCase_Factory create(Provider<PassportsDao> daoProvider) {
    return new ValidateGeofenceUseCase_Factory(daoProvider);
  }

  public static ValidateGeofenceUseCase newInstance(PassportsDao dao) {
    return new ValidateGeofenceUseCase(dao);
  }
}
