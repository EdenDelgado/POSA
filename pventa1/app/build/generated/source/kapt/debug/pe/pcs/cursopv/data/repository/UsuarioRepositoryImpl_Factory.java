package pe.pcs.cursopv.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.UsuarioDao;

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
public final class UsuarioRepositoryImpl_Factory implements Factory<UsuarioRepositoryImpl> {
  private final Provider<UsuarioDao> daoProvider;

  public UsuarioRepositoryImpl_Factory(Provider<UsuarioDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public UsuarioRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static UsuarioRepositoryImpl_Factory create(
      javax.inject.Provider<UsuarioDao> daoProvider) {
    return new UsuarioRepositoryImpl_Factory(Providers.asDaggerProvider(daoProvider));
  }

  public static UsuarioRepositoryImpl_Factory create(Provider<UsuarioDao> daoProvider) {
    return new UsuarioRepositoryImpl_Factory(daoProvider);
  }

  public static UsuarioRepositoryImpl newInstance(UsuarioDao dao) {
    return new UsuarioRepositoryImpl(dao);
  }
}
