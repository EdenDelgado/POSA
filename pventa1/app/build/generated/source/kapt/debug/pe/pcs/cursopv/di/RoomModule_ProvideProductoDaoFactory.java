package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ProductoDao;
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
public final class RoomModule_ProvideProductoDaoFactory implements Factory<ProductoDao> {
  private final Provider<AppDatabase> dbProvider;

  public RoomModule_ProvideProductoDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ProductoDao get() {
    return provideProductoDao(dbProvider.get());
  }

  public static RoomModule_ProvideProductoDaoFactory create(
      javax.inject.Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideProductoDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static RoomModule_ProvideProductoDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideProductoDaoFactory(dbProvider);
  }

  public static ProductoDao provideProductoDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideProductoDao(db));
  }
}
