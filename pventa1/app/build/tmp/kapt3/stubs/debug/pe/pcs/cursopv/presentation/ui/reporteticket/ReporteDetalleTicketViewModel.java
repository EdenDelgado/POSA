package pe.pcs.cursopv.presentation.ui.reporteticket;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J\u000e\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020(J\u000e\u0010)\u001a\u00020&2\u0006\u0010\'\u001a\u00020(J.\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u000200J&\u00101\u001a\u00020&2\u0006\u0010+\u001a\u00020(2\u0006\u00102\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u000200R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\u0016\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00130\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00130\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u001e\u0010\u001d\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u00130\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019\u00a8\u00063"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ReporteDetalleTicketViewModel;", "Landroidx/lifecycle/ViewModel;", "reporteDetalleTicketUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ReporteDetalleTicketUseCase;", "obtenerTicketPorIdUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ObtenerTicketPorIdUseCase;", "modificarProductoTicketUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ModificarProductoTicketUseCase;", "agregarProductoTicketUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/AgregarProductoTicketUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/ticket/ReporteDetalleTicketUseCase;Lpe/pcs/cursopv/domain/usecase/ticket/ObtenerTicketPorIdUseCase;Lpe/pcs/cursopv/domain/usecase/ticket/ModificarProductoTicketUseCase;Lpe/pcs/cursopv/domain/usecase/ticket/AgregarProductoTicketUseCase;)V", "value", "Lpe/pcs/cursopv/domain/model/ReporteTicket;", "ticketActual", "getTicketActual", "()Lpe/pcs/cursopv/domain/model/ReporteTicket;", "_uiStateDetalle", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/ReporteDetalleTicket;", "uiStateDetalle", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateDetalle", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateObtener", "uiStateObtener", "getUiStateObtener", "_uiStateModificar", "", "uiStateModificar", "getUiStateModificar", "resetUiStateDetalle", "", "resetUiStateObtener", "resetUiStateModificar", "obtenerTicketPorId", "Lkotlinx/coroutines/Job;", "id", "", "reporteDetalleTicket", "agregarProductoTicket", "idTicket", "codigobarra", "descripcion", "cantidad", "precio", "", "modificarProductoTicket", "codproducto", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReporteDetalleTicketViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleTicketUseCase reporteDetalleTicketUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ObtenerTicketPorIdUseCase obtenerTicketPorIdUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ModificarProductoTicketUseCase modificarProductoTicketUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.AgregarProductoTicketUseCase agregarProductoTicketUseCase = null;
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.ReporteTicket ticketActual;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleTicket>>> _uiStateDetalle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleTicket>>> uiStateDetalle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteTicket>> _uiStateObtener = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteTicket>> uiStateObtener = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.String>> _uiStateModificar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.String>> uiStateModificar = null;
    
    @javax.inject.Inject()
    public ReporteDetalleTicketViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ReporteDetalleTicketUseCase reporteDetalleTicketUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ObtenerTicketPorIdUseCase obtenerTicketPorIdUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ModificarProductoTicketUseCase modificarProductoTicketUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.AgregarProductoTicketUseCase agregarProductoTicketUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final pe.pcs.cursopv.domain.model.ReporteTicket getTicketActual() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleTicket>>> getUiStateDetalle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.ReporteTicket>> getUiStateObtener() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.String>> getUiStateModificar() {
        return null;
    }
    
    public final void resetUiStateDetalle() {
    }
    
    public final void resetUiStateObtener() {
    }
    
    public final void resetUiStateModificar() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job obtenerTicketPorId(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job reporteDetalleTicket(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job agregarProductoTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codigobarra, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, int cantidad, double precio) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job modificarProductoTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto, int cantidad, double precio) {
        return null;
    }
}