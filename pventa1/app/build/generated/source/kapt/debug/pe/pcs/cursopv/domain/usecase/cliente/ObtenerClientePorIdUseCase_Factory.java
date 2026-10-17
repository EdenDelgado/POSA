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
public final class ObtenerClientePorIdUseCase_Factory implements Factory<ObtenerClientePorIdUseCase> {
  private final Provider<ClienteRepository> clienteRepositoryProvider;

  public ObtenerClientePorIdUseCase_Factory(Provider<ClienteRepository> clienteRepositoryProvider) {
    this.clienteRepositoryProvider = clienteRepositoryProvider;
  }

  @Override
  public ObtenerClientePorIdUseCase get() {
    return newInstance(clienteRepositoryProvider.get());
  }

  public static ObtenerClientePorIdUseCase_Factory create(
      javax.inject.Provider<ClienteRepository> clienteRepositoryProvider) {
    return new ObtenerClientePorIdUseCase_Factory(Providers.asDaggerProvider(clienteRepositoryProvider));
  }

  public static ObtenerClientePorIdUseCase_Factory create(
      Provider<ClienteRepository> clienteRepositoryProvider) {
    return new ObtenerClientePorIdUseCase_Factory(clienteRepositoryProvider);
  }

  public static ObtenerClientePorIdUseCase newInstance(ClienteRepository clienteRepository) {
    return new ObtenerClientePorIdUseCase(clienteRepository);
  }
}
