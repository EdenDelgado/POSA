package pe.pcs.cursopv.presentation.ui.reporteticket;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\u0010\u0010&\u001a\u00020 2\u0006\u0010\'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0016H\u0016J\b\u0010,\u001a\u00020 H\u0002J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0086@\u00a2\u0006\u0002\u00101J\u0010\u00102\u001a\u00020 2\u0006\u00103\u001a\u00020.H\u0002J\b\u00104\u001a\u00020 H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00065"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTicketFragment;", "Landroidx/fragment/app/Fragment;", "Lpe/pcs/cursopv/presentation/adapter/ExportaTicketAdapter$IOnClickListener;", "<init>", "()V", "_binding", "Lpe/pcs/cursopv/databinding/FragmentExportaTicketBinding;", "binding", "getBinding", "()Lpe/pcs/cursopv/databinding/FragmentExportaTicketBinding;", "viewModel", "Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTicketViewModel;", "getViewModel", "()Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTicketViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mAdapter", "Lpe/pcs/cursopv/presentation/adapter/ExportaTicketAdapter;", "getMAdapter", "()Lpe/pcs/cursopv/presentation/adapter/ExportaTicketAdapter;", "mAdapter$delegate", "tex", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initRecyclerView", "initListeners", "initObserver", "buscarPorFechas", "clickItem", "model", "Lpe/pcs/cursopv/domain/model/ExportaTicket;", "displayRecord", "title", "data", "ejecutarProbarConexion", "probarConexionSqlServer", "", "empresa", "Lpe/pcs/cursopv/domain/model/Empresa;", "(Lpe/pcs/cursopv/domain/model/Empresa;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mostrarCargando", "cargando", "onDestroyView", "app_debug"})
public final class ExportaTicketFragment extends androidx.fragment.app.Fragment implements pe.pcs.cursopv.presentation.adapter.ExportaTicketAdapter.IOnClickListener {
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.databinding.FragmentExportaTicketBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy mAdapter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String tex = "";
    
    public ExportaTicketFragment() {
        super();
    }
    
    private final pe.pcs.cursopv.databinding.FragmentExportaTicketBinding getBinding() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTicketViewModel getViewModel() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.adapter.ExportaTicketAdapter getMAdapter() {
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
    
    private final void initRecyclerView() {
    }
    
    private final void initListeners() {
    }
    
    private final void initObserver() {
    }
    
    private final void buscarPorFechas() {
    }
    
    @java.lang.Override()
    public void clickItem(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.ExportaTicket model) {
    }
    
    @java.lang.Override()
    public void displayRecord(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String data) {
    }
    
    private final void ejecutarProbarConexion() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object probarConexionSqlServer(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Empresa empresa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final void mostrarCargando(boolean cargando) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}