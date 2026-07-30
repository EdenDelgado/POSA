package pe.pcs.cursopv.presentation.ui.usuario;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R%\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n0\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/usuario/UsuarioViewModel;", "Landroidx/lifecycle/ViewModel;", "listarUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/ListarUsuarioUseCase;", "eliminarUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/EliminarUsuarioUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/usuario/ListarUsuarioUseCase;Lpe/pcs/cursopv/domain/usecase/usuario/EliminarUsuarioUseCase;)V", "_uiStateListar", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "Lpe/pcs/cursopv/domain/model/Usuario;", "uiStateListar", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateListar", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateEliminar", "Landroidx/lifecycle/MutableLiveData;", "", "uiStateEliminar", "Landroidx/lifecycle/LiveData;", "getUiStateEliminar", "()Landroidx/lifecycle/LiveData;", "resetUiStateListar", "", "resetUiStateEliminar", "listar", "Lkotlinx/coroutines/Job;", "dato", "", "eliminar", "entidad", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class UsuarioViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.ListarUsuarioUseCase listarUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.EliminarUsuarioUseCase eliminarUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Usuario>>> _uiStateListar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Usuario>>> uiStateListar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> _uiStateEliminar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> uiStateEliminar = null;
    
    @javax.inject.Inject()
    public UsuarioViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.ListarUsuarioUseCase listarUsuarioUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.EliminarUsuarioUseCase eliminarUsuarioUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pe.pcs.cursopv.presentation.common.UiState<java.util.List<pe.pcs.cursopv.domain.model.Usuario>>> getUiStateListar() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> getUiStateEliminar() {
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
    pe.pcs.cursopv.domain.model.Usuario entidad) {
        return null;
    }
}