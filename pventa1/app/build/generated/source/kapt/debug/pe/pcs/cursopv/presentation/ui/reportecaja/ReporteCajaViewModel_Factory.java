package pe.pcs.cursopv.presentation.ui.reportecaja;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteCajaUseCase;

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
public final class ReporteCajaViewModel_Factory implements Factory<ReporteCajaViewModel> {
  private final Provider<ReporteCajaUseCase> reporteCajaUseCaseProvider;

  public ReporteCajaViewModel_Factory(Provider<ReporteCajaUseCase> reporteCajaUseCaseProvider) {
    this.reporteCajaUseCaseProvider = reporteCajaUseCaseProvider;
  }

  @Override
  public ReporteCajaViewModel get() {
    return newInstance(reporteCajaUseCaseProvider.get());
  }

  public static ReporteCajaViewModel_Factory create(
      javax.inject.Provider<ReporteCajaUseCase> reporteCajaUseCaseProvider) {
    return new ReporteCajaViewModel_Factory(Providers.asDaggerProvider(reporteCajaUseCaseProvider));
  }

  public static ReporteCajaViewModel_Factory create(
      Provider<ReporteCajaUseCase> reporteCajaUseCaseProvider) {
    return new ReporteCajaViewModel_Factory(reporteCajaUseCaseProvider);
  }

  public static ReporteCajaViewModel newInstance(ReporteCajaUseCase reporteCajaUseCase) {
    return new ReporteCajaViewModel(reporteCajaUseCase);
  }
}
