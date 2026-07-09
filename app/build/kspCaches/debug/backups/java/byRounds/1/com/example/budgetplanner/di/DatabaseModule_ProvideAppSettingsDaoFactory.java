package com.example.budgetplanner.di;

import com.example.budgetplanner.data.local.dao.AppSettingsDao;
import com.example.budgetplanner.data.local.database.BudgetPlannerDatabase;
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
public final class DatabaseModule_ProvideAppSettingsDaoFactory implements Factory<AppSettingsDao> {
  private final Provider<BudgetPlannerDatabase> databaseProvider;

  public DatabaseModule_ProvideAppSettingsDaoFactory(
      Provider<BudgetPlannerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AppSettingsDao get() {
    return provideAppSettingsDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideAppSettingsDaoFactory create(
      Provider<BudgetPlannerDatabase> databaseProvider) {
    return new DatabaseModule_ProvideAppSettingsDaoFactory(databaseProvider);
  }

  public static AppSettingsDao provideAppSettingsDao(BudgetPlannerDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAppSettingsDao(database));
  }
}
