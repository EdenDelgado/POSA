package pe.pcs.cursopv.presentation.ui.home;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.domain.usecase.producto.ListarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ObtenerProductoPorCodigoBarraUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.GrabarTicketUseCase;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GrabarTicketUseCase> grabarTicketUseCaseProvider;

  private final Provider<ListarProductoUseCase> listarProductoUseCaseProvider;

  private final Provider<ObtenerProductoPorCodigoBarraUseCase> obtenerProductoPorCodigoBarraUseCaseProvider;

  public HomeViewModel_Factory(Provider<GrabarTicketUseCase> grabarTicketUseCaseProvider,
      Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      Provider<ObtenerProductoPorCodigoBarraUseCase> obtenerProductoPorCodigoBarraUseCaseProvider) {
    this.grabarTicketUseCaseProvider = grabarTicketUseCaseProvider;
    this.listarProductoUseCaseProvider = listarProductoUseCaseProvider;
    this.obtenerProductoPorCodigoBarraUseCaseProvider = obtenerProductoPorCodigoBarraUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(grabarTicketUseCaseProvider.get(), listarProductoUseCaseProvider.get(), obtenerProductoPorCodigoBarraUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(
      javax.inject.Provider<GrabarTicketUseCase> grabarTicketUseCaseProvider,
      javax.inject.Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      javax.inject.Provider<ObtenerProductoPorCodigoBarraUseCase> obtenerProductoPorCodigoBarraUseCaseProvider) {
    return new HomeViewModel_Factory(Providers.asDaggerProvider(grabarTicketUseCaseProvider), Providers.asDaggerProvider(listarProductoUseCaseProvider), Providers.asDaggerProvider(obtenerProductoPorCodigoBarraUseCaseProvider));
  }

  public static HomeViewModel_Factory create(
      Provider<GrabarTicketUseCase> grabarTicketUseCaseProvider,
      Provider<ListarProductoUseCase> listarProductoUseCaseProvider,
      Provider<ObtenerProductoPorCodigoBarraUseCase> obtenerProductoPorCodigoBarraUseCaseProvider) {
    return new HomeViewModel_Factory(grabarTicketUseCaseProvider, listarProductoUseCaseProvider, obtenerProductoPorCodigoBarraUseCaseProvider);
  }

  public static HomeViewModel newInstance(GrabarTicketUseCase grabarTicketUseCase,
      ListarProductoUseCase listarProductoUseCase,
      ObtenerProductoPorCodigoBarraUseCase obtenerProductoPorCodigoBarraUseCase) {
    return new HomeViewModel(grabarTicketUseCase, listarProductoUseCase, obtenerProductoPorCodigoBarraUseCase);
  }
}
