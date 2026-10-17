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
public final class ModificarProductoTicketUseCase_Factory implements Factory<ModificarProductoTicketUseCase> {
  private final Provider<TicketRepository> repositoryProvider;

  public ModificarProductoTicketUseCase_Factory(Provider<TicketRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ModificarProductoTicketUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ModificarProductoTicketUseCase_Factory create(
      javax.inject.Provider<TicketRepository> repositoryProvider) {
    return new ModificarProductoTicketUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static ModificarProductoTicketUseCase_Factory create(
      Provider<TicketRepository> repositoryProvider) {
    return new ModificarProductoTicketUseCase_Factory(repositoryProvider);
  }

  public static ModificarProductoTicketUseCase newInstance(TicketRepository repository) {
    return new ModificarProductoTicketUseCase(repository);
  }
}
