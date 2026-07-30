package pe.pcs.cursopv.presentation.ui.login;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.usuario.ExisteCuentaUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioUseCase;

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
public final class LoginViewModel_Factory implements Factory<LoginViewModel> {
  private final Provider<ObtenerUsuarioUseCase> obtenerUsuarioUseCaseProvider;

  private final Provider<ExisteCuentaUsuarioUseCase> existeCuentaUsuarioUseCaseProvider;

  public LoginViewModel_Factory(Provider<ObtenerUsuarioUseCase> obtenerUsuarioUseCaseProvider,
      Provider<ExisteCuentaUsuarioUseCase> existeCuentaUsuarioUseCaseProvider) {
    this.obtenerUsuarioUseCaseProvider = obtenerUsuarioUseCaseProvider;
    this.existeCuentaUsuarioUseCaseProvider = existeCuentaUsuarioUseCaseProvider;
  }

  @Override
  public LoginViewModel get() {
    return newInstance(obtenerUsuarioUseCaseProvider.get(), existeCuentaUsuarioUseCaseProvider.get());
  }

  public static LoginViewModel_Factory create(
      javax.inject.Provider<ObtenerUsuarioUseCase> obtenerUsuarioUseCaseProvider,
      javax.inject.Provider<ExisteCuentaUsuarioUseCase> existeCuentaUsuarioUseCaseProvider) {
    return new LoginViewModel_Factory(Providers.asDaggerProvider(obtenerUsuarioUseCaseProvider), Providers.asDaggerProvider(existeCuentaUsuarioUseCaseProvider));
  }

  public static LoginViewModel_Factory create(
      Provider<ObtenerUsuarioUseCase> obtenerUsuarioUseCaseProvider,
      Provider<ExisteCuentaUsuarioUseCase> existeCuentaUsuarioUseCaseProvider) {
    return new LoginViewModel_Factory(obtenerUsuarioUseCaseProvider, existeCuentaUsuarioUseCaseProvider);
  }

  public static LoginViewModel newInstance(ObtenerUsuarioUseCase obtenerUsuarioUseCase,
      ExisteCuentaUsuarioUseCase existeCuentaUsuarioUseCase) {
    return new LoginViewModel(obtenerUsuarioUseCase, existeCuentaUsuarioUseCase);
  }
}
