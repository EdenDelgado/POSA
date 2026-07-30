package pe.pcs.cursopv.domain.usecase.venta;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.VentaRepository;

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
public final class GrabarVentaUseCase_Factory implements Factory<GrabarVentaUseCase> {
  private final Provider<VentaRepository> ventaRepositoryProvider;

  public GrabarVentaUseCase_Factory(Provider<VentaRepository> ventaRepositoryProvider) {
    this.ventaRepositoryProvider = ventaRepositoryProvider;
  }

  @Override
  public GrabarVentaUseCase get() {
    return newInstance(ventaRepositoryProvider.get());
  }

  public static GrabarVentaUseCase_Factory create(
      javax.inject.Provider<VentaRepository> ventaRepositoryProvider) {
    return new GrabarVentaUseCase_Factory(Providers.asDaggerProvider(ventaRepositoryProvider));
  }

  public static GrabarVentaUseCase_Factory create(
      Provider<VentaRepository> ventaRepositoryProvider) {
    return new GrabarVentaUseCase_Factory(ventaRepositoryProvider);
  }

  public static GrabarVentaUseCase newInstance(VentaRepository ventaRepository) {
    return new GrabarVentaUseCase(ventaRepository);
  }
}
