package pe.pcs.cursopv.presentation.ui.impresora;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0012\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/impresora/ImpresoraViewModel;", "Landroidx/lifecycle/ViewModel;", "grabarImpresoraUseCase", "Lpe/pcs/cursopv/domain/usecase/impresora/GrabarImpresoraUseCase;", "obtenerImpresoraUseCase", "Lpe/pcs/cursopv/domain/usecase/impresora/ObtenerImpresoraUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/impresora/GrabarImpresoraUseCase;Lpe/pcs/cursopv/domain/usecase/impresora/ObtenerImpresoraUseCase;)V", "_uiStateGrabar", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "uiStateGrabar", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateGrabar", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateObtener", "Lpe/pcs/cursopv/domain/model/Impresora;", "uiStateObtener", "getUiStateObtener", "resetUiStateGrabar", "resetUiStateObtener", "grabar", "Lkotlinx/coroutines/Job;", "model", "obtener", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ImpresoraViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.impresora.GrabarImpresoraUseCase grabarImpresoraUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase obtenerImpresoraUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<kotlin.Unit>> _uiStateGrabar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<kotlin.Unit>> uiStateGrabar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> _uiStateObtener = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> uiStateObtener = null;
    
    @javax.inject.Inject()
    public ImpresoraViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.impresora.GrabarImpresoraUseCase grabarImpresoraUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.impresora.ObtenerImpresoraUseCase obtenerImpresoraUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<kotlin.Unit>> getUiStateGrabar() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Impresora>> getUiStateObtener() {
        return null;
    }
    
    public final void resetUiStateGrabar() {
    }
    
    public final void resetUiStateObtener() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Impresora model) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job obtener() {
        return null;
    }
}