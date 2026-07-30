package pe.pcs.cursopv.domain.usecase.usuario;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.UsuarioRepository;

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
public final class ExisteCuentaUsuarioUseCase_Factory implements Factory<ExisteCuentaUsuarioUseCase> {
  private final Provider<UsuarioRepository> usuarioRepositoryProvider;

  public ExisteCuentaUsuarioUseCase_Factory(Provider<UsuarioRepository> usuarioRepositoryProvider) {
    this.usuarioRepositoryProvider = usuarioRepositoryProvider;
  }

  @Override
  public ExisteCuentaUsuarioUseCase get() {
    return newInstance(usuarioRepositoryProvider.get());
  }

  public static ExisteCuentaUsuarioUseCase_Factory create(
      javax.inject.Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new ExisteCuentaUsuarioUseCase_Factory(Providers.asDaggerProvider(usuarioRepositoryProvider));
  }

  public static ExisteCuentaUsuarioUseCase_Factory create(
      Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new ExisteCuentaUsuarioUseCase_Factory(usuarioRepositoryProvider);
  }

  public static ExisteCuentaUsuarioUseCase newInstance(UsuarioRepository usuarioRepository) {
    return new ExisteCuentaUsuarioUseCase(usuarioRepository);
  }
}
