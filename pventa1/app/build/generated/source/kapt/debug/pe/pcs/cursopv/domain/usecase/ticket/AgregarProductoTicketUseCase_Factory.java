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
public final class AgregarProductoTicketUseCase_Factory implements Factory<AgregarProductoTicketUseCase> {
  private final Provider<TicketRepository> repositoryProvider;

  public AgregarProductoTicketUseCase_Factory(Provider<TicketRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AgregarProductoTicketUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static AgregarProductoTicketUseCase_Factory create(
      javax.inject.Provider<TicketRepository> repositoryProvider) {
    return new AgregarProductoTicketUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static AgregarProductoTicketUseCase_Factory create(
      Provider<TicketRepository> repositoryProvider) {
    return new AgregarProductoTicketUseCase_Factory(repositoryProvider);
  }

  public static AgregarProductoTicketUseCase newInstance(TicketRepository repository) {
    return new AgregarProductoTicketUseCase(repository);
  }
}
