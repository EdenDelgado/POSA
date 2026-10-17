package pe.pcs.cursopv.presentation.ui.reporteticket;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.empresa.ObtenerEmpresaUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ExportaTicketUseCase;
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
public final class ExportaTicketViewModel_Factory implements Factory<ExportaTicketViewModel> {
  private final Provider<ExportaTicketUseCase> exportaTicketUseCaseProvider;

  private final Provider<TicketVentaUseCase> ticketVentaUseCaseProvider;

  private final Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider;

  public ExportaTicketViewModel_Factory(Provider<ExportaTicketUseCase> exportaTicketUseCaseProvider,
      Provider<TicketVentaUseCase> ticketVentaUseCaseProvider,
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    this.exportaTicketUseCaseProvider = exportaTicketUseCaseProvider;
    this.ticketVentaUseCaseProvider = ticketVentaUseCaseProvider;
    this.obtenerEmpresaUseCaseProvider = obtenerEmpresaUseCaseProvider;
  }

  @Override
  public ExportaTicketViewModel get() {
    return newInstance(exportaTicketUseCaseProvider.get(), ticketVentaUseCaseProvider.get(), obtenerEmpresaUseCaseProvider.get());
  }

  public static ExportaTicketViewModel_Factory create(
      javax.inject.Provider<ExportaTicketUseCase> exportaTicketUseCaseProvider,
      javax.inject.Provider<TicketVentaUseCase> ticketVentaUseCaseProvider,
      javax.inject.Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new ExportaTicketViewModel_Factory(Providers.asDaggerProvider(exportaTicketUseCaseProvider), Providers.asDaggerProvider(ticketVentaUseCaseProvider), Providers.asDaggerProvider(obtenerEmpresaUseCaseProvider));
  }

  public static ExportaTicketViewModel_Factory create(
      Provider<ExportaTicketUseCase> exportaTicketUseCaseProvider,
      Provider<TicketVentaUseCase> ticketVentaUseCaseProvider,
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new ExportaTicketViewModel_Factory(exportaTicketUseCaseProvider, ticketVentaUseCaseProvider, obtenerEmpresaUseCaseProvider);
  }

  public static ExportaTicketViewModel newInstance(ExportaTicketUseCase exportaTicketUseCase,
      TicketVentaUseCase ticketVentaUseCase, ObtenerEmpresaUseCase obtenerEmpresaUseCase) {
    return new ExportaTicketViewModel(exportaTicketUseCase, ticketVentaUseCase, obtenerEmpresaUseCase);
  }
}
