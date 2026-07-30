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
public final class ReporteVentaMensualUseCase_Factory implements Factory<ReporteVentaMensualUseCase> {
  private final Provider<TicketRepository> ticketRepositoryProvider;

  public ReporteVentaMensualUseCase_Factory(Provider<TicketRepository> ticketRepositoryProvider) {
    this.ticketRepositoryProvider = ticketRepositoryProvider;
  }

  @Override
  public ReporteVentaMensualUseCase get() {
    return newInstance(ticketRepositoryProvider.get());
  }

  public static ReporteVentaMensualUseCase_Factory create(
      javax.inject.Provider<TicketRepository> ticketRepositoryProvider) {
    return new ReporteVentaMensualUseCase_Factory(Providers.asDaggerProvider(ticketRepositoryProvider));
  }

  public static ReporteVentaMensualUseCase_Factory create(
      Provider<TicketRepository> ticketRepositoryProvider) {
    return new ReporteVentaMensualUseCase_Factory(ticketRepositoryProvider);
  }

  public static ReporteVentaMensualUseCase newInstance(TicketRepository ticketRepository) {
    return new ReporteVentaMensualUseCase(ticketRepository);
  }
}
