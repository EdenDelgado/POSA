package pe.pcs.cursopv.presentation.ui.impresora;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.impresora.GrabarImpresoraUseCase;
import pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase;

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
public final class ImpresoraViewModel_Factory implements Factory<ImpresoraViewModel> {
  private final Provider<GrabarImpresoraUseCase> grabarImpresoraUseCaseProvider;

  private final Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider;

  public ImpresoraViewModel_Factory(Provider<GrabarImpresoraUseCase> grabarImpresoraUseCaseProvider,
      Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    this.grabarImpresoraUseCaseProvider = grabarImpresoraUseCaseProvider;
    this.obtenerImpresoraUseCaseProvider = obtenerImpresoraUseCaseProvider;
  }

  @Override
  public ImpresoraViewModel get() {
    return newInstance(grabarImpresoraUseCaseProvider.get(), obtenerImpresoraUseCaseProvider.get());
  }

  public static ImpresoraViewModel_Factory create(
      javax.inject.Provider<GrabarImpresoraUseCase> grabarImpresoraUseCaseProvider,
      javax.inject.Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    return new ImpresoraViewModel_Factory(Providers.asDaggerProvider(grabarImpresoraUseCaseProvider), Providers.asDaggerProvider(obtenerImpresoraUseCaseProvider));
  }

  public static ImpresoraViewModel_Factory create(
      Provider<GrabarImpresoraUseCase> grabarImpresoraUseCaseProvider,
      Provider<ObtenerImpresoraUseCase> obtenerImpresoraUseCaseProvider) {
    return new ImpresoraViewModel_Factory(grabarImpresoraUseCaseProvider, obtenerImpresoraUseCaseProvider);
  }

  public static ImpresoraViewModel newInstance(GrabarImpresoraUseCase grabarImpresoraUseCase,
      ObtenerImpresoraUseCase obtenerImpresoraUseCase) {
    return new ImpresoraViewModel(grabarImpresoraUseCase, obtenerImpresoraUseCase);
  }
}
