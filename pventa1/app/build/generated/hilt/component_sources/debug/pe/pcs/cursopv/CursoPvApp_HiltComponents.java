package pe.pcs.cursopv;

import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_SavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.android.scopes.ActivityRetainedScoped;
import dagger.hilt.android.scopes.ActivityScoped;
import dagger.hilt.android.scopes.FragmentScoped;
import dagger.hilt.android.scopes.ServiceScoped;
import dagger.hilt.android.scopes.ViewModelScoped;
import dagger.hilt.android.scopes.ViewScoped;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.migration.DisableInstallInCheck;
import javax.annotation.processing.Generated;
import javax.inject.Singleton;
import pe.pcs.cursopv.di.RoomModule;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.cambiarclave.CambiarClaveViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.cliente.ClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.cliente.OperacionClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.crearcuenta.CrearCuentaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.empresa.EmpresaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.home.CatalogoFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.home.HomeFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.home.HomeViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.impresora.ImpresoraViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.login.LoginActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.login.LoginViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.main.MainActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.pdv.PdvFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.producto.ProductoFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.producto.ProductoViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.producto.ReporteListaPrecio_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reportecaja.ReporteCajaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reportemensual.ReporteMensualViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.DialogBuscarProducto_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTexto_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteDetalleVentaViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.reporteventa.ReporteventaFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioActivity_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.usuario.OperacionUsuarioViewModel_HiltModules;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioFragment_GeneratedInjector;
import pe.pcs.cursopv.presentation.ui.usuario.UsuarioViewModel_HiltModules;

@Generated("dagger.hilt.processor.internal.root.RootProcessor")
public final class CursoPvApp_HiltComponents {
  private CursoPvApp_HiltComponents() {
  }

