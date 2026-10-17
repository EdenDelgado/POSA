package pe.pcs.cursopv.presentation.ui.reporteticket;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001aH\u0016J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\bH\u0016J\u0018\u0010\'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001eH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lpe/pcs/cursopv/presentation/adapter/DetalleTicketAdapter$IOnClickListener;", "Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad$IOnClickListener;", "Lpe/pcs/cursopv/presentation/ui/reporteticket/DialogBuscarProducto$IOnProductoSeleccionado;", "<init>", "()V", "productoNuevoElegido", "Lpe/pcs/cursopv/domain/model/Producto;", "binding", "Lpe/pcs/cursopv/databinding/ActivityReporteDetalleTicketBinding;", "viewModel", "Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketViewModel;", "getViewModel", "()Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "args", "Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketActivityArgs;", "getArgs", "()Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketActivityArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "detalleAdapter", "Lpe/pcs/cursopv/presentation/adapter/DetalleTicketAdapter;", "itemSeleccionado", "Lpe/pcs/cursopv/domain/model/ReporteDetalleTicket;", "isEditing", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "esTicketEditable", "initListener", "clickEditarItem", "model", "onProductoElegido", "producto", "enviarItem", "cantidad", "", "precio", "", "initObserver", "app_debug"})
public final class ReporteDetalleTicketActivity extends androidx.appcompat.app.AppCompatActivity implements pe.pcs.cursopv.presentation.adapter.DetalleTicketAdapter.IOnClickListener, pe.pcs.cursopv.presentation.ui.home.DialogCantidad.IOnClickListener, pe.pcs.cursopv.presentation.ui.reporteticket.DialogBuscarProducto.IOnProductoSeleccionado {
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.Producto productoNuevoElegido;
    private pe.pcs.cursopv.databinding.ActivityReporteDetalleTicketBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.navigation.NavArgsLazy args$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.presentation.adapter.DetalleTicketAdapter detalleAdapter = null;
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.ReporteDetalleTicket itemSeleccionado;
    private boolean isEditing = false;
    
    public ReporteDetalleTicketActivity() {
        super();
    }
    
    private final pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketViewModel getViewModel() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.reporteticket.ReporteDetalleTicketActivityArgs getArgs() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final boolean esTicketEditable() {
        return false;
    }
    
    private final void initListener() {
    }
    
    @java.lang.Override()
    public void clickEditarItem(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ReporteDetalleTicket model) {
    }
    
    @java.lang.Override()
    public void onProductoElegido(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Producto producto) {
    }
    
    @java.lang.Override()
    public void enviarItem(int cantidad, double precio) {
    }
    
    private final void initObserver() {
    }
}