package pe.pcs.cursopv.presentation.ui.usuario;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.usuario.EliminarUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ListarUsuarioUseCase;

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
public final class UsuarioViewModel_Factory implements Factory<UsuarioViewModel> {
  private final Provider<ListarUsuarioUseCase> listarUsuarioUseCaseProvider;

  private final Provider<EliminarUsuarioUseCase> eliminarUsuarioUseCaseProvider;

  public UsuarioViewModel_Factory(Provider<ListarUsuarioUseCase> listarUsuarioUseCaseProvider,
      Provider<EliminarUsuarioUseCase> eliminarUsuarioUseCaseProvider) {
    this.listarUsuarioUseCaseProvider = listarUsuarioUseCaseProvider;
    this.eliminarUsuarioUseCaseProvider = eliminarUsuarioUseCaseProvider;
  }

  @Override
  public UsuarioViewModel get() {
    return newInstance(listarUsuarioUseCaseProvider.get(), eliminarUsuarioUseCaseProvider.get());
  }

  public static UsuarioViewModel_Factory create(
      javax.inject.Provider<ListarUsuarioUseCase> listarUsuarioUseCaseProvider,
      javax.inject.Provider<EliminarUsuarioUseCase> eliminarUsuarioUseCaseProvider) {
    return new UsuarioViewModel_Factory(Providers.asDaggerProvider(listarUsuarioUseCaseProvider), Providers.asDaggerProvider(eliminarUsuarioUseCaseProvider));
  }

  public static UsuarioViewModel_Factory create(
      Provider<ListarUsuarioUseCase> listarUsuarioUseCaseProvider,
      Provider<EliminarUsuarioUseCase> eliminarUsuarioUseCaseProvider) {
    return new UsuarioViewModel_Factory(listarUsuarioUseCaseProvider, eliminarUsuarioUseCaseProvider);
  }

  public static UsuarioViewModel newInstance(ListarUsuarioUseCase listarUsuarioUseCase,
      EliminarUsuarioUseCase eliminarUsuarioUseCase) {
    return new UsuarioViewModel(listarUsuarioUseCase, eliminarUsuarioUseCase);
  }
}
