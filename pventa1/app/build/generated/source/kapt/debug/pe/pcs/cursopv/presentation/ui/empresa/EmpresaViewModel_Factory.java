package pe.pcs.cursopv.presentation.ui.empresa;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.empresa.GrabarEmpresaUseCase;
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
public final class EmpresaViewModel_Factory implements Factory<EmpresaViewModel> {
  private final Provider<GrabarEmpresaUseCase> grabarEmpresaUseCaseProvider;

  private final Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider;

  public EmpresaViewModel_Factory(Provider<GrabarEmpresaUseCase> grabarEmpresaUseCaseProvider,
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    this.grabarEmpresaUseCaseProvider = grabarEmpresaUseCaseProvider;
    this.obtenerEmpresaUseCaseProvider = obtenerEmpresaUseCaseProvider;
  }

  @Override
  public EmpresaViewModel get() {
    return newInstance(grabarEmpresaUseCaseProvider.get(), obtenerEmpresaUseCaseProvider.get());
  }

  public static EmpresaViewModel_Factory create(
      javax.inject.Provider<GrabarEmpresaUseCase> grabarEmpresaUseCaseProvider,
      javax.inject.Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new EmpresaViewModel_Factory(Providers.asDaggerProvider(grabarEmpresaUseCaseProvider), Providers.asDaggerProvider(obtenerEmpresaUseCaseProvider));
  }

  public static EmpresaViewModel_Factory create(
      Provider<GrabarEmpresaUseCase> grabarEmpresaUseCaseProvider,
      Provider<ObtenerEmpresaUseCase> obtenerEmpresaUseCaseProvider) {
    return new EmpresaViewModel_Factory(grabarEmpresaUseCaseProvider, obtenerEmpresaUseCaseProvider);
  }

  public static EmpresaViewModel newInstance(GrabarEmpresaUseCase grabarEmpresaUseCase,
      ObtenerEmpresaUseCase obtenerEmpresaUseCase) {
    return new EmpresaViewModel(grabarEmpresaUseCase, obtenerEmpresaUseCase);
  }
}
