package pe.pcs.cursopv.domain.usecase.producto;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.ProductoRepository;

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
public final class ListarProductoUseCase_Factory implements Factory<ListarProductoUseCase> {
  private final Provider<ProductoRepository> repositoryProvider;

  public ListarProductoUseCase_Factory(Provider<ProductoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ListarProductoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ListarProductoUseCase_Factory create(
      javax.inject.Provider<ProductoRepository> repositoryProvider) {
    return new ListarProductoUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static ListarProductoUseCase_Factory create(
      Provider<ProductoRepository> repositoryProvider) {
    return new ListarProductoUseCase_Factory(repositoryProvider);
  }

  public static ListarProductoUseCase newInstance(ProductoRepository repository) {
    return new ListarProductoUseCase(repository);
  }
}
