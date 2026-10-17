package pe.pcs.cursopv.presentation.ui.producto;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.producto.EliminarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ListarProductoUseCase;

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
public final class ProductoViewModel_Factory implements Factory<ProductoViewModel> {
  private final Provider<ListarProductoUseCase> listarProductoUseCaseProvider;

  private final Provider<EliminarProductoUseCase> eliminarProductoUseCaseProvider;

  public ProductoViewModel_Factory(Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      Provider<EliminarProductoUseCase> eliminarProductoUseCaseProvider) {
    this.listarProductoUseCaseProvider = listarProductoUseCaseProvider;
    this.eliminarProductoUseCaseProvider = eliminarProductoUseCaseProvider;
  }

  @Override
  public ProductoViewModel get() {
    return newInstance(listarProductoUseCaseProvider.get(), eliminarProductoUseCaseProvider.get());
  }

  public static ProductoViewModel_Factory create(
      javax.inject.Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      javax.inject.Provider<EliminarProductoUseCase> eliminarProductoUseCaseProvider) {
    return new ProductoViewModel_Factory(Providers.asDaggerProvider(listarProductoUseCaseProvider), Providers.asDaggerProvider(eliminarProductoUseCaseProvider));
  }

  public static ProductoViewModel_Factory create(
      Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      Provider<EliminarProductoUseCase> eliminarProductoUseCaseProvider) {
    return new ProductoViewModel_Factory(listarProductoUseCaseProvider, eliminarProductoUseCaseProvider);
  }

  public static ProductoViewModel newInstance(ListarProductoUseCase listarProductoUseCase,
      EliminarProductoUseCase eliminarProductoUseCase) {
    return new ProductoViewModel(listarProductoUseCase, eliminarProductoUseCase);
  }
}
