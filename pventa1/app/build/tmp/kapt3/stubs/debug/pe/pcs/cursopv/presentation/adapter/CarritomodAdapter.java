package pe.pcs.cursopv.presentation.adapter;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0014\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter$BindViewHolder;", "listener", "Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter$IOnClickListener;", "<init>", "(Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter$IOnClickListener;)V", "lista", "", "Lpe/pcs/cursopv/domain/model/DetalleTicket;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "setData", "_lista", "IOnClickListener", "BindViewHolder", "app_debug"})
public final class CarritomodAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<pe.pcs.cursopv.presentation.adapter.CarritomodAdapter.BindViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.presentation.adapter.CarritomodAdapter.IOnClickListener listener = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> lista;
    
    public CarritomodAdapter(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.presentation.adapter.CarritomodAdapter.IOnClickListener listener) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public pe.pcs.cursopv.presentation.adapter.CarritomodAdapter.BindViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.presentation.adapter.CarritomodAdapter.BindViewHolder holder, int position) {
    }
    
    public final void setData(@org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> _lista) {
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter$BindViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lpe/pcs/cursopv/databinding/ItemsCarritoBinding;", "<init>", "(Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter;Lpe/pcs/cursopv/databinding/ItemsCarritoBinding;)V", "enlazar", "", "model", "Lpe/pcs/cursopv/domain/model/DetalleTicket;", "app_debug"})
    public final class BindViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final pe.pcs.cursopv.databinding.ItemsCarritoBinding binding = null;
        
        public BindViewHolder(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.databinding.ItemsCarritoBinding binding) {
            super(null);
        }
        
        public final void enlazar(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.domain.model.DetalleTicket model) {
        }
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\b"}, d2 = {"Lpe/pcs/cursopv/presentation/adapter/CarritomodAdapter$IOnClickListener;", "", "clickMas", "", "model", "Lpe/pcs/cursopv/domain/model/DetalleTicket;", "clickMenos", "clickEliminar", "app_debug"})
    public static abstract interface IOnClickListener {
        
        public abstract void clickMas(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.domain.model.DetalleTicket model);
        
        public abstract void clickMenos(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.domain.model.DetalleTicket model);
        
        public abstract void clickEliminar(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.domain.model.DetalleTicket model);
    }
}