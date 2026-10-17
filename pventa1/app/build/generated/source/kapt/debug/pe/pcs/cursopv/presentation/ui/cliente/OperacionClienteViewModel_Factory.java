package pe.pcs.cursopv.presentation.ui.cliente;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.cliente.GrabarClienteUseCase;
import pe.pcs.cursopv.domain.usecase.cliente.ObtenerClientePorIdUseCase;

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
public final class OperacionClienteViewModel_Factory implements Factory<OperacionClienteViewModel> {
  private final Provider<GrabarClienteUseCase> grabarClienteUseCaseProvider;

  private final Provider<ObtenerClientePorIdUseCase> obtenerClientePorIdUseCaseProvider;

  public OperacionClienteViewModel_Factory(
      Provider<GrabarClienteUseCase> grabarClienteUseCaseProvider,
      Provider<ObtenerClientePorIdUseCase> obtenerClientePorIdUseCaseProvider) {
    this.grabarClienteUseCaseProvider = grabarClienteUseCaseProvider;
    this.obtenerClientePorIdUseCaseProvider = obtenerClientePorIdUseCaseProvider;
  }

  @Override
  public OperacionClienteViewModel get() {
    return newInstance(grabarClienteUseCaseProvider.get(), obtenerClientePorIdUseCaseProvider.get());
  }

  public static OperacionClienteViewModel_Factory create(
      javax.inject.Provider<GrabarClienteUseCase> grabarClienteUseCaseProvider,
      javax.inject.Provider<ObtenerClientePorIdUseCase> obtenerClientePorIdUseCaseProvider) {
    return new OperacionClienteViewModel_Factory(Providers.asDaggerProvider(grabarClienteUseCaseProvider), Providers.asDaggerProvider(obtenerClientePorIdUseCaseProvider));
  }

  public static OperacionClienteViewModel_Factory create(
      Provider<GrabarClienteUseCase> grabarClienteUseCaseProvider,
      Provider<ObtenerClientePorIdUseCase> obtenerClientePorIdUseCaseProvider) {
    return new OperacionClienteViewModel_Factory(grabarClienteUseCaseProvider, obtenerClientePorIdUseCaseProvider);
  }

  public static OperacionClienteViewModel newInstance(GrabarClienteUseCase grabarClienteUseCase,
      ObtenerClientePorIdUseCase obtenerClientePorIdUseCase) {
    return new OperacionClienteViewModel(grabarClienteUseCase, obtenerClientePorIdUseCase);
  }
}
