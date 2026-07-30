package pe.pcs.cursopv.domain.usecase.impresora;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.ImpresoraRepository;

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
public final class ObtenerImpresoraUseCase_Factory implements Factory<ObtenerImpresoraUseCase> {
  private final Provider<ImpresoraRepository> impresoraRepositoryProvider;

  public ObtenerImpresoraUseCase_Factory(
      Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    this.impresoraRepositoryProvider = impresoraRepositoryProvider;
  }

  @Override
  public ObtenerImpresoraUseCase get() {
    return newInstance(impresoraRepositoryProvider.get());
  }

  public static ObtenerImpresoraUseCase_Factory create(
      javax.inject.Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    return new ObtenerImpresoraUseCase_Factory(Providers.asDaggerProvider(impresoraRepositoryProvider));
  }

  public static ObtenerImpresoraUseCase_Factory create(
      Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    return new ObtenerImpresoraUseCase_Factory(impresoraRepositoryProvider);
  }

  public static ObtenerImpresoraUseCase newInstance(ImpresoraRepository impresoraRepository) {
    return new ObtenerImpresoraUseCase(impresoraRepository);
  }
}
