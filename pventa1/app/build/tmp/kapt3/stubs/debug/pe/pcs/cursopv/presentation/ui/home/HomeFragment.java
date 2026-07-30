package pe.pcs.cursopv.presentation.ui.home;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010/\u001a\u00020-H\u0002J\b\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020-H\u0002J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00106\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0016J\b\u00107\u001a\u00020-H\u0002J\u0010\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020:H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\u001f\u0010 R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/HomeFragment;", "Landroidx/fragment/app/Fragment;", "Lpe/pcs/cursopv/presentation/adapter/CarritoAdapter$IOnClickListener;", "<init>", "()V", "utilsAdmob", "Lpe/pcs/cursopv/presentation/common/UtilsAdmob;", "getUtilsAdmob", "()Lpe/pcs/cursopv/presentation/common/UtilsAdmob;", "setUtilsAdmob", "(Lpe/pcs/cursopv/presentation/common/UtilsAdmob;)V", "binding", "Lpe/pcs/cursopv/databinding/FragmentHomeBinding;", "homeViewModel", "Lpe/pcs/cursopv/presentation/ui/home/HomeViewModel;", "getHomeViewModel", "()Lpe/pcs/cursopv/presentation/ui/home/HomeViewModel;", "homeViewModel$delegate", "Lkotlin/Lazy;", "viewModelCliente", "Lpe/pcs/cursopv/presentation/ui/home/BuscarClienteViewModel;", "getViewModelCliente", "()Lpe/pcs/cursopv/presentation/ui/home/BuscarClienteViewModel;", "viewModelCliente$delegate", "viewModelEmpresa", "Lpe/pcs/cursopv/presentation/ui/home/BuscarEmpresaViewModel;", "getViewModelEmpresa", "()Lpe/pcs/cursopv/presentation/ui/home/BuscarEmpresaViewModel;", "viewModelEmpresa$delegate", "viewModelImpresora", "Lpe/pcs/cursopv/presentation/ui/home/BuscarImpresoraViewModel;", "getViewModelImpresora", "()Lpe/pcs/cursopv/presentation/ui/home/BuscarImpresoraViewModel;", "viewModelImpresora$delegate", "mTicket", "Lpe/pcs/cursopv/domain/model/Ticket;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initListener", "initObserver", "minimizarOpcion", "clickMas", "model", "Lpe/pcs/cursopv/domain/model/DetalleTicket;", "clickMenos", "clickEliminar", "limpiarDatos", "procesarTicket", "ticketId", "", "app_debug"})
public final class HomeFragment extends androidx.fragment.app.Fragment implements pe.pcs.cursopv.presentation.adapter.CarritoAdapter.IOnClickListener {
    @javax.inject.Inject()
    public pe.pcs.cursopv.presentation.common.UtilsAdmob utilsAdmob;
    private pe.pcs.cursopv.databinding.FragmentHomeBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy homeViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModelCliente$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModelEmpresa$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModelImpresora$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.Ticket mTicket;
    
    public HomeFragment() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.presentation.common.UtilsAdmob getUtilsAdmob() {
        return null;
    }
    
    public final void setUtilsAdmob(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.presentation.common.UtilsAdmob p0) {
    }
    
    private final pe.pcs.cursopv.presentation.ui.home.HomeViewModel getHomeViewModel() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.home.BuscarClienteViewModel getViewModelCliente() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.home.BuscarEmpresaViewModel getViewModelEmpresa() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.home.BuscarImpresoraViewModel getViewModelImpresora() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initListener() {
    }
    
    private final void initObserver() {
    }
    
    private final void minimizarOpcion() {
    }
    
    @java.lang.Override()
    public void clickMas(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.DetalleTicket model) {
    }
    
    @java.lang.Override()
    public void clickMenos(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.DetalleTicket model) {
    }
    
    @java.lang.Override()
    public void clickEliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.DetalleTicket model) {
    }
    
    private final void limpiarDatos() {
    }
    
    private final void procesarTicket(int ticketId) {
    }
}