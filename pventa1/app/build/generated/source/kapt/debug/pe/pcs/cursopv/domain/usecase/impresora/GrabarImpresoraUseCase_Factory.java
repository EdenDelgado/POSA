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
public final class GrabarImpresoraUseCase_Factory implements Factory<GrabarImpresoraUseCase> {
  private final Provider<ImpresoraRepository> impresoraRepositoryProvider;

  public GrabarImpresoraUseCase_Factory(Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    this.impresoraRepositoryProvider = impresoraRepositoryProvider;
  }

  @Override
  public GrabarImpresoraUseCase get() {
    return newInstance(impresoraRepositoryProvider.get());
  }

  public static GrabarImpresoraUseCase_Factory create(
      javax.inject.Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    return new GrabarImpresoraUseCase_Factory(Providers.asDaggerProvider(impresoraRepositoryProvider));
  }

  public static GrabarImpresoraUseCase_Factory create(
      Provider<ImpresoraRepository> impresoraRepositoryProvider) {
    return new GrabarImpresoraUseCase_Factory(impresoraRepositoryProvider);
  }

  public static GrabarImpresoraUseCase newInstance(ImpresoraRepository impresoraRepository) {
    return new GrabarImpresoraUseCase(impresoraRepository);
  }
}
