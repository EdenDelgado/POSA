package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ClienteDao;
import pe.pcs.cursopv.domain.repository.ClienteRepository;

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
public final class RoomModule_ProvideClienteRepositoryFactory implements Factory<ClienteRepository> {
  private final Provider<ClienteDao> daoProvider;

  public RoomModule_ProvideClienteRepositoryFactory(Provider<ClienteDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ClienteRepository get() {
    return provideClienteRepository(daoProvider.get());
  }

  public static RoomModule_ProvideClienteRepositoryFactory create(
      javax.inject.Provider<ClienteDao> daoProvider) {
    return new RoomModule_ProvideClienteRepositoryFactory(Providers.asDaggerProvider(daoProvider));
  }

  public static RoomModule_ProvideClienteRepositoryFactory create(
      Provider<ClienteDao> daoProvider) {
    return new RoomModule_ProvideClienteRepositoryFactory(daoProvider);
  }

  public static ClienteRepository provideClienteRepository(ClienteDao dao) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideClienteRepository(dao));
  }
}
