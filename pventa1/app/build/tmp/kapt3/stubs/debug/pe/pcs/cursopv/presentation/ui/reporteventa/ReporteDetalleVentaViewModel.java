package pe.pcs.cursopv.presentation.ui.reporteventa;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010\u00a8\u0006\u001d"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteventa/ReporteDetalleVentaViewModel;", "Landroidx/lifecycle/ViewModel;", "reporteDetalleVentaUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ReporteDetalleVentaUseCase;", "obtenerVentaPorIdUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ObtenerVentaPorIdUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/ticket/ReporteDetalleVentaUseCase;Lpe/pcs/cursopv/domain/usecase/ticket/ObtenerVentaPorIdUseCase;)V", "_uiStateDetalle", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/ReporteDetalleVenta;", "uiStateDetalle", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateDetalle", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateObtener", "Lpe/pcs/cursopv/domain/model/ReporteVenta;", "uiStateObtener", "getUiStateObtener", "resetUiStateDetalle", "", "resetUiStateObtener", "obtenerVentaPorId", "Lkotlinx/coroutines/Job;", "id", "", "reporteDetalleventa", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReporteDetalleVentaViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleVentaUseCase reporteDetalleVentaUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ObtenerVentaPorIdUseCase obtenerVentaPorIdUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleVenta>>> _uiStateDetalle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleVenta>>> uiStateDetalle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteVenta>> _uiStateObtener = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteVenta>> uiStateObtener = null;
    
    @javax.inject.Inject()
    public ReporteDetalleVentaViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleVentaUseCase reporteDetalleVentaUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ObtenerVentaPorIdUseCase obtenerVentaPorIdUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleVenta>>> getUiStateDetalle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteVenta>> getUiStateObtener() {
        return null;
    }
    
    public final void resetUiStateDetalle() {
    }
    
    public final void resetUiStateObtener() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job obtenerVentaPorId(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job reporteDetalleventa(int id) {
        return null;
    }
}