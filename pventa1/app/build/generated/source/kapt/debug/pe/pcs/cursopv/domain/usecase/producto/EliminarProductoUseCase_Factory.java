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
public final class EliminarProductoUseCase_Factory implements Factory<EliminarProductoUseCase> {
  private final Provider<ProductoRepository> repositoryProvider;

  public EliminarProductoUseCase_Factory(Provider<ProductoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public EliminarProductoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static EliminarProductoUseCase_Factory create(
      javax.inject.Provider<ProductoRepository> repositoryProvider) {
    return new EliminarProductoUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static EliminarProductoUseCase_Factory create(
      Provider<ProductoRepository> repositoryProvider) {
    return new EliminarProductoUseCase_Factory(repositoryProvider);
  }

  public static EliminarProductoUseCase newInstance(ProductoRepository repository) {
    return new EliminarProductoUseCase(repository);
  }
}
