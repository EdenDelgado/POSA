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
public final class RoomModule_ProvideUsuarioDaoFactory implements Factory<UsuarioDao> {
  private final Provider<AppDatabase> dbProvider;

  public RoomModule_ProvideUsuarioDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public UsuarioDao get() {
    return provideUsuarioDao(dbProvider.get());
  }

  public static RoomModule_ProvideUsuarioDaoFactory create(
      javax.inject.Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideUsuarioDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static RoomModule_ProvideUsuarioDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideUsuarioDaoFactory(dbProvider);
  }

  public static UsuarioDao provideUsuarioDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideUsuarioDao(db));
  }
}
