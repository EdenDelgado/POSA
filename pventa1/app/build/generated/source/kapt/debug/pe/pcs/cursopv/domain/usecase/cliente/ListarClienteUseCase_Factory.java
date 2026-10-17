package pe.pcs.cursopv.domain.usecase.cliente;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.ClienteRepository;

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
public final class ListarClienteUseCase_Factory implements Factory<ListarClienteUseCase> {
  private final Provider<ClienteRepository> clienteRepositoryProvider;

  public ListarClienteUseCase_Factory(Provider<ClienteRepository> clienteRepositoryProvider) {
    this.clienteRepositoryProvider = clienteRepositoryProvider;
  }

  @Override
  public ListarClienteUseCase get() {
    return newInstance(clienteRepositoryProvider.get());
  }

  public static ListarClienteUseCase_Factory create(
      javax.inject.Provider<ClienteRepository> clienteRepositoryProvider) {
    return new ListarClienteUseCase_Factory(Providers.asDaggerProvider(clienteRepositoryProvider));
  }

  public static ListarClienteUseCase_Factory create(
      Provider<ClienteRepository> clienteRepositoryProvider) {
    return new ListarClienteUseCase_Factory(clienteRepositoryProvider);
  }

  public static ListarClienteUseCase newInstance(ClienteRepository clienteRepository) {
    return new ListarClienteUseCase(clienteRepository);
  }
}
