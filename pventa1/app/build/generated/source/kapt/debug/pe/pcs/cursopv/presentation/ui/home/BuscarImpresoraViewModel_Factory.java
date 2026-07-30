package pe.pcs.cursopv.presentation.ui.home;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase;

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
public final class BuscarImpresoraViewModel_Factory implements Factory<BuscarImpresoraViewModel> {
  private final Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider;

  public BuscarImpresoraViewModel_Factory(
      Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    this.obtenerImpresoraUseCaseProvider = obtenerImpresoraUseCaseProvider;
  }

  @Override
  public BuscarImpresoraViewModel get() {
    return newInstance(obtenerImpresoraUseCaseProvider.get());
  }

  public static BuscarImpresoraViewModel_Factory create(
      javax.inject.Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    return new BuscarImpresoraViewModel_Factory(Providers.asDaggerProvider(obtenerImpresoraUseCaseProvider));
  }

  public static BuscarImpresoraViewModel_Factory create(
      Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    return new BuscarImpresoraViewModel_Factory(obtenerImpresoraUseCaseProvider);
  }

  public static BuscarImpresoraViewModel newInstance(
      ObtenerImpresoraUseCase obtenerImpresoraUseCase) {
    return new BuscarImpresoraViewModel(obtenerImpresoraUseCase);
  }
}
