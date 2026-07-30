package pe.pcs.cursopv.presentation.ui.home;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000e0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001a"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/home/BuscarClienteViewModel;", "Landroidx/lifecycle/ViewModel;", "listarClienteUseCase", "Lpe/pcs/cursopv/domain/usecase/cliente/ListarClienteUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/cliente/ListarClienteUseCase;)V", "_itemCliente", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/domain/model/Cliente;", "itemCliente", "Lkotlinx/coroutines/flow/StateFlow;", "getItemCliente", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateCliente", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "uiStateCliente", "getUiStateCliente", "asignarCliente", "", "item", "resetUiStateCliente", "listarCliente", "Lkotlinx/coroutines/Job;", "dato", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class BuscarClienteViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase listarClienteUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.domain.model.Cliente> _itemCliente = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.domain.model.Cliente> itemCliente = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> _uiStateCliente = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> uiStateCliente = null;
    
    @javax.inject.Inject()
    public BuscarClienteViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase listarClienteUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.domain.model.Cliente> getItemCliente() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> getUiStateCliente() {
        return null;
    }
    
    public final void asignarCliente(@org.jetbrains.annotations.Nullable()
    pe.pcs.cursopv.domain.model.Cliente item) {
    }
    
    public final void resetUiStateCliente() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job listarCliente(@org.jetbrains.annotations.NotNull()
    java.lang.String dato) {
        return null;
    }
}