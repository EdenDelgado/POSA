package pe.pcs.cursopv.presentation.ui.reportecaja;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0016"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reportecaja/ReporteCajaViewModel;", "Landroidx/lifecycle/ViewModel;", "reporteCajaUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ReporteCajaUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/ticket/ReporteCajaUseCase;)V", "_uiStateCaja", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/ReporteCaja;", "uiStateCaja", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateCaja", "()Lkotlinx/coroutines/flow/StateFlow;", "resetUiStateCaja", "", "reporteCaja", "Lkotlinx/coroutines/Job;", "desde", "", "hasta", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReporteCajaViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ReporteCajaUseCase reporteCajaUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteCaja>>> _uiStateCaja = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteCaja>>> uiStateCaja = null;
    
    @javax.inject.Inject()
    public ReporteCajaViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ReporteCajaUseCase reporteCajaUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteCaja>>> getUiStateCaja() {
        return null;
    }
    
    public final void resetUiStateCaja() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job reporteCaja(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
}