package pe.pcs.cursopv.presentation.ui.cliente;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.cliente.EliminarClienteUseCase;
import pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase;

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
public final class ClienteViewModel_Factory implements Factory<ClienteViewModel> {
  private final Provider<ListarClienteUseCase> listarClienteUseCaseProvider;

  private final Provider<EliminarClienteUseCase> eliminarClienteUseCaseProvider;

  public ClienteViewModel_Factory(Provider<ListarClienteUseCase> listarClienteUseCaseProvider,
      Provider<EliminarClienteUseCase> eliminarClienteUseCaseProvider) {
    this.listarClienteUseCaseProvider = listarClienteUseCaseProvider;
    this.eliminarClienteUseCaseProvider = eliminarClienteUseCaseProvider;
  }

  @Override
  public ClienteViewModel get() {
    return newInstance(listarClienteUseCaseProvider.get(), eliminarClienteUseCaseProvider.get());
  }

  public static ClienteViewModel_Factory create(
      javax.inject.Provider<ListarClienteUseCase> listarClienteUseCaseProvider,
      javax.inject.Provider<EliminarClienteUseCase> eliminarClienteUseCaseProvider) {
    return new ClienteViewModel_Factory(Providers.asDaggerProvider(listarClienteUseCaseProvider), Providers.asDaggerProvider(eliminarClienteUseCaseProvider));
  }

  public static ClienteViewModel_Factory create(
      Provider<ListarClienteUseCase> listarClienteUseCaseProvider,
      Provider<EliminarClienteUseCase> eliminarClienteUseCaseProvider) {
    return new ClienteViewModel_Factory(listarClienteUseCaseProvider, eliminarClienteUseCaseProvider);
  }

  public static ClienteViewModel newInstance(ListarClienteUseCase listarClienteUseCase,
      EliminarClienteUseCase eliminarClienteUseCase) {
    return new ClienteViewModel(listarClienteUseCase, eliminarClienteUseCase);
  }
}
