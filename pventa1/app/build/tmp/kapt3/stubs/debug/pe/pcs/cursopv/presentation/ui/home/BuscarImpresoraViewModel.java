package pe.pcs.cursopv.presentation.ui.home;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0010\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0018"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/BuscarImpresoraViewModel;", "Landroidx/lifecycle/ViewModel;", "obtenerImpresoraUseCase", "Lpe/pcs/cursopv/domain/usecase/impresora/ObtenerImpresoraUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/impresora/ObtenerImpresoraUseCase;)V", "_itemImpresora", "Landroidx/lifecycle/MutableLiveData;", "Lpe/pcs/cursopv/domain/model/Impresora;", "itemImpresora", "Landroidx/lifecycle/LiveData;", "getItemImpresora", "()Landroidx/lifecycle/LiveData;", "_uiStateImpresora", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "uiStateImpresora", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateImpresora", "()Lkotlinx/coroutines/flow/StateFlow;", "resetUiStateImpresora", "", "obtenerImpresora", "Lkotlinx/coroutines/Job;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class BuscarImpresoraViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase obtenerImpresoraUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.domain.model.Impresora> _itemImpresora = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.domain.model.Impresora> itemImpresora = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> _uiStateImpresora = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> uiStateImpresora = null;
    
    @javax.inject.Inject()
    public BuscarImpresoraViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase obtenerImpresoraUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.domain.model.Impresora> getItemImpresora() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> getUiStateImpresora() {
        return null;
    }
    
    public final void resetUiStateImpresora() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job obtenerImpresora() {
        return null;
    }
}