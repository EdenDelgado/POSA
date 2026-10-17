package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.VentaDao;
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
public final class RoomModule_ProvideVentaDaoFactory implements Factory<VentaDao> {
  private final Provider<AppDatabase> dbProvider;

  public RoomModule_ProvideVentaDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public VentaDao get() {
    return provideVentaDao(dbProvider.get());
  }

  public static RoomModule_ProvideVentaDaoFactory create(
      javax.inject.Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideVentaDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static RoomModule_ProvideVentaDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideVentaDaoFactory(dbProvider);
  }

  public static VentaDao provideVentaDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideVentaDao(db));
  }
}
