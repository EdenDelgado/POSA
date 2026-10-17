package pe.pcs.cursopv.domain.usecase.venta;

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
public final class AnularVentaUseCase_Factory implements Factory<AnularVentaUseCase> {
  private final Provider<TicketRepository> ticketRepositoryProvider;

  public AnularVentaUseCase_Factory(Provider<TicketRepository> ticketRepositoryProvider) {
    this.ticketRepositoryProvider = ticketRepositoryProvider;
  }

  @Override
  public AnularVentaUseCase get() {
    return newInstance(ticketRepositoryProvider.get());
  }

  public static AnularVentaUseCase_Factory create(
      javax.inject.Provider<TicketRepository> ticketRepositoryProvider) {
    return new AnularVentaUseCase_Factory(Providers.asDaggerProvider(ticketRepositoryProvider));
  }

  public static AnularVentaUseCase_Factory create(
      Provider<TicketRepository> ticketRepositoryProvider) {
    return new AnularVentaUseCase_Factory(ticketRepositoryProvider);
  }

  public static AnularVentaUseCase newInstance(TicketRepository ticketRepository) {
    return new AnularVentaUseCase(ticketRepository);
  }
}
