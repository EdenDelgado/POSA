package pe.pcs.cursopv.presentation.ui.producto;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.producto.GrabarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ObtenerProductoPorIdUseCase;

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
public final class OperacionProductoViewModel_Factory implements Factory<OperacionProductoViewModel> {
  private final Provider<GrabarProductoUseCase> grabarProductoUseCaseProvider;

  private final Provider<ObtenerProductoPorIdUseCase> obtenerProductoPorIdUseCaseProvider;

  public OperacionProductoViewModel_Factory(
      Provider<GrabarProductoUseCase> grabarProductoUseCaseProvider,
      Provider<ObtenerProductoPorIdUseCase> obtenerProductoPorIdUseCaseProvider) {
    this.grabarProductoUseCaseProvider = grabarProductoUseCaseProvider;
    this.obtenerProductoPorIdUseCaseProvider = obtenerProductoPorIdUseCaseProvider;
  }

  @Override
  public OperacionProductoViewModel get() {
    return newInstance(grabarProductoUseCaseProvider.get(), obtenerProductoPorIdUseCaseProvider.get());
  }

  public static OperacionProductoViewModel_Factory create(
      javax.inject.Provider<GrabarProductoUseCase> grabarProductoUseCaseProvider,
      javax.inject.Provider<ObtenerProductoPorIdUseCase> obtenerProductoPorIdUseCaseProvider) {
    return new OperacionProductoViewModel_Factory(Providers.asDaggerProvider(grabarProductoUseCaseProvider), Providers.asDaggerProvider(obtenerProductoPorIdUseCaseProvider));
  }

  public static OperacionProductoViewModel_Factory create(
      Provider<GrabarProductoUseCase> grabarProductoUseCaseProvider,
      Provider<ObtenerProductoPorIdUseCase> obtenerProductoPorIdUseCaseProvider) {
    return new OperacionProductoViewModel_Factory(grabarProductoUseCaseProvider, obtenerProductoPorIdUseCaseProvider);
  }

  public static OperacionProductoViewModel newInstance(GrabarProductoUseCase grabarProductoUseCase,
      ObtenerProductoPorIdUseCase obtenerProductoPorIdUseCase) {
    return new OperacionProductoViewModel(grabarProductoUseCase, obtenerProductoPorIdUseCase);
  }
}
