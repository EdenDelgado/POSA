package pe.pcs.cursopv.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.TicketDao;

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
public final class TicketRepositoryImpl_Factory implements Factory<TicketRepositoryImpl> {
  private final Provider<TicketDao> ticketDaoProvider;

  public TicketRepositoryImpl_Factory(Provider<TicketDao> ticketDaoProvider) {
    this.ticketDaoProvider = ticketDaoProvider;
  }

  @Override
  public TicketRepositoryImpl get() {
    return newInstance(ticketDaoProvider.get());
  }

  public static TicketRepositoryImpl_Factory create(
      javax.inject.Provider<TicketDao> ticketDaoProvider) {
    return new TicketRepositoryImpl_Factory(Providers.asDaggerProvider(ticketDaoProvider));
  }

  public static TicketRepositoryImpl_Factory create(Provider<TicketDao> ticketDaoProvider) {
    return new TicketRepositoryImpl_Factory(ticketDaoProvider);
  }

  public static TicketRepositoryImpl newInstance(TicketDao ticketDao) {
    return new TicketRepositoryImpl(ticketDao);
  }
}
