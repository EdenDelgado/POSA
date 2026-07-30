package pe.pcs.cursopv.presentation.ui.reportemensual;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteTicketMensualUseCase;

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
public final class ReporteMensualViewModel_Factory implements Factory<ReporteMensualViewModel> {
  private final Provider<ReporteTicketMensualUseCase> reporteTicketMensualUseCaseProvider;

  public ReporteMensualViewModel_Factory(
      Provider<ReporteTicketMensualUseCase> reporteTicketMensualUseCaseProvider) {
    this.reporteTicketMensualUseCaseProvider = reporteTicketMensualUseCaseProvider;
  }

  @Override
  public ReporteMensualViewModel get() {
    return newInstance(reporteTicketMensualUseCaseProvider.get());
  }

  public static ReporteMensualViewModel_Factory create(
      javax.inject.Provider<ReporteTicketMensualUseCase> reporteTicketMensualUseCaseProvider) {
    return new ReporteMensualViewModel_Factory(Providers.asDaggerProvider(reporteTicketMensualUseCaseProvider));
  }

  public static ReporteMensualViewModel_Factory create(
      Provider<ReporteTicketMensualUseCase> reporteTicketMensualUseCaseProvider) {
    return new ReporteMensualViewModel_Factory(reporteTicketMensualUseCaseProvider);
  }

  public static ReporteMensualViewModel newInstance(
      ReporteTicketMensualUseCase reporteTicketMensualUseCase) {
    return new ReporteMensualViewModel(reporteTicketMensualUseCase);
  }
}
