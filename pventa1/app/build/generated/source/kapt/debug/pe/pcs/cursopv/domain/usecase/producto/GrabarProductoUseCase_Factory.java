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
public final class GrabarProductoUseCase_Factory implements Factory<GrabarProductoUseCase> {
  private final Provider<ProductoRepository> repositoryProvider;

  public GrabarProductoUseCase_Factory(Provider<ProductoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GrabarProductoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GrabarProductoUseCase_Factory create(
      javax.inject.Provider<ProductoRepository> repositoryProvider) {
    return new GrabarProductoUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static GrabarProductoUseCase_Factory create(
      Provider<ProductoRepository> repositoryProvider) {
    return new GrabarProductoUseCase_Factory(repositoryProvider);
  }

  public static GrabarProductoUseCase newInstance(ProductoRepository repository) {
    return new GrabarProductoUseCase(repository);
  }
}
