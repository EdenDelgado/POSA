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
public final class GrabarUsuarioUseCase_Factory implements Factory<GrabarUsuarioUseCase> {
  private final Provider<UsuarioRepository> usuarioRepositoryProvider;

  public GrabarUsuarioUseCase_Factory(Provider<UsuarioRepository> usuarioRepositoryProvider) {
    this.usuarioRepositoryProvider = usuarioRepositoryProvider;
  }

  @Override
  public GrabarUsuarioUseCase get() {
    return newInstance(usuarioRepositoryProvider.get());
  }

  public static GrabarUsuarioUseCase_Factory create(
      javax.inject.Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new GrabarUsuarioUseCase_Factory(Providers.asDaggerProvider(usuarioRepositoryProvider));
  }

  public static GrabarUsuarioUseCase_Factory create(
      Provider<UsuarioRepository> usuarioRepositoryProvider) {
    return new GrabarUsuarioUseCase_Factory(usuarioRepositoryProvider);
  }

  public static GrabarUsuarioUseCase newInstance(UsuarioRepository usuarioRepository) {
    return new GrabarUsuarioUseCase(usuarioRepository);
  }
}
