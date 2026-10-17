package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ProductoDao;
import pe.pcs.cursopv.domain.repository.ProductoRepository;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RoomModule_ProvideProductoRepositoryFactory implements Factory<ProductoRepository> {
  private final Provider<ProductoDao> daoProvider;

  public RoomModule_ProvideProductoRepositoryFactory(Provider<ProductoDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ProductoRepository get() {
    return provideProductoRepository(daoProvider.get());
  }

  public static RoomModule_ProvideProductoRepositoryFactory create(
      javax.inject.Provider<ProductoDao> daoProvider) {
    return new RoomModule_ProvideProductoRepositoryFactory(Providers.asDaggerProvider(daoProvider));
  }

  public static RoomModule_ProvideProductoRepositoryFactory create(
      Provider<ProductoDao> daoProvider) {
    return new RoomModule_ProvideProductoRepositoryFactory(daoProvider);
  }

  public static ProductoRepository provideProductoRepository(ProductoDao dao) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideProductoRepository(dao));
  }
}
