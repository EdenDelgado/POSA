package pe.pcs.cursopv.presentation.ui.usuario;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0012\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00a8\u0006\u001c"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/usuario/OperacionUsuarioViewModel;", "Landroidx/lifecycle/ViewModel;", "grabarUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/GrabarUsuarioUseCase;", "obtenerUsuarioPorIdUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/ObtenerUsuarioPorIdUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/usuario/GrabarUsuarioUseCase;Lpe/pcs/cursopv/domain/usecase/usuario/ObtenerUsuarioPorIdUseCase;)V", "_uiStateGrabar", "Landroidx/lifecycle/MutableLiveData;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "uiStateGrabar", "Landroidx/lifecycle/LiveData;", "getUiStateGrabar", "()Landroidx/lifecycle/LiveData;", "_uiStateObtenerPorId", "Lpe/pcs/cursopv/domain/model/Usuario;", "uiStateObtenerPorId", "getUiStateObtenerPorId", "resetUiStateGrabar", "", "resetUiStateObtenerPorId", "grabar", "Lkotlinx/coroutines/Job;", "entidad", "obtenerPorId", "id", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class OperacionUsuarioViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.GrabarUsuarioUseCase grabarUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> _uiStateGrabar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> uiStateGrabar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> _uiStateObtenerPorId = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> uiStateObtenerPorId = null;
    
    @javax.inject.Inject()
    public OperacionUsuarioViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.GrabarUsuarioUseCase grabarUsuarioUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> getUiStateGrabar() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> getUiStateObtenerPorId() {
        return null;
    }
    
    public final void resetUiStateGrabar() {
    }
    
    public final void resetUiStateObtenerPorId() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Usuario entidad) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job obtenerPorId(int id) {
        return null;
    }
}