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
import pe.pcs.cursopv.data.local.database.AppDatabase;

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
public final class RoomModule_ProvideClienteDaoFactory implements Factory<ClienteDao> {
  private final Provider<AppDatabase> dbProvider;

  public RoomModule_ProvideClienteDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ClienteDao get() {
    return provideClienteDao(dbProvider.get());
  }

  public static RoomModule_ProvideClienteDaoFactory create(
      javax.inject.Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideClienteDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static RoomModule_ProvideClienteDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideClienteDaoFactory(dbProvider);
  }

  public static ClienteDao provideClienteDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideClienteDao(db));
  }
}
