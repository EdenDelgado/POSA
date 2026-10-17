package pe.pcs.cursopv;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ClienteDao;
import pe.pcs.cursopv.data.local.dao.ProductoDao;
import pe.pcs.cursopv.data.local.dao.TicketDao;
import pe.pcs.cursopv.data.local.dao.UsuarioDao;
import pe.pcs.cursopv.data.local.database.AppDatabase;
import pe.pcs.cursopv.data.storage.LocalDataStore;
import pe.pcs.cursopv.di.RoomModule_ProvideClienteDaoFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideClienteRepositoryFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideDataStoreFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideDatabaseFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideEmpresaRepositoryFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideImpresoraRepositoryFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideProductoDaoFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideProductoRepositoryFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideTicketDaoFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideTicketRepositoryFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideUsuarioDaoFactory;
import pe.pcs.cursopv.di.RoomModule_ProvideUsuarioRepositoryFactory;
import pe.pcs.cursopv.domain.repository.ClienteRepository;
import pe.pcs.cursopv.domain.repository.EmpresaRepository;
import pe.pcs.cursopv.domain.repository.ImpresoraRepository;
import pe.pcs.cursopv.domain.repository.ProductoRepository;
import pe.pcs.cursopv.domain.repository.TicketRepository;
import pe.pcs.cursopv.domain.repository.UsuarioRepository;
import pe.pcs.cursopv.domain.usecase.cliente.EliminarClienteUseCase;
import pe.pcs.cursopv.domain.usecase.cliente.GrabarClienteUseCase;
import pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase;
import pe.pcs.cursopv.domain.usecase.cliente.ObtenerClientePorIdUseCase;
import pe.pcs.cursopv.domain.usecase.empresa.GrabarEmpresaUseCase;
import pe.pcs.cursopv.domain.usecase.empresa.ObtenerEmpresaUseCase;
import pe.pcs.cursopv.domain.usecase.impresora.GrabarImpresoraUseCase;
import pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase;
import pe.pcs.cursopv.domain.usecase.producto.EliminarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.GrabarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ListarProductoUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ObtenerProductoPorCodigoBarraUseCase;
import pe.pcs.cursopv.domain.usecase.producto.ObtenerProductoPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.AgregarProductoTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.AnularTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ExportaTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.GrabarTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ModificarProductoTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ObtenerTicketPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ObtenerVentaPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteCajaUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleVentaUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteTicketMensualUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.ReporteTicketUseCase;
import pe.pcs.cursopv.domain.usecase.ticket.TicketVentaUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ActualizarClaveUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.EliminarUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ExisteCuentaUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.GrabarCuentaUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.GrabarUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ListarUsuarioUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioPorIdUseCase;
import pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioUseCase;
import pe.pcs.cursopv.presentation.common.UtilsAdmob;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveFragment;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteFragment;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteActivity;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaActivity;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaFragment;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteFragment;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel;
import pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel;
import pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.CatalogoFragment;
import pe.pcs.cursopv.presentation.ui.home.HomeFragment;
import pe.pcs.cursopv.presentation.ui.home.HomeFragment_MembersInjector;
import pe.pcs.cursopv.presentation.ui.home.HomeViewModel;
import pe.pcs.cursopv.presentation.ui.home.HomeViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.home.HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraFragment;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.login.LoginActivity;
import pe.pcs.cursopv.presentation.ui.login.LoginViewModel;
import pe.pcs.cursopv.presentation.ui.login.LoginViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.login.LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.login.LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.main.MainActivity;
import pe.pcs.cursopv.presentation.ui.main.MainActivity_MembersInjector;
import pe.pcs.cursopv.presentation.ui.pdv.PdvFragment;
import pe.pcs.cursopv.presentation.ui.pdv.PdvFragment_MembersInjector;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoActivity;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.producto.ProductoFragment;
import pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel;
import pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.producto.ReporteListaPrecio;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaFragment;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualFragment;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.DialogBuscarProducto;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTexto;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketFragment;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketActivity;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketFragment;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaActivity;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteventaFragment;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioActivity;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioFragment;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel_HiltModules_KeyModule_Provide_LazyMapKey;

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
public final class DaggerCursoPvApp_HiltComponents_SingletonC {
  private DaggerCursoPvApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public CursoPvApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements CursoPvApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements CursoPvApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements CursoPvApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements CursoPvApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements CursoPvApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements CursoPvApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements CursoPvApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public CursoPvApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends CursoPvApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends CursoPvApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }

    @Override
    public void injectCambiarClaveFragment(CambiarClaveFragment cambiarClaveFragment) {
    }

    @Override
    public void injectClienteFragment(ClienteFragment clienteFragment) {
    }

    @Override
    public void injectEmpresaFragment(EmpresaFragment empresaFragment) {
    }

    @Override
    public void injectBuscarClienteFragment(BuscarClienteFragment buscarClienteFragment) {
    }

    @Override
    public void injectCatalogoFragment(CatalogoFragment catalogoFragment) {
    }

    @Override
    public void injectHomeFragment(HomeFragment homeFragment) {
      injectHomeFragment2(homeFragment);
    }

    @Override
    public void injectImpresoraFragment(ImpresoraFragment impresoraFragment) {
    }

    @Override
    public void injectPdvFragment(PdvFragment pdvFragment) {
      injectPdvFragment2(pdvFragment);
    }

    @Override
    public void injectProductoFragment(ProductoFragment productoFragment) {
    }

    @Override
    public void injectReporteListaPrecio(ReporteListaPrecio reporteListaPrecio) {
    }

    @Override
    public void injectReporteCajaFragment(ReporteCajaFragment reporteCajaFragment) {
    }

    @Override
    public void injectReporteMensualFragment(ReporteMensualFragment reporteMensualFragment) {
    }

    @Override
    public void injectDialogBuscarProducto(DialogBuscarProducto dialogBuscarProducto) {
    }

    @Override
    public void injectExportaTicketFragment(ExportaTicketFragment exportaTicketFragment) {
    }

    @Override
    public void injectReporteTicketFragment(ReporteTicketFragment reporteTicketFragment) {
    }

    @Override
    public void injectReporteventaFragment(ReporteventaFragment reporteventaFragment) {
    }

    @Override
    public void injectUsuarioFragment(UsuarioFragment usuarioFragment) {
    }

    @CanIgnoreReturnValue
    private HomeFragment injectHomeFragment2(HomeFragment instance) {
      HomeFragment_MembersInjector.injectUtilsAdmob(instance, singletonCImpl.utilsAdmobProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private PdvFragment injectPdvFragment2(PdvFragment instance2) {
      PdvFragment_MembersInjector.injectUtilsAdmob(instance2, singletonCImpl.utilsAdmobProvider.get());
      return instance2;
    }
  }

  private static final class ViewCImpl extends CursoPvApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends CursoPvApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(22).put(BuscarClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, BuscarClienteViewModel_HiltModules.KeyModule.provide()).put(BuscarEmpresaViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, BuscarEmpresaViewModel_HiltModules.KeyModule.provide()).put(BuscarImpresoraViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, BuscarImpresoraViewModel_HiltModules.KeyModule.provide()).put(CambiarClaveViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CambiarClaveViewModel_HiltModules.KeyModule.provide()).put(ClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ClienteViewModel_HiltModules.KeyModule.provide()).put(CrearCuentaViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CrearCuentaViewModel_HiltModules.KeyModule.provide()).put(EmpresaViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, EmpresaViewModel_HiltModules.KeyModule.provide()).put(ExportaTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ExportaTicketViewModel_HiltModules.KeyModule.provide()).put(HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, HomeViewModel_HiltModules.KeyModule.provide()).put(pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel_HiltModules.KeyModule.provide()).put(ImpresoraViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ImpresoraViewModel_HiltModules.KeyModule.provide()).put(LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, LoginViewModel_HiltModules.KeyModule.provide()).put(OperacionClienteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OperacionClienteViewModel_HiltModules.KeyModule.provide()).put(OperacionProductoViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OperacionProductoViewModel_HiltModules.KeyModule.provide()).put(OperacionUsuarioViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OperacionUsuarioViewModel_HiltModules.KeyModule.provide()).put(ProductoViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ProductoViewModel_HiltModules.KeyModule.provide()).put(ReporteCajaViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReporteCajaViewModel_HiltModules.KeyModule.provide()).put(ReporteDetalleTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReporteDetalleTicketViewModel_HiltModules.KeyModule.provide()).put(ReporteDetalleVentaViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReporteDetalleVentaViewModel_HiltModules.KeyModule.provide()).put(ReporteMensualViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReporteMensualViewModel_HiltModules.KeyModule.provide()).put(ReporteTicketViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReporteTicketViewModel_HiltModules.KeyModule.provide()).put(UsuarioViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, UsuarioViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public void injectOperacionClienteActivity(OperacionClienteActivity operacionClienteActivity) {
    }

    @Override
    public void injectCrearCuentaActivity(CrearCuentaActivity crearCuentaActivity) {
    }

    @Override
    public void injectLoginActivity(LoginActivity loginActivity) {
    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public void injectOperacionProductoActivity(
        OperacionProductoActivity operacionProductoActivity) {
    }

    @Override
    public void injectExportaTexto(ExportaTexto exportaTexto) {
    }

    @Override
    public void injectReporteDetalleTicketActivity(
        ReporteDetalleTicketActivity reporteDetalleTicketActivity) {
    }

    @Override
    public void injectReporteDetalleVentaActivity(
        ReporteDetalleVentaActivity reporteDetalleVentaActivity) {
    }

    @Override
    public void injectOperacionUsuarioActivity(OperacionUsuarioActivity operacionUsuarioActivity) {
    }

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectUtilsAdmob(instance, singletonCImpl.utilsAdmobProvider.get());
      return instance;
    }
  }

  private static final class ViewModelCImpl extends CursoPvApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<BuscarClienteViewModel> buscarClienteViewModelProvider;

    private Provider<BuscarEmpresaViewModel> buscarEmpresaViewModelProvider;

    private Provider<BuscarImpresoraViewModel> buscarImpresoraViewModelProvider;

    private Provider<CambiarClaveViewModel> cambiarClaveViewModelProvider;

    private Provider<ClienteViewModel> clienteViewModelProvider;

    private Provider<CrearCuentaViewModel> crearCuentaViewModelProvider;

    private Provider<EmpresaViewModel> empresaViewModelProvider;

    private Provider<ExportaTicketViewModel> exportaTicketViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel> homeViewModelProvider2;

    private Provider<ImpresoraViewModel> impresoraViewModelProvider;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<OperacionClienteViewModel> operacionClienteViewModelProvider;

    private Provider<OperacionProductoViewModel> operacionProductoViewModelProvider;

    private Provider<OperacionUsuarioViewModel> operacionUsuarioViewModelProvider;

    private Provider<ProductoViewModel> productoViewModelProvider;

    private Provider<ReporteCajaViewModel> reporteCajaViewModelProvider;

    private Provider<ReporteDetalleTicketViewModel> reporteDetalleTicketViewModelProvider;

    private Provider<ReporteDetalleVentaViewModel> reporteDetalleVentaViewModelProvider;

    private Provider<ReporteMensualViewModel> reporteMensualViewModelProvider;

    private Provider<ReporteTicketViewModel> reporteTicketViewModelProvider;

    private Provider<UsuarioViewModel> usuarioViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private ListarClienteUseCase listarClienteUseCase() {
      return new ListarClienteUseCase(singletonCImpl.provideClienteRepositoryProvider.get());
    }

    private ObtenerEmpresaUseCase obtenerEmpresaUseCase() {
      return new ObtenerEmpresaUseCase(singletonCImpl.provideEmpresaRepositoryProvider.get());
    }

    private ObtenerImpresoraUseCase obtenerImpresoraUseCase() {
      return new ObtenerImpresoraUseCase(singletonCImpl.provideImpresoraRepositoryProvider.get());
    }

    private ActualizarClaveUsuarioUseCase actualizarClaveUsuarioUseCase() {
      return new ActualizarClaveUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private EliminarClienteUseCase eliminarClienteUseCase() {
      return new EliminarClienteUseCase(singletonCImpl.provideClienteRepositoryProvider.get());
    }

    private GrabarCuentaUsuarioUseCase grabarCuentaUsuarioUseCase() {
      return new GrabarCuentaUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private GrabarEmpresaUseCase grabarEmpresaUseCase() {
      return new GrabarEmpresaUseCase(singletonCImpl.provideEmpresaRepositoryProvider.get());
    }

    private ExportaTicketUseCase exportaTicketUseCase() {
      return new ExportaTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private TicketVentaUseCase ticketVentaUseCase() {
      return new TicketVentaUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private GrabarTicketUseCase grabarTicketUseCase() {
      return new GrabarTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ListarProductoUseCase listarProductoUseCase() {
      return new ListarProductoUseCase(singletonCImpl.provideProductoRepositoryProvider.get());
    }

    private ObtenerProductoPorCodigoBarraUseCase obtenerProductoPorCodigoBarraUseCase() {
      return new ObtenerProductoPorCodigoBarraUseCase(singletonCImpl.provideProductoRepositoryProvider.get());
    }

    private GrabarImpresoraUseCase grabarImpresoraUseCase() {
      return new GrabarImpresoraUseCase(singletonCImpl.provideImpresoraRepositoryProvider.get());
    }

    private ObtenerUsuarioUseCase obtenerUsuarioUseCase() {
      return new ObtenerUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private ExisteCuentaUsuarioUseCase existeCuentaUsuarioUseCase() {
      return new ExisteCuentaUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private GrabarClienteUseCase grabarClienteUseCase() {
      return new GrabarClienteUseCase(singletonCImpl.provideClienteRepositoryProvider.get());
    }

    private ObtenerClientePorIdUseCase obtenerClientePorIdUseCase() {
      return new ObtenerClientePorIdUseCase(singletonCImpl.provideClienteRepositoryProvider.get());
    }

    private GrabarProductoUseCase grabarProductoUseCase() {
      return new GrabarProductoUseCase(singletonCImpl.provideProductoRepositoryProvider.get());
    }

    private ObtenerProductoPorIdUseCase obtenerProductoPorIdUseCase() {
      return new ObtenerProductoPorIdUseCase(singletonCImpl.provideProductoRepositoryProvider.get());
    }

    private GrabarUsuarioUseCase grabarUsuarioUseCase() {
      return new GrabarUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase() {
      return new ObtenerUsuarioPorIdUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private EliminarProductoUseCase eliminarProductoUseCase() {
      return new EliminarProductoUseCase(singletonCImpl.provideProductoRepositoryProvider.get());
    }

    private ReporteCajaUseCase reporteCajaUseCase() {
      return new ReporteCajaUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ReporteDetalleTicketUseCase reporteDetalleTicketUseCase() {
      return new ReporteDetalleTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ObtenerTicketPorIdUseCase obtenerTicketPorIdUseCase() {
      return new ObtenerTicketPorIdUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ModificarProductoTicketUseCase modificarProductoTicketUseCase() {
      return new ModificarProductoTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private AgregarProductoTicketUseCase agregarProductoTicketUseCase() {
      return new AgregarProductoTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ReporteDetalleVentaUseCase reporteDetalleVentaUseCase() {
      return new ReporteDetalleVentaUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ObtenerVentaPorIdUseCase obtenerVentaPorIdUseCase() {
      return new ObtenerVentaPorIdUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ReporteTicketMensualUseCase reporteTicketMensualUseCase() {
      return new ReporteTicketMensualUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ReporteTicketUseCase reporteTicketUseCase() {
      return new ReporteTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private AnularTicketUseCase anularTicketUseCase() {
      return new AnularTicketUseCase(singletonCImpl.provideTicketRepositoryProvider.get());
    }

    private ListarUsuarioUseCase listarUsuarioUseCase() {
      return new ListarUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    private EliminarUsuarioUseCase eliminarUsuarioUseCase() {
      return new EliminarUsuarioUseCase(singletonCImpl.provideUsuarioRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.buscarClienteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.buscarEmpresaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.buscarImpresoraViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.cambiarClaveViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.clienteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.crearCuentaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.empresaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.exportaTicketViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.homeViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.impresoraViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.operacionClienteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.operacionProductoViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.operacionUsuarioViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.productoViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
      this.reporteCajaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 16);
      this.reporteDetalleTicketViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 17);
      this.reporteDetalleVentaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 18);
      this.reporteMensualViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 19);
      this.reporteTicketViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 20);
      this.usuarioViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 21);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(22).put(BuscarClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) buscarClienteViewModelProvider)).put(BuscarEmpresaViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) buscarEmpresaViewModelProvider)).put(BuscarImpresoraViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) buscarImpresoraViewModelProvider)).put(CambiarClaveViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) cambiarClaveViewModelProvider)).put(ClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) clienteViewModelProvider)).put(CrearCuentaViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) crearCuentaViewModelProvider)).put(EmpresaViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) empresaViewModelProvider)).put(ExportaTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) exportaTicketViewModelProvider)).put(HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) homeViewModelProvider)).put(pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) homeViewModelProvider2)).put(ImpresoraViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) impresoraViewModelProvider)).put(LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) loginViewModelProvider)).put(OperacionClienteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) operacionClienteViewModelProvider)).put(OperacionProductoViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) operacionProductoViewModelProvider)).put(OperacionUsuarioViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) operacionUsuarioViewModelProvider)).put(ProductoViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) productoViewModelProvider)).put(ReporteCajaViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) reporteCajaViewModelProvider)).put(ReporteDetalleTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) reporteDetalleTicketViewModelProvider)).put(ReporteDetalleVentaViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) reporteDetalleVentaViewModelProvider)).put(ReporteMensualViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) reporteMensualViewModelProvider)).put(ReporteTicketViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) reporteTicketViewModelProvider)).put(UsuarioViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) usuarioViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel 
          return (T) new BuscarClienteViewModel(viewModelCImpl.listarClienteUseCase());

          case 1: // pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel 
          return (T) new BuscarEmpresaViewModel(viewModelCImpl.obtenerEmpresaUseCase());

          case 2: // pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel 
          return (T) new BuscarImpresoraViewModel(viewModelCImpl.obtenerImpresoraUseCase());

          case 3: // pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel 
          return (T) new CambiarClaveViewModel(viewModelCImpl.actualizarClaveUsuarioUseCase());

          case 4: // pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel 
          return (T) new ClienteViewModel(viewModelCImpl.listarClienteUseCase(), viewModelCImpl.eliminarClienteUseCase());

          case 5: // pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel 
          return (T) new CrearCuentaViewModel(viewModelCImpl.grabarCuentaUsuarioUseCase());

          case 6: // pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel 
          return (T) new EmpresaViewModel(viewModelCImpl.grabarEmpresaUseCase(), viewModelCImpl.obtenerEmpresaUseCase());

          case 7: // pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel 
          return (T) new ExportaTicketViewModel(viewModelCImpl.exportaTicketUseCase(), viewModelCImpl.ticketVentaUseCase(), viewModelCImpl.obtenerEmpresaUseCase());

          case 8: // pe.pcs.cursopv.presentation.ui.home.HomeViewModel 
          return (T) new HomeViewModel(viewModelCImpl.grabarTicketUseCase(), viewModelCImpl.listarProductoUseCase(), viewModelCImpl.obtenerProductoPorCodigoBarraUseCase());

          case 9: // pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel 
          return (T) new pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel(viewModelCImpl.grabarTicketUseCase(), viewModelCImpl.listarProductoUseCase(), viewModelCImpl.obtenerProductoPorCodigoBarraUseCase());

          case 10: // pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel 
          return (T) new ImpresoraViewModel(viewModelCImpl.grabarImpresoraUseCase(), viewModelCImpl.obtenerImpresoraUseCase());

          case 11: // pe.pcs.cursopv.presentation.ui.login.LoginViewModel 
          return (T) new LoginViewModel(viewModelCImpl.obtenerUsuarioUseCase(), viewModelCImpl.existeCuentaUsuarioUseCase());

          case 12: // pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel 
          return (T) new OperacionClienteViewModel(viewModelCImpl.grabarClienteUseCase(), viewModelCImpl.obtenerClientePorIdUseCase());

          case 13: // pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel 
          return (T) new OperacionProductoViewModel(viewModelCImpl.grabarProductoUseCase(), viewModelCImpl.obtenerProductoPorIdUseCase());

          case 14: // pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel 
          return (T) new OperacionUsuarioViewModel(viewModelCImpl.grabarUsuarioUseCase(), viewModelCImpl.obtenerUsuarioPorIdUseCase());

          case 15: // pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel 
          return (T) new ProductoViewModel(viewModelCImpl.listarProductoUseCase(), viewModelCImpl.eliminarProductoUseCase());

          case 16: // pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel 
          return (T) new ReporteCajaViewModel(viewModelCImpl.reporteCajaUseCase());

          case 17: // pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel 
          return (T) new ReporteDetalleTicketViewModel(viewModelCImpl.reporteDetalleTicketUseCase(), viewModelCImpl.obtenerTicketPorIdUseCase(), viewModelCImpl.modificarProductoTicketUseCase(), viewModelCImpl.agregarProductoTicketUseCase());

          case 18: // pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel 
          return (T) new ReporteDetalleVentaViewModel(viewModelCImpl.reporteDetalleVentaUseCase(), viewModelCImpl.obtenerVentaPorIdUseCase());

          case 19: // pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel 
          return (T) new ReporteMensualViewModel(viewModelCImpl.reporteTicketMensualUseCase());

          case 20: // pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel 
          return (T) new ReporteTicketViewModel(viewModelCImpl.reporteTicketUseCase(), viewModelCImpl.obtenerTicketPorIdUseCase(), viewModelCImpl.anularTicketUseCase(), viewModelCImpl.ticketVentaUseCase());

          case 21: // pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel 
          return (T) new UsuarioViewModel(viewModelCImpl.listarUsuarioUseCase(), viewModelCImpl.eliminarUsuarioUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends CursoPvApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends CursoPvApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends CursoPvApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<UtilsAdmob> utilsAdmobProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<ClienteDao> provideClienteDaoProvider;

    private Provider<ClienteRepository> provideClienteRepositoryProvider;

    private Provider<LocalDataStore> provideDataStoreProvider;

    private Provider<EmpresaRepository> provideEmpresaRepositoryProvider;

    private Provider<ImpresoraRepository> provideImpresoraRepositoryProvider;

    private Provider<UsuarioDao> provideUsuarioDaoProvider;

    private Provider<UsuarioRepository> provideUsuarioRepositoryProvider;

    private Provider<TicketDao> provideTicketDaoProvider;

    private Provider<TicketRepository> provideTicketRepositoryProvider;

    private Provider<ProductoDao> provideProductoDaoProvider;

    private Provider<ProductoRepository> provideProductoRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.utilsAdmobProvider = DoubleCheck.provider(new SwitchingProvider<UtilsAdmob>(singletonCImpl, 0));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 3));
      this.provideClienteDaoProvider = DoubleCheck.provider(new SwitchingProvider<ClienteDao>(singletonCImpl, 2));
      this.provideClienteRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ClienteRepository>(singletonCImpl, 1));
      this.provideDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<LocalDataStore>(singletonCImpl, 5));
      this.provideEmpresaRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<EmpresaRepository>(singletonCImpl, 4));
      this.provideImpresoraRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ImpresoraRepository>(singletonCImpl, 6));
      this.provideUsuarioDaoProvider = DoubleCheck.provider(new SwitchingProvider<UsuarioDao>(singletonCImpl, 8));
      this.provideUsuarioRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UsuarioRepository>(singletonCImpl, 7));
      this.provideTicketDaoProvider = DoubleCheck.provider(new SwitchingProvider<TicketDao>(singletonCImpl, 10));
      this.provideTicketRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<TicketRepository>(singletonCImpl, 9));
      this.provideProductoDaoProvider = DoubleCheck.provider(new SwitchingProvider<ProductoDao>(singletonCImpl, 12));
      this.provideProductoRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ProductoRepository>(singletonCImpl, 11));
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @Override
    public void injectCursoPvApp(CursoPvApp cursoPvApp) {
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // pe.pcs.cursopv.presentation.common.UtilsAdmob 
          return (T) new UtilsAdmob(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // pe.pcs.cursopv.domain.repository.ClienteRepository 
          return (T) RoomModule_ProvideClienteRepositoryFactory.provideClienteRepository(singletonCImpl.provideClienteDaoProvider.get());

          case 2: // pe.pcs.cursopv.data.local.dao.ClienteDao 
          return (T) RoomModule_ProvideClienteDaoFactory.provideClienteDao(singletonCImpl.provideDatabaseProvider.get());

          case 3: // pe.pcs.cursopv.data.local.database.AppDatabase 
          return (T) RoomModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // pe.pcs.cursopv.domain.repository.EmpresaRepository 
          return (T) RoomModule_ProvideEmpresaRepositoryFactory.provideEmpresaRepository(singletonCImpl.provideDataStoreProvider.get());

          case 5: // pe.pcs.cursopv.data.storage.LocalDataStore 
          return (T) RoomModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // pe.pcs.cursopv.domain.repository.ImpresoraRepository 
          return (T) RoomModule_ProvideImpresoraRepositoryFactory.provideImpresoraRepository(singletonCImpl.provideDataStoreProvider.get());

          case 7: // pe.pcs.cursopv.domain.repository.UsuarioRepository 
          return (T) RoomModule_ProvideUsuarioRepositoryFactory.provideUsuarioRepository(singletonCImpl.provideUsuarioDaoProvider.get());

          case 8: // pe.pcs.cursopv.data.local.dao.UsuarioDao 
          return (T) RoomModule_ProvideUsuarioDaoFactory.provideUsuarioDao(singletonCImpl.provideDatabaseProvider.get());

          case 9: // pe.pcs.cursopv.domain.repository.TicketRepository 
          return (T) RoomModule_ProvideTicketRepositoryFactory.provideTicketRepository(singletonCImpl.provideTicketDaoProvider.get());

          case 10: // pe.pcs.cursopv.data.local.dao.TicketDao 
          return (T) RoomModule_ProvideTicketDaoFactory.provideTicketDao(singletonCImpl.provideDatabaseProvider.get());

          case 11: // pe.pcs.cursopv.domain.repository.ProductoRepository 
          return (T) RoomModule_ProvideProductoRepositoryFactory.provideProductoRepository(singletonCImpl.provideProductoDaoProvider.get());

          case 12: // pe.pcs.cursopv.data.local.dao.ProductoDao 
          return (T) RoomModule_ProvideProductoDaoFactory.provideProductoDao(singletonCImpl.provideDatabaseProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
