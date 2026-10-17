package pe.pcs.cursopv.presentation.ui.crearcuenta;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\n\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/crearcuenta/CrearCuentaViewModel;", "Landroidx/lifecycle/ViewModel;", "useCase", "Lpe/pcs/cursopv/domain/usecase/usuario/GrabarCuentaUsuarioUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/usuario/GrabarCuentaUsuarioUseCase;)V", "_uiStateGrabar", "Landroidx/lifecycle/MutableLiveData;", "Lpe/pcs/cursopv/presentation/common/UiState;", "Lpe/pcs/cursopv/domain/model/Usuario;", "uiStateGrabar", "Landroidx/lifecycle/LiveData;", "getUiStateGrabar", "()Landroidx/lifecycle/LiveData;", "resetUiStateGrabar", "", "grabarCuenta", "Lkotlinx/coroutines/Job;", "usuario", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CrearCuentaViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.GrabarCuentaUsuarioUseCase useCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> _uiStateGrabar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> uiStateGrabar = null;
    
    @javax.inject.Inject()
    public CrearCuentaViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.GrabarCuentaUsuarioUseCase useCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> getUiStateGrabar() {
        return null;
    }
    
    public final void resetUiStateGrabar() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job grabarCuenta(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Usuario usuario) {
        return null;
    }
}