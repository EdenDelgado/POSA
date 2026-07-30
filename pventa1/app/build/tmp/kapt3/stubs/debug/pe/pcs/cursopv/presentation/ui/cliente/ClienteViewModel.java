package pe.pcs.cursopv.presentation.ui.cliente;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010\u00a8\u0006\u001e"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/cliente/ClienteViewModel;", "Landroidx/lifecycle/ViewModel;", "listarClienteUseCase", "Lpe/pcs/cursopv/domain/usecase/cliente/ListarClienteUseCase;", "eliminarClienteUseCase", "Lpe/pcs/cursopv/domain/usecase/cliente/EliminarClienteUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/cliente/ListarClienteUseCase;Lpe/pcs/cursopv/domain/usecase/cliente/EliminarClienteUseCase;)V", "_uiStateListar", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/Cliente;", "uiStateListar", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateListar", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateEliminar", "", "uiStateEliminar", "getUiStateEliminar", "resetUiStateListar", "", "resetUiStateEliminar", "listar", "Lkotlinx/coroutines/Job;", "dato", "", "eliminar", "entidad", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ClienteViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase listarClienteUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.cliente.EliminarClienteUseCase eliminarClienteUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> _uiStateListar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> uiStateListar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> _uiStateEliminar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> uiStateEliminar = null;
    
    @javax.inject.Inject()
    public ClienteViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.cliente.ListarClienteUseCase listarClienteUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.cliente.EliminarClienteUseCase eliminarClienteUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Cliente>>> getUiStateListar() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> getUiStateEliminar() {
        return null;
    }
    
    public final void resetUiStateListar() {
    }
    
    public final void resetUiStateEliminar() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job listar(@org.jetbrains.annotations.NotNull()
    java.lang.String dato) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Cliente entidad) {
        return null;
    }
}