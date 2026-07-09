package com.example.budgetplanner.di;

import com.example.budgetplanner.data.local.dao.TransactionDao;
import com.example.budgetplanner.data.repository.TransactionRepository;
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
public final class DatabaseModule_ProvideTransactionRepositoryFactory implements Factory<TransactionRepository> {
  private final Provider<TransactionDao> transactionDaoProvider;

  public DatabaseModule_ProvideTransactionRepositoryFactory(
      Provider<TransactionDao> transactionDaoProvider) {
    this.transactionDaoProvider = transactionDaoProvider;
  }

  @Override
  public TransactionRepository get() {
    return provideTransactionRepository(transactionDaoProvider.get());
  }

  public static DatabaseModule_ProvideTransactionRepositoryFactory create(
      Provider<TransactionDao> transactionDaoProvider) {
    return new DatabaseModule_ProvideTransactionRepositoryFactory(transactionDaoProvider);
  }

  public static TransactionRepository provideTransactionRepository(TransactionDao transactionDao) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTransactionRepository(transactionDao));
  }
}
