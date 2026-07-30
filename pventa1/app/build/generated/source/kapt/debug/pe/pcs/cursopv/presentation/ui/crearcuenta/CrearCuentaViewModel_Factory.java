package pe.pcs.cursopv.presentation.ui.crearcuenta;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.usuario.GrabarCuentaUsuarioUseCase;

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
public final class CrearCuentaViewModel_Factory implements Factory<CrearCuentaViewModel> {
  private final Provider<GrabarCuentaUsuarioUseCase> useCaseProvider;

  public CrearCuentaViewModel_Factory(Provider<GrabarCuentaUsuarioUseCase> useCaseProvider) {
    this.useCaseProvider = useCaseProvider;
  }

  @Override
  public CrearCuentaViewModel get() {
    return newInstance(useCaseProvider.get());
  }

  public static CrearCuentaViewModel_Factory create(
      javax.inject.Provider<GrabarCuentaUsuarioUseCase> useCaseProvider) {
    return new CrearCuentaViewModel_Factory(Providers.asDaggerProvider(useCaseProvider));
  }

  public static CrearCuentaViewModel_Factory create(
      Provider<GrabarCuentaUsuarioUseCase> useCaseProvider) {
    return new CrearCuentaViewModel_Factory(useCaseProvider);
  }

  public static CrearCuentaViewModel newInstance(GrabarCuentaUsuarioUseCase useCase) {
    return new CrearCuentaViewModel(useCase);
  }
}
