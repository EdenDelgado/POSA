package pe.pcs.cursopv.presentation.ui.home;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.empresa.ObtenerEmpresaUseCase;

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
public final class BuscarEmpresaViewModel_Factory implements Factory<BuscarEmpresaViewModel> {
  private final Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider;

  public BuscarEmpresaViewModel_Factory(
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    this.obtenerEmpresaUseCaseProvider = obtenerEmpresaUseCaseProvider;
  }

  @Override
  public BuscarEmpresaViewModel get() {
    return newInstance(obtenerEmpresaUseCaseProvider.get());
  }

  public static BuscarEmpresaViewModel_Factory create(
      javax.inject.Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new BuscarEmpresaViewModel_Factory(Providers.asDaggerProvider(obtenerEmpresaUseCaseProvider));
  }

  public static BuscarEmpresaViewModel_Factory create(
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new BuscarEmpresaViewModel_Factory(obtenerEmpresaUseCaseProvider);
  }

  public static BuscarEmpresaViewModel newInstance(ObtenerEmpresaUseCase obtenerEmpresaUseCase) {
    return new BuscarEmpresaViewModel(obtenerEmpresaUseCase);
  }
}
