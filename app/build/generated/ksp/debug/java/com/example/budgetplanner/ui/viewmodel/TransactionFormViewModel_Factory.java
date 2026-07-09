package com.example.budgetplanner.ui.viewmodel;

import com.example.budgetplanner.data.repository.TransactionRepository;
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
public final class TransactionFormViewModel_Factory implements Factory<TransactionFormViewModel> {
  private final Provider<TransactionRepository> transactionRepositoryProvider;

  public TransactionFormViewModel_Factory(
      Provider<TransactionRepository> transactionRepositoryProvider) {
    this.transactionRepositoryProvider = transactionRepositoryProvider;
  }

  @Override
  public TransactionFormViewModel get() {
    return newInstance(transactionRepositoryProvider.get());
  }

  public static TransactionFormViewModel_Factory create(
      Provider<TransactionRepository> transactionRepositoryProvider) {
    return new TransactionFormViewModel_Factory(transactionRepositoryProvider);
  }

  public static TransactionFormViewModel newInstance(TransactionRepository transactionRepository) {
    return new TransactionFormViewModel(transactionRepository);
  }
}
