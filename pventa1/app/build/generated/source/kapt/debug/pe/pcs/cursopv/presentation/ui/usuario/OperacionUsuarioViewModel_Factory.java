package pe.pcs.cursopv.presentation.ui.usuario;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.usuario.GrabarUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioPorIdUseCase;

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
public final class OperacionUsuarioViewModel_Factory implements Factory<OperacionUsuarioViewModel> {
  private final Provider<GrabarUsuarioUseCase> grabarUsuarioUseCaseProvider;

  private final Provider<ObtenerUsuarioPorIdUseCase> obtenerUsuarioPorIdUseCaseProvider;

  public OperacionUsuarioViewModel_Factory(
      Provider<GrabarUsuarioUseCase> grabarUsuarioUseCaseProvider,
      Provider<ObtenerUsuarioPorIdUseCase> obtenerUsuarioPorIdUseCaseProvider) {
    this.grabarUsuarioUseCaseProvider = grabarUsuarioUseCaseProvider;
    this.obtenerUsuarioPorIdUseCaseProvider = obtenerUsuarioPorIdUseCaseProvider;
  }

  @Override
  public OperacionUsuarioViewModel get() {
    return newInstance(grabarUsuarioUseCaseProvider.get(), obtenerUsuarioPorIdUseCaseProvider.get());
  }

  public static OperacionUsuarioViewModel_Factory create(
      javax.inject.Provider<GrabarUsuarioUseCase> grabarUsuarioUseCaseProvider,
      javax.inject.Provider<ObtenerUsuarioPorIdUseCase> obtenerUsuarioPorIdUseCaseProvider) {
    return new OperacionUsuarioViewModel_Factory(Providers.asDaggerProvider(grabarUsuarioUseCaseProvider), Providers.asDaggerProvider(obtenerUsuarioPorIdUseCaseProvider));
  }

  public static OperacionUsuarioViewModel_Factory create(
      Provider<GrabarUsuarioUseCase> grabarUsuarioUseCaseProvider,
      Provider<ObtenerUsuarioPorIdUseCase> obtenerUsuarioPorIdUseCaseProvider) {
    return new OperacionUsuarioViewModel_Factory(grabarUsuarioUseCaseProvider, obtenerUsuarioPorIdUseCaseProvider);
  }

  public static OperacionUsuarioViewModel newInstance(GrabarUsuarioUseCase grabarUsuarioUseCase,
      ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase) {
    return new OperacionUsuarioViewModel(grabarUsuarioUseCase, obtenerUsuarioPorIdUseCase);
  }
}
