package pe.pcs.cursopv.presentation.ui.reporteventa;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.ticket.ObtenerVentaPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleVentaUseCase;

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
public final class ReporteDetalleVentaViewModel_Factory implements Factory<ReporteDetalleVentaViewModel> {
  private final Provider<ReporteDetalleVentaUseCase> reporteDetalleVentaUseCaseProvider;

  private final Provider<ObtenerVentaPorIdUseCase> obtenerVentaPorIdUseCaseProvider;

  public ReporteDetalleVentaViewModel_Factory(
      Provider<ReporteDetalleVentaUseCase> reporteDetalleVentaUseCaseProvider,
      Provider<ObtenerVentaPorIdUseCase> obtenerVentaPorIdUseCaseProvider) {
    this.reporteDetalleVentaUseCaseProvider = reporteDetalleVentaUseCaseProvider;
    this.obtenerVentaPorIdUseCaseProvider = obtenerVentaPorIdUseCaseProvider;
  }

  @Override
  public ReporteDetalleVentaViewModel get() {
    return newInstance(reporteDetalleVentaUseCaseProvider.get(), obtenerVentaPorIdUseCaseProvider.get());
  }

  public static ReporteDetalleVentaViewModel_Factory create(
      javax.inject.Provider<ReporteDetalleVentaUseCase> reporteDetalleVentaUseCaseProvider,
      javax.inject.Provider<ObtenerVentaPorIdUseCase> obtenerVentaPorIdUseCaseProvider) {
    return new ReporteDetalleVentaViewModel_Factory(Providers.asDaggerProvider(reporteDetalleVentaUseCaseProvider), Providers.asDaggerProvider(obtenerVentaPorIdUseCaseProvider));
  }

  public static ReporteDetalleVentaViewModel_Factory create(
      Provider<ReporteDetalleVentaUseCase> reporteDetalleVentaUseCaseProvider,
      Provider<ObtenerVentaPorIdUseCase> obtenerVentaPorIdUseCaseProvider) {
    return new ReporteDetalleVentaViewModel_Factory(reporteDetalleVentaUseCaseProvider, obtenerVentaPorIdUseCaseProvider);
  }

  public static ReporteDetalleVentaViewModel newInstance(
      ReporteDetalleVentaUseCase reporteDetalleVentaUseCase,
      ObtenerVentaPorIdUseCase obtenerVentaPorIdUseCase) {
    return new ReporteDetalleVentaViewModel(reporteDetalleVentaUseCase, obtenerVentaPorIdUseCase);
  }
}
