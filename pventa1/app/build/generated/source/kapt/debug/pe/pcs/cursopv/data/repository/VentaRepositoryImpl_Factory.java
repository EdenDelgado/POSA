package pe.pcs.cursopv.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.VentaDao;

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
public final class VentaRepositoryImpl_Factory implements Factory<VentaRepositoryImpl> {
  private final Provider<VentaDao> ventaDaoProvider;

  public VentaRepositoryImpl_Factory(Provider<VentaDao> ventaDaoProvider) {
    this.ventaDaoProvider = ventaDaoProvider;
  }

  @Override
  public VentaRepositoryImpl get() {
    return newInstance(ventaDaoProvider.get());
  }

  public static VentaRepositoryImpl_Factory create(
      javax.inject.Provider<VentaDao> ventaDaoProvider) {
    return new VentaRepositoryImpl_Factory(Providers.asDaggerProvider(ventaDaoProvider));
  }

  public static VentaRepositoryImpl_Factory create(Provider<VentaDao> ventaDaoProvider) {
    return new VentaRepositoryImpl_Factory(ventaDaoProvider);
  }

  public static VentaRepositoryImpl newInstance(VentaDao ventaDao) {
    return new VentaRepositoryImpl(ventaDao);
  }
}
