package pe.pcs.cursopv.presentation.ui.reporteticket;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.ticket.AnularTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ObtenerTicketPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.TicketVentaUseCase;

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
public final class ReporteTicketViewModel_Factory implements Factory<ReporteTicketViewModel> {
  private final Provider<ReporteTicketUseCase> reporteTicketUseCaseProvider;

  private final Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider;

  private final Provider<AnularTicketUseCase> anularTicketUseCaseProvider;

  private final Provider<TicketVentaUseCase> ticketVentaUseCaseProvider;

  public ReporteTicketViewModel_Factory(Provider<ReporteTicketUseCase> reporteTicketUseCaseProvider,
      Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      Provider<AnularTicketUseCase> anularTicketUseCaseProvider,
      Provider<TicketVentaUseCase> ticketVentaUseCaseProvider) {
    this.reporteTicketUseCaseProvider = reporteTicketUseCaseProvider;
    this.obtenerTicketPorIdUseCaseProvider = obtenerTicketPorIdUseCaseProvider;
    this.anularTicketUseCaseProvider = anularTicketUseCaseProvider;
    this.ticketVentaUseCaseProvider = ticketVentaUseCaseProvider;
  }

  @Override
  public ReporteTicketViewModel get() {
    return newInstance(reporteTicketUseCaseProvider.get(), obtenerTicketPorIdUseCaseProvider.get(), anularTicketUseCaseProvider.get(), ticketVentaUseCaseProvider.get());
  }

  public static ReporteTicketViewModel_Factory create(
      javax.inject.Provider<ReporteTicketUseCase> reporteTicketUseCaseProvider,
      javax.inject.Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      javax.inject.Provider<AnularTicketUseCase> anularTicketUseCaseProvider,
      javax.inject.Provider<TicketVentaUseCase> ticketVentaUseCaseProvider) {
    return new ReporteTicketViewModel_Factory(Providers.asDaggerProvider(reporteTicketUseCaseProvider), Providers.asDaggerProvider(obtenerTicketPorIdUseCaseProvider), Providers.asDaggerProvider(anularTicketUseCaseProvider), Providers.asDaggerProvider(ticketVentaUseCaseProvider));
  }

  public static ReporteTicketViewModel_Factory create(
      Provider<ReporteTicketUseCase> reporteTicketUseCaseProvider,
      Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      Provider<AnularTicketUseCase> anularTicketUseCaseProvider,
      Provider<TicketVentaUseCase> ticketVentaUseCaseProvider) {
    return new ReporteTicketViewModel_Factory(reporteTicketUseCaseProvider, obtenerTicketPorIdUseCaseProvider, anularTicketUseCaseProvider, ticketVentaUseCaseProvider);
  }

  public static ReporteTicketViewModel newInstance(ReporteTicketUseCase reporteTicketUseCase,
      ObtenerTicketPorIdUseCase obtenerTicketPorIdUseCase, AnularTicketUseCase anularTicketUseCase,
      TicketVentaUseCase ticketVentaUseCase) {
    return new ReporteTicketViewModel(reporteTicketUseCase, obtenerTicketPorIdUseCase, anularTicketUseCase, ticketVentaUseCase);
  }
}
