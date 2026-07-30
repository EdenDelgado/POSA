package pe.pcs.cursopv.di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.storage.LocalDataStore;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class RoomModule_ProvideDataStoreFactory implements Factory<LocalDataStore> {
  private final Provider<Context> contextProvider;

  public RoomModule_ProvideDataStoreFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public LocalDataStore get() {
    return provideDataStore(contextProvider.get());
  }

  public static RoomModule_ProvideDataStoreFactory create(
      javax.inject.Provider<Context> contextProvider) {
    return new RoomModule_ProvideDataStoreFactory(Providers.asDaggerProvider(contextProvider));
  }

  public static RoomModule_ProvideDataStoreFactory create(Provider<Context> contextProvider) {
    return new RoomModule_ProvideDataStoreFactory(contextProvider);
  }

  public static LocalDataStore provideDataStore(Context context) {
    return Preconditions.checkNotNullFromProvides(RoomModule.INSTANCE.provideDataStore(context));
  }
}