  @Module(
      subcomponents = ServiceC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ServiceCBuilderModule {
    @Binds
    ServiceComponentBuilder bind(ServiceC.Builder builder);
  }

  @Module(
      subcomponents = ActivityRetainedC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityRetainedCBuilderModule {
    @Binds
    ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
  }

  @Module(
      subcomponents = ActivityC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityCBuilderModule {
    @Binds
    ActivityComponentBuilder bind(ActivityC.Builder builder);
  }

  @Module(
      subcomponents = ViewModelC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewModelCBuilderModule {
    @Binds
    ViewModelComponentBuilder bind(ViewModelC.Builder builder);
  }

  @Module(
      subcomponents = ViewC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewCBuilderModule {
    @Binds
    ViewComponentBuilder bind(ViewC.Builder builder);
  }

  @Module(
      subcomponents = FragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface FragmentCBuilderModule {
    @Binds
    FragmentComponentBuilder bind(FragmentC.Builder builder);
  }

  @Module(
      subcomponents = ViewWithFragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewWithFragmentCBuilderModule {
    @Binds
    ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
  }

  @Component(
      modules = {
          ApplicationContextModule.class,
          ActivityRetainedCBuilderModule.class,
          ServiceCBuilderModule.class,
          HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class,
          RoomModule.class
      }
  )
  @Singleton
  public abstract static class SingletonC implements FragmentGetContextFix.FragmentGetContextFixEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint,
      ServiceComponentManager.ServiceComponentBuilderEntryPoint,
      SingletonComponent,
      GeneratedComponent,
      CursoPvApp_GeneratedInjector {
  }

  @Subcomponent
  @ServiceScoped
  public abstract static class ServiceC implements ServiceComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ServiceComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          BuscarClienteViewModel_HiltModules.KeyModule.class,
          BuscarEmpresaViewModel_HiltModules.KeyModule.class,
          BuscarImpresoraViewModel_HiltModules.KeyModule.class,
          CambiarClaveViewModel_HiltModules.KeyModule.class,
          ClienteViewModel_HiltModules.KeyModule.class,
          CrearCuentaViewModel_HiltModules.KeyModule.class,
          ActivityCBuilderModule.class,
          ViewModelCBuilderModule.class,
          EmpresaViewModel_HiltModules.KeyModule.class,
          ExportaTicketViewModel_HiltModules.KeyModule.class,
          HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class,
          HiltWrapper_SavedStateHandleModule.class,
          HomeViewModel_HiltModules.KeyModule.class,
          pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel_HiltModules.KeyModule.class,
          ImpresoraViewModel_HiltModules.KeyModule.class,
          LoginViewModel_HiltModules.KeyModule.class,
          OperacionClienteViewModel_HiltModules.KeyModule.class,
          OperacionProductoViewModel_HiltModules.KeyModule.class,
          OperacionUsuarioViewModel_HiltModules.KeyModule.class,
          ProductoViewModel_HiltModules.KeyModule.class,
          ReporteCajaViewModel_HiltModules.KeyModule.class,
          ReporteDetalleTicketViewModel_HiltModules.KeyModule.class,
          ReporteDetalleVentaViewModel_HiltModules.KeyModule.class,
          ReporteMensualViewModel_HiltModules.KeyModule.class,
          ReporteTicketViewModel_HiltModules.KeyModule.class,
          UsuarioViewModel_HiltModules.KeyModule.class
      }
  )
  @ActivityRetainedScoped
  public abstract static class ActivityRetainedC implements ActivityRetainedComponent,
      ActivityComponentManager.ActivityComponentBuilderEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityRetainedComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          FragmentCBuilderModule.class,
          ViewCBuilderModule.class,
          HiltWrapper_ActivityModule.class,
          HiltWrapper_DefaultViewModelFactories_ActivityModule.class
      }
  )
  @ActivityScoped
  public abstract static class ActivityC implements ActivityComponent,
      DefaultViewModelFactories.ActivityEntryPoint,
      HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint,
      FragmentComponentManager.FragmentComponentBuilderEntryPoint,
      ViewComponentManager.ViewComponentBuilderEntryPoint,
      GeneratedComponent,
      OperacionClienteActivity_GeneratedInjector,
      CrearCuentaActivity_GeneratedInjector,
      LoginActivity_GeneratedInjector,
      MainActivity_GeneratedInjector,
      OperacionProductoActivity_GeneratedInjector,
      ExportaTexto_GeneratedInjector,
      ReporteDetalleTicketActivity_GeneratedInjector,
      ReporteDetalleVentaActivity_GeneratedInjector,
      OperacionUsuarioActivity_GeneratedInjector {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          BuscarClienteViewModel_HiltModules.BindsModule.class,
          BuscarEmpresaViewModel_HiltModules.BindsModule.class,
          BuscarImpresoraViewModel_HiltModules.BindsModule.class,
          CambiarClaveViewModel_HiltModules.BindsModule.class,
          ClienteViewModel_HiltModules.BindsModule.class,
          CrearCuentaViewModel_HiltModules.BindsModule.class,
          EmpresaViewModel_HiltModules.BindsModule.class,
          ExportaTicketViewModel_HiltModules.BindsModule.class,
          HiltWrapper_HiltViewModelFactory_ViewModelModule.class,
          HomeViewModel_HiltModules.BindsModule.class,
          pe.pcs.cursopv.presentation.ui.pdv.HomeViewModel_HiltModules.BindsModule.class,
          ImpresoraViewModel_HiltModules.BindsModule.class,
          LoginViewModel_HiltModules.BindsModule.class,
          OperacionClienteViewModel_HiltModules.BindsModule.class,
          OperacionProductoViewModel_HiltModules.BindsModule.class,
          OperacionUsuarioViewModel_HiltModules.BindsModule.class,
          ProductoViewModel_HiltModules.BindsModule.class,
          ReporteCajaViewModel_HiltModules.BindsModule.class,
          ReporteDetalleTicketViewModel_HiltModules.BindsModule.class,
          ReporteDetalleVentaViewModel_HiltModules.BindsModule.class,
          ReporteMensualViewModel_HiltModules.BindsModule.class,
          ReporteTicketViewModel_HiltModules.BindsModule.class,
          UsuarioViewModel_HiltModules.BindsModule.class
      }
  )
  @ViewModelScoped
  public abstract static class ViewModelC implements ViewModelComponent,
      HiltViewModelFactory.ViewModelFactoriesEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewModelComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewC implements ViewComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewComponentBuilder {
    }
  }

  @Subcomponent(
      modules = ViewWithFragmentCBuilderModule.class
  )
  @FragmentScoped
  public abstract static class FragmentC implements FragmentComponent,
      DefaultViewModelFactories.FragmentEntryPoint,
      ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint,
      GeneratedComponent,
      CambiarClaveFragment_GeneratedInjector,
      ClienteFragment_GeneratedInjector,
      EmpresaFragment_GeneratedInjector,
      BuscarClienteFragment_GeneratedInjector,
      CatalogoFragment_GeneratedInjector,
      HomeFragment_GeneratedInjector,
      ImpresoraFragment_GeneratedInjector,
      PdvFragment_GeneratedInjector,
      ProductoFragment_GeneratedInjector,
      ReporteListaPrecio_GeneratedInjector,
      ReporteCajaFragment_GeneratedInjector,
      ReporteMensualFragment_GeneratedInjector,
      DialogBuscarProducto_GeneratedInjector,
      ExportaTicketFragment_GeneratedInjector,
      ReporteTicketFragment_GeneratedInjector,
      ReporteventaFragment_GeneratedInjector,
      UsuarioFragment_GeneratedInjector {
    @Subcomponent.Builder
    abstract interface Builder extends FragmentComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewWithFragmentC implements ViewWithFragmentComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewWithFragmentComponentBuilder {
    }
  }
}
