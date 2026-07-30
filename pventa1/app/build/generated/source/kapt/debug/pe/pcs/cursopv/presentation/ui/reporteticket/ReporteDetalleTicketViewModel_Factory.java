package pe.pcs.cursopv.presentation.ui.reporteticket;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.ticket.AgregarProductoTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ModificarProductoTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ObtenerTicketPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleTicketUseCase;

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
public final class ReporteDetalleTicketViewModel_Factory implements Factory<ReporteDetalleTicketViewModel> {
  private final Provider<ReporteDetalleTicketUseCase> reporteDetalleTicketUseCaseProvider;

  private final Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider;

  private final Provider<ModificarProductoTicketUseCase> modificarProductoTicketUseCaseProvider;

  private final Provider<AgregarProductoTicketUseCase> agregarProductoTicketUseCaseProvider;

  public ReporteDetalleTicketViewModel_Factory(
      Provider<ReporteDetalleTicketUseCase> reporteDetalleTicketUseCaseProvider,
      Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      Provider<ModificarProductoTicketUseCase> modificarProductoTicketUseCaseProvider,
      Provider<AgregarProductoTicketUseCase> agregarProductoTicketUseCaseProvider) {
    this.reporteDetalleTicketUseCaseProvider = reporteDetalleTicketUseCaseProvider;
    this.obtenerTicketPorIdUseCaseProvider = obtenerTicketPorIdUseCaseProvider;
    this.modificarProductoTicketUseCaseProvider = modificarProductoTicketUseCaseProvider;
    this.agregarProductoTicketUseCaseProvider = agregarProductoTicketUseCaseProvider;
  }

  @Override
  public ReporteDetalleTicketViewModel get() {
    return newInstance(reporteDetalleTicketUseCaseProvider.get(), obtenerTicketPorIdUseCaseProvider.get(), modificarProductoTicketUseCaseProvider.get(), agregarProductoTicketUseCaseProvider.get());
  }

  public static ReporteDetalleTicketViewModel_Factory create(
      javax.inject.Provider<ReporteDetalleTicketUseCase> reporteDetalleTicketUseCaseProvider,
      javax.inject.Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      javax.inject.Provider<ModificarProductoTicketUseCase> modificarProductoTicketUseCaseProvider,
      javax.inject.Provider<AgregarProductoTicketUseCase> agregarProductoTicketUseCaseProvider) {
    return new ReporteDetalleTicketViewModel_Factory(Providers.asDaggerProvider(reporteDetalleTicketUseCaseProvider), Providers.asDaggerProvider(obtenerTicketPorIdUseCaseProvider), Providers.asDaggerProvider(modificarProductoTicketUseCaseProvider), Providers.asDaggerProvider(agregarProductoTicketUseCaseProvider));
  }

  public static ReporteDetalleTicketViewModel_Factory create(
      Provider<ReporteDetalleTicketUseCase> reporteDetalleTicketUseCaseProvider,
      Provider<ObtenerTicketPorIdUseCase> obtenerTicketPorIdUseCaseProvider,
      Provider<ModificarProductoTicketUseCase> modificarProductoTicketUseCaseProvider,
      Provider<AgregarProductoTicketUseCase> agregarProductoTicketUseCaseProvider) {
    return new ReporteDetalleTicketViewModel_Factory(reporteDetalleTicketUseCaseProvider, obtenerTicketPorIdUseCaseProvider, modificarProductoTicketUseCaseProvider, agregarProductoTicketUseCaseProvider);
  }

  public static ReporteDetalleTicketViewModel newInstance(
      ReporteDetalleTicketUseCase reporteDetalleTicketUseCase,
      ObtenerTicketPorIdUseCase obtenerTicketPorIdUseCase,
      ModificarProductoTicketUseCase modificarProductoTicketUseCase,
      AgregarProductoTicketUseCase agregarProductoTicketUseCase) {
    return new ReporteDetalleTicketViewModel(reporteDetalleTicketUseCase, obtenerTicketPorIdUseCase, modificarProductoTicketUseCase, agregarProductoTicketUseCase);
  }
}
