package pe.pcs.cursopv.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ClienteDao;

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
public final class ClienteRepositoryImpl_Factory implements Factory<ClienteRepositoryImpl> {
  private final Provider<ClienteDao> clienteDaoProvider;

  public ClienteRepositoryImpl_Factory(Provider<ClienteDao> clienteDaoProvider) {
    this.clienteDaoProvider = clienteDaoProvider;
  }

  @Override
  public ClienteRepositoryImpl get() {
    return newInstance(clienteDaoProvider.get());
  }

  public static ClienteRepositoryImpl_Factory create(
      javax.inject.Provider<ClienteDao> clienteDaoProvider) {
    return new ClienteRepositoryImpl_Factory(Providers.asDaggerProvider(clienteDaoProvider));
  }

  public static ClienteRepositoryImpl_Factory create(Provider<ClienteDao> clienteDaoProvider) {
    return new ClienteRepositoryImpl_Factory(clienteDaoProvider);
  }

  public static ClienteRepositoryImpl newInstance(ClienteDao clienteDao) {
    return new ClienteRepositoryImpl(clienteDao);
  }
}
