package pe.pcs.cursopv.presentation.ui.home;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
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
public final class BuscarClienteViewModel_Factory implements Factory<BuscarClienteViewModel> {
  private final Provider<ListarClienteUseCase> listarClienteUseCaseProvider;

  public BuscarClienteViewModel_Factory(
      Provider<ListarClienteUseCase> listarClienteUseCaseProvider) {
    this.listarClienteUseCaseProvider = listarClienteUseCaseProvider;
  }

  @Override
  public BuscarClienteViewModel get() {
    return newInstance(listarClienteUseCaseProvider.get());
  }

  public static BuscarClienteViewModel_Factory create(
      javax.inject.Provider<ListarClienteUseCase> listarClienteUseCaseProvider) {
    return new BuscarClienteViewModel_Factory(Providers.asDaggerProvider(listarClienteUseCaseProvider));
  }

  public static BuscarClienteViewModel_Factory create(
      Provider<ListarClienteUseCase> listarClienteUseCaseProvider) {
    return new BuscarClienteViewModel_Factory(listarClienteUseCaseProvider);
  }

  public static BuscarClienteViewModel newInstance(ListarClienteUseCase listarClienteUseCase) {
    return new BuscarClienteViewModel(listarClienteUseCase);
  }
}
