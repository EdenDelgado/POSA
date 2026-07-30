package pe.pcs.cursopv.presentation.ui.cambiarclave;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.usuario.ActualizarClaveUsuarioUseCase;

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
public final class CambiarClaveViewModel_Factory implements Factory<CambiarClaveViewModel> {
  private final Provider<ActualizarClaveUsuarioUseCase> actualizarClaveUsuarioUseCaseProvider;

  public CambiarClaveViewModel_Factory(
      Provider<ActualizarClaveUsuarioUseCase> actualizarClaveUsuarioUseCaseProvider) {
    this.actualizarClaveUsuarioUseCaseProvider = actualizarClaveUsuarioUseCaseProvider;
  }

  @Override
  public CambiarClaveViewModel get() {
    return newInstance(actualizarClaveUsuarioUseCaseProvider.get());
  }

  public static CambiarClaveViewModel_Factory create(
      javax.inject.Provider<ActualizarClaveUsuarioUseCase> actualizarClaveUsuarioUseCaseProvider) {
    return new CambiarClaveViewModel_Factory(Providers.asDaggerProvider(actualizarClaveUsuarioUseCaseProvider));
  }

  public static CambiarClaveViewModel_Factory create(
      Provider<ActualizarClaveUsuarioUseCase> actualizarClaveUsuarioUseCaseProvider) {
    return new CambiarClaveViewModel_Factory(actualizarClaveUsuarioUseCaseProvider);
  }

  public static CambiarClaveViewModel newInstance(
      ActualizarClaveUsuarioUseCase actualizarClaveUsuarioUseCase) {
    return new CambiarClaveViewModel(actualizarClaveUsuarioUseCase);
  }
}
