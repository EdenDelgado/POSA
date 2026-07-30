package pe.pcs.cursopv.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.storage.LocalDataStore;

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
public final class EmpresaRepositoryImpl_Factory implements Factory<EmpresaRepositoryImpl> {
  private final Provider<LocalDataStore> localDataSotreProvider;

  public EmpresaRepositoryImpl_Factory(Provider<LocalDataStore> localDataSotreProvider) {
    this.localDataSotreProvider = localDataSotreProvider;
  }

  @Override
  public EmpresaRepositoryImpl get() {
    return newInstance(localDataSotreProvider.get());
  }

  public static EmpresaRepositoryImpl_Factory create(
      javax.inject.Provider<LocalDataStore> localDataSotreProvider) {
    return new EmpresaRepositoryImpl_Factory(Providers.asDaggerProvider(localDataSotreProvider));
  }

  public static EmpresaRepositoryImpl_Factory create(
      Provider<LocalDataStore> localDataSotreProvider) {
    return new EmpresaRepositoryImpl_Factory(localDataSotreProvider);
  }

  public static EmpresaRepositoryImpl newInstance(LocalDataStore localDataSotre) {
    return new EmpresaRepositoryImpl(localDataSotre);
  }
}
