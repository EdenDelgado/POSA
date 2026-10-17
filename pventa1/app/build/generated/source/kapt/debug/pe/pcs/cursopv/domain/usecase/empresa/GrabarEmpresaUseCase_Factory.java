package pe.pcs.cursopv.domain.usecase.empresa;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.repository.EmpresaRepository;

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
public final class GrabarEmpresaUseCase_Factory implements Factory<GrabarEmpresaUseCase> {
  private final Provider<EmpresaRepository> repositoryProvider;

  public GrabarEmpresaUseCase_Factory(Provider<EmpresaRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GrabarEmpresaUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GrabarEmpresaUseCase_Factory create(
      javax.inject.Provider<EmpresaRepository> repositoryProvider) {
    return new GrabarEmpresaUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static GrabarEmpresaUseCase_Factory create(
      Provider<EmpresaRepository> repositoryProvider) {
    return new GrabarEmpresaUseCase_Factory(repositoryProvider);
  }

  public static GrabarEmpresaUseCase newInstance(EmpresaRepository repository) {
    return new GrabarEmpresaUseCase(repository);
  }
}
