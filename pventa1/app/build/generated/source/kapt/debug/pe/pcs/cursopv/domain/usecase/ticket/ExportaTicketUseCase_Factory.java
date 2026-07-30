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
public final class ExportaTicketUseCase_Factory implements Factory<ExportaTicketUseCase> {
  private final Provider<TicketRepository> ticketRepositoryProvider;

  public ExportaTicketUseCase_Factory(Provider<TicketRepository> ticketRepositoryProvider) {
    this.ticketRepositoryProvider = ticketRepositoryProvider;
  }

  @Override
  public ExportaTicketUseCase get() {
    return newInstance(ticketRepositoryProvider.get());
  }

  public static ExportaTicketUseCase_Factory create(
      javax.inject.Provider<TicketRepository> ticketRepositoryProvider) {
    return new ExportaTicketUseCase_Factory(Providers.asDaggerProvider(ticketRepositoryProvider));
  }

  public static ExportaTicketUseCase_Factory create(
      Provider<TicketRepository> ticketRepositoryProvider) {
    return new ExportaTicketUseCase_Factory(ticketRepositoryProvider);
  }

  public static ExportaTicketUseCase newInstance(TicketRepository ticketRepository) {
    return new ExportaTicketUseCase(ticketRepository);
  }
}
