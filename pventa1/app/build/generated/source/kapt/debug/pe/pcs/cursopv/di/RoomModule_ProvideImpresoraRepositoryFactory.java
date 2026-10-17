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
import pe.pcs.cursopv.domain.repository.ImpresoraRepository;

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
public final class RoomModule_ProvideImpresoraRepositoryFactory implements Factory<ImpresoraRepository> {
  private final Provider<LocalDataStore> dataSotreProvider;

  public RoomModule_ProvideImpresoraRepositoryFactory(Provider<LocalDataStore> dataSotreProvider) {
    this.dataSotreProvider = dataSotreProvider;
  }

  @Override
  public ImpresoraRepository get() {
    return provideImpresoraRepository(dataSotreProvider.get());
  }

  public static RoomModule_ProvideImpresoraRepositoryFactory create(
      javax.inject.Provider<LocalDataStore> dataSotreProvider) {
    return new RoomModule_ProvideImpresoraRepositoryFactory(Providers.asDaggerProvider(dataSotreProvider));
  }

  public static RoomModule_ProvideImpresoraRepositoryFactory create(
      Provider<LocalDataStore> dataSotreProvider) {
    return new RoomModule_ProvideImpresoraRepositoryFactory(dataSotreProvider);
  }

  public static ImpresoraRepository provideImpresoraRepository(LocalDataStore dataSotre) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideImpresoraRepository(dataSotre));
  }
}
