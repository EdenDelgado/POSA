package pe.pcs.cursopv.domain.usecase.ticket;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.TicketRepository;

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
public final class ReporteDetalleVentaUseCase_Factory implements Factory<ReporteDetalleVentaUseCase> {
  private final Provider<TicketRepository> ticketRepositoryProvider;

  public ReporteDetalleVentaUseCase_Factory(Provider<TicketRepository> ticketRepositoryProvider) {
    this.ticketRepositoryProvider = ticketRepositoryProvider;
  }

  @Override
  public ReporteDetalleVentaUseCase get() {
    return newInstance(ticketRepositoryProvider.get());
  }

  public static ReporteDetalleVentaUseCase_Factory create(
      javax.inject.Provider<TicketRepository> ticketRepositoryProvider) {
    return new ReporteDetalleVentaUseCase_Factory(Providers.asDaggerProvider(ticketRepositoryProvider));
  }

  public static ReporteDetalleVentaUseCase_Factory create(
      Provider<TicketRepository> ticketRepositoryProvider) {
    return new ReporteDetalleVentaUseCase_Factory(ticketRepositoryProvider);
  }

  public static ReporteDetalleVentaUseCase newInstance(TicketRepository ticketRepository) {
    return new ReporteDetalleVentaUseCase(ticketRepository);
  }
}
