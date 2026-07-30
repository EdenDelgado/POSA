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
public final class ObtenerProductoPorIdUseCase_Factory implements Factory<ObtenerProductoPorIdUseCase> {
  private final Provider<ProductoRepository> repositoryProvider;

  public ObtenerProductoPorIdUseCase_Factory(Provider<ProductoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObtenerProductoPorIdUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObtenerProductoPorIdUseCase_Factory create(
      javax.inject.Provider<ProductoRepository> repositoryProvider) {
    return new ObtenerProductoPorIdUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static ObtenerProductoPorIdUseCase_Factory create(
      Provider<ProductoRepository> repositoryProvider) {
    return new ObtenerProductoPorIdUseCase_Factory(repositoryProvider);
  }

  public static ObtenerProductoPorIdUseCase newInstance(ProductoRepository repository) {
    return new ObtenerProductoPorIdUseCase(repository);
  }
}
