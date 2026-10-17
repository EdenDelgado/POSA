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
import pe.pcs.cursopv.domain.repository.TicketRepository;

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
public final class RoomModule_ProvideTicketRepositoryFactory implements Factory<TicketRepository> {
  private final Provider<TicketDao> daoProvider;

  public RoomModule_ProvideTicketRepositoryFactory(Provider<TicketDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public TicketRepository get() {
    return provideTicketRepository(daoProvider.get());
  }

  public static RoomModule_ProvideTicketRepositoryFactory create(
      javax.inject.Provider<TicketDao> daoProvider) {
    return new RoomModule_ProvideTicketRepositoryFactory(Providers.asDaggerProvider(daoProvider));
  }

  public static RoomModule_ProvideTicketRepositoryFactory create(Provider<TicketDao> daoProvider) {
    return new RoomModule_ProvideTicketRepositoryFactory(daoProvider);
  }

  public static TicketRepository provideTicketRepository(TicketDao dao) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideTicketRepository(dao));
  }
}
