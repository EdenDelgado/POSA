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
public final class ImpresoraRepositoryImpl_Factory implements Factory<ImpresoraRepositoryImpl> {
  private final Provider<LocalDataStore> localDataSotreProvider;

  public ImpresoraRepositoryImpl_Factory(Provider<LocalDataStore> localDataSotreProvider) {
    this.localDataSotreProvider = localDataSotreProvider;
  }

  @Override
  public ImpresoraRepositoryImpl get() {
    return newInstance(localDataSotreProvider.get());
  }

  public static ImpresoraRepositoryImpl_Factory create(
      javax.inject.Provider<LocalDataStore> localDataSotreProvider) {
    return new ImpresoraRepositoryImpl_Factory(Providers.asDaggerProvider(localDataSotreProvider));
  }

  public static ImpresoraRepositoryImpl_Factory create(
      Provider<LocalDataStore> localDataSotreProvider) {
    return new ImpresoraRepositoryImpl_Factory(localDataSotreProvider);
  }

  public static ImpresoraRepositoryImpl newInstance(LocalDataStore localDataSotre) {
    return new ImpresoraRepositoryImpl(localDataSotre);
  }
}
