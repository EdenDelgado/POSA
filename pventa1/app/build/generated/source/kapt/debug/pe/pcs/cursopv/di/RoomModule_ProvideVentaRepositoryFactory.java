package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.VentaDao;
import pe.pcs.cursopv.domain.repository.VentaRepository;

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
public final class RoomModule_ProvideVentaRepositoryFactory implements Factory<VentaRepository> {
  private final Provider<VentaDao> daoProvider;

  public RoomModule_ProvideVentaRepositoryFactory(Provider<VentaDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public VentaRepository get() {
    return provideVentaRepository(daoProvider.get());
  }

  public static RoomModule_ProvideVentaRepositoryFactory create(
      javax.inject.Provider<VentaDao> daoProvider) {
    return new RoomModule_ProvideVentaRepositoryFactory(Providers.asDaggerProvider(daoProvider));
  }

  public static RoomModule_ProvideVentaRepositoryFactory create(Provider<VentaDao> daoProvider) {
    return new RoomModule_ProvideVentaRepositoryFactory(daoProvider);
  }

  public static VentaRepository provideVentaRepository(VentaDao dao) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideVentaRepository(dao));
  }
}
