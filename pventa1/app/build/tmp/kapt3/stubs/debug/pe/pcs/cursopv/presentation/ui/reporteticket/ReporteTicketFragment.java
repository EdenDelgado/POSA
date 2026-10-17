package pe.pcs.cursopv.presentation.ui.reporteticket;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\u0010\u0010&\u001a\u00020\"2\u0006\u0010\'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\"2\u0006\u0010\'\u001a\u00020(H\u0016J\u0010\u0010*\u001a\u00020\"2\u0006\u0010\'\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020\"2\u0006\u0010\'\u001a\u00020(H\u0016J\b\u0010,\u001a\u00020\"H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteTicketFragment;", "Landroidx/fragment/app/Fragment;", "Lpe/pcs/cursopv/presentation/adapter/ReporteTicketAdapter$IOnClickListener;", "<init>", "()V", "binding", "Lpe/pcs/cursopv/databinding/FragmentReporteTicketBinding;", "viewModel", "Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteTicketViewModel;", "getViewModel", "()Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteTicketViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "viewModelEmpresa", "Lpe/pcs/cursopv/presentation/ui/home/BuscarEmpresaViewModel;", "getViewModelEmpresa", "()Lpe/pcs/cursopv/presentation/ui/home/BuscarEmpresaViewModel;", "viewModelEmpresa$delegate", "viewModelImpresora", "Lpe/pcs/cursopv/presentation/ui/home/BuscarImpresoraViewModel;", "getViewModelImpresora", "()Lpe/pcs/cursopv/presentation/ui/home/BuscarImpresoraViewModel;", "viewModelImpresora$delegate", "mTicket", "Lpe/pcs/cursopv/domain/model/Ticket;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initListener", "initObserver", "clickAnular", "model", "Lpe/pcs/cursopv/domain/model/ReporteTicket;", "clickVenta", "clickImprime", "clickDetalle", "buscarPorFechas", "app_debug"})
public final class ReporteTicketFragment extends androidx.fragment.app.Fragment implements pe.pcs.cursopv.presentation.adapter.ReporteTicketAdapter.IOnClickListener {
    private pe.pcs.cursopv.databinding.FragmentReporteTicketBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModelEmpresa$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModelImpresora$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.Ticket mTicket;
    
    public ReporteTicketFragment() {
        super();
    }
    
    private final pe.pcs.cursopv.presentation.ui.reporteticket.ReporteTicketViewModel getViewModel() {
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
    
    @java.lang.Override()
    public void clickAnular(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ReporteTicket model) {
    }
    
    @java.lang.Override()
    public void clickVenta(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ReporteTicket model) {
    }
    
    @java.lang.Override()
    public void clickImprime(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ReporteTicket model) {
    }
    
    @java.lang.Override()
    public void clickDetalle(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ReporteTicket model) {
    }
    
    private final void buscarPorFechas() {
    }
}