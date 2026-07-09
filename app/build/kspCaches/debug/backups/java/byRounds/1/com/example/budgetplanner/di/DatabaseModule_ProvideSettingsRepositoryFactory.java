package com.example.budgetplanner.di;

import com.example.budgetplanner.data.local.dao.AppSettingsDao;
import com.example.budgetplanner.data.repository.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideSettingsRepositoryFactory implements Factory<SettingsRepository> {
  private final Provider<AppSettingsDao> appSettingsDaoProvider;

  public DatabaseModule_ProvideSettingsRepositoryFactory(
      Provider<AppSettingsDao> appSettingsDaoProvider) {
    this.appSettingsDaoProvider = appSettingsDaoProvider;
  }

  @Override
  public SettingsRepository get() {
    return provideSettingsRepository(appSettingsDaoProvider.get());
  }

  public static DatabaseModule_ProvideSettingsRepositoryFactory create(
      Provider<AppSettingsDao> appSettingsDaoProvider) {
    return new DatabaseModule_ProvideSettingsRepositoryFactory(appSettingsDaoProvider);
  }

  public static SettingsRepository provideSettingsRepository(AppSettingsDao appSettingsDao) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSettingsRepository(appSettingsDao));
  }
}
