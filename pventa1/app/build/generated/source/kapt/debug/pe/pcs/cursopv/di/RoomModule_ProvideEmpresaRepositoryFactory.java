package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.storage.LocalDataStore;
import pe.pcs.cursopv.domain.repository.EmpresaRepository;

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
public final class RoomModule_ProvideEmpresaRepositoryFactory implements Factory<EmpresaRepository> {
  private final Provider<LocalDataStore> dataSotreProvider;

  public RoomModule_ProvideEmpresaRepositoryFactory(Provider<LocalDataStore> dataSotreProvider) {
    this.dataSotreProvider = dataSotreProvider;
  }

  @Override
  public EmpresaRepository get() {
    return provideEmpresaRepository(dataSotreProvider.get());
  }

  public static RoomModule_ProvideEmpresaRepositoryFactory create(
      javax.inject.Provider<LocalDataStore> dataSotreProvider) {
    return new RoomModule_ProvideEmpresaRepositoryFactory(Providers.asDaggerProvider(dataSotreProvider));
  }

  public static RoomModule_ProvideEmpresaRepositoryFactory create(
      Provider<LocalDataStore> dataSotreProvider) {
    return new RoomModule_ProvideEmpresaRepositoryFactory(dataSotreProvider);
  }

  public static EmpresaRepository provideEmpresaRepository(LocalDataStore dataSotre) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideEmpresaRepository(dataSotre));
  }
}
