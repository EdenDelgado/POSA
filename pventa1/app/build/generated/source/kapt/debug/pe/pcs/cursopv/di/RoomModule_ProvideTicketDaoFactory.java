package pe.pcs.cursopv.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.TicketDao;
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
public final class RoomModule_ProvideTicketDaoFactory implements Factory<TicketDao> {
  private final Provider<AppDatabase> dbProvider;

  public RoomModule_ProvideTicketDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public TicketDao get() {
    return provideTicketDao(dbProvider.get());
  }

  public static RoomModule_ProvideTicketDaoFactory create(
      javax.inject.Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideTicketDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static RoomModule_ProvideTicketDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new RoomModule_ProvideTicketDaoFactory(dbProvider);
  }

  public static TicketDao provideTicketDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideTicketDao(db));
  }
}
