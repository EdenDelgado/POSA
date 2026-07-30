package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.UsuarioDao;
import pe.pcs.cursopv.domain.repository.UsuarioRepository;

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
public final class RoomModule_ProvideUsuarioRepositoryFactory implements Factory<UsuarioRepository> {
  private final Provider<UsuarioDao> daoProvider;

  public RoomModule_ProvideUsuarioRepositoryFactory(Provider<UsuarioDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public UsuarioRepository get() {
    return provideUsuarioRepository(daoProvider.get());
  }

  public static RoomModule_ProvideUsuarioRepositoryFactory create(
      javax.inject.Provider<UsuarioDao> daoProvider) {
    return new RoomModule_ProvideUsuarioRepositoryFactory(Providers.asDaggerProvider(daoProvider));
  }

  public static RoomModule_ProvideUsuarioRepositoryFactory create(
      Provider<UsuarioDao> daoProvider) {
    return new RoomModule_ProvideUsuarioRepositoryFactory(daoProvider);
  }

  public static UsuarioRepository provideUsuarioRepository(UsuarioDao dao) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideUsuarioRepository(dao));
  }
}
