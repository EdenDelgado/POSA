package pe.pcs.cursopv.presentation.ui.reporteticket;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012\u00a8\u0006\u001e"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTicketViewModel;", "Landroidx/lifecycle/ViewModel;", "exportaTicketUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/ExportaTicketUseCase;", "ticketVentaUseCase", "Lpe/pcs/cursopv/domain/usecase/ticket/TicketVentaUseCase;", "obtenerEmpresaUseCase", "Lpe/pcs/cursopv/domain/usecase/empresa/ObtenerEmpresaUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/ticket/ExportaTicketUseCase;Lpe/pcs/cursopv/domain/usecase/ticket/TicketVentaUseCase;Lpe/pcs/cursopv/domain/usecase/empresa/ObtenerEmpresaUseCase;)V", "_uiStateExporta", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/ExportaTicket;", "uiStateExporta", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateExporta", "()Lkotlinx/coroutines/flow/StateFlow;", "_empresaState", "Lpe/pcs/cursopv/domain/model/Empresa;", "empresaState", "getEmpresaState", "resetUiStateExporta", "", "exportaTicketPorFecha", "desde", "", "hasta", "obtenerEmpresa", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ExportaTicketViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.ExportaTicketUseCase exportaTicketUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.ticket.TicketVentaUseCase ticketVentaUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.empresa.ObtenerEmpresaUseCase obtenerEmpresaUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ExportaTicket>>> _uiStateExporta = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ExportaTicket>>> uiStateExporta = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.domain.model.Empresa> _empresaState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.domain.model.Empresa> empresaState = null;
    
    @javax.inject.Inject()
    public ExportaTicketViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.ExportaTicketUseCase exportaTicketUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.ticket.TicketVentaUseCase ticketVentaUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.empresa.ObtenerEmpresaUseCase obtenerEmpresaUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.ExportaTicket>>> getUiStateExporta() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.domain.model.Empresa> getEmpresaState() {
        return null;
    }
    
    public final void resetUiStateExporta() {
    }
    
    public final void exportaTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
    }
    
    public final void obtenerEmpresa() {
    }
}