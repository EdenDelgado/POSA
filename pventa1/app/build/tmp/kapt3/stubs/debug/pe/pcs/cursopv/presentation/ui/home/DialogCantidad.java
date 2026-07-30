package pe.pcs.cursopv.presentation.ui.home;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "binding", "Lpe/pcs/cursopv/databinding/DialogCantidadBinding;", "titulo", "", "mensaje", "precio", "", "iOnClickListener", "Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad$IOnClickListener;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "actualizarCantidad", "", "cantidad", "", "IOnClickListener", "Companion", "app_debug"})
public final class DialogCantidad extends androidx.fragment.app.DialogFragment {
    private pe.pcs.cursopv.databinding.DialogCantidadBinding binding;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String titulo = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String mensaje = "";
    private double precio = 0.0;
    private pe.pcs.cursopv.presentation.ui.home.DialogCantidad.IOnClickListener iOnClickListener;
    private static final int DEFAULT_CANTIDAD = 1;
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.presentation.ui.home.DialogCantidad.Companion Companion = null;
    
    public DialogCantidad() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.app.Dialog onCreateDialog(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    private final void actualizarCantidad(int cantidad) {
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad$Companion;", "", "<init>", "()V", "DEFAULT_CANTIDAD", "", "newInstance", "Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad;", "titulo", "", "mensaje", "precio", "", "iOnClickListener", "Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad$IOnClickListener;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final pe.pcs.cursopv.presentation.ui.home.DialogCantidad newInstance(@org.jetbrains.annotations.NotNull()
        java.lang.String titulo, @org.jetbrains.annotations.NotNull()
        java.lang.String mensaje, double precio, @org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.presentation.ui.home.DialogCantidad.IOnClickListener iOnClickListener) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/DialogCantidad$IOnClickListener;", "", "enviarItem", "", "cantidad", "", "precio", "", "app_debug"})
    public static abstract interface IOnClickListener {
        
        public abstract void enviarItem(int cantidad, double precio);
    }
}