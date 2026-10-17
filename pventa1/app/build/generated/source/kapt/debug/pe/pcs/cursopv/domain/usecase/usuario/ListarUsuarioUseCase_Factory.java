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
public final class ListarUsuarioUseCase_Factory implements Factory<ListarUsuarioUseCase> {
  private final Provider<UsuarioRepository> usuarioRepositoryProvider;

  public ListarUsuarioUseCase_Factory(Provider<UsuarioRepository> usuarioRepositoryProvider) {
    this.usuarioRepositoryProvider = usuarioRepositoryProvider;
  }

  @Override
  public ListarUsuarioUseCase get() {
    return newInstance(usuarioRepositoryProvider.get());
  }

  public static ListarUsuarioUseCase_Factory create(
      javax.inject.Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new ListarUsuarioUseCase_Factory(Providers.asDaggerProvider(usuarioRepositoryProvider));
  }

  public static ListarUsuarioUseCase_Factory create(
      Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new ListarUsuarioUseCase_Factory(usuarioRepositoryProvider);
  }

  public static ListarUsuarioUseCase newInstance(UsuarioRepository usuarioRepository) {
    return new ListarUsuarioUseCase(usuarioRepository);
  }
}
