package pe.pcs.cursopv.presentation.ui.login;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00a8\u0006\u001d"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/login/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "obtenerUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/ObtenerUsuarioUseCase;", "existeCuentaUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/ExisteCuentaUsuarioUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/usuario/ObtenerUsuarioUseCase;Lpe/pcs/cursopv/domain/usecase/usuario/ExisteCuentaUsuarioUseCase;)V", "_uiStateLogin", "Landroidx/lifecycle/MutableLiveData;", "Lpe/pcs/cursopv/presentation/common/UiState;", "Lpe/pcs/cursopv/domain/model/Usuario;", "uiStateLogin", "Landroidx/lifecycle/LiveData;", "getUiStateLogin", "()Landroidx/lifecycle/LiveData;", "_uiStateExisteCuenta", "", "uiStateExisteCuenta", "getUiStateExisteCuenta", "resetUiStateLogin", "", "resetUiStateExisteCuenta", "login", "Lkotlinx/coroutines/Job;", "email", "", "clave", "existeCuenta", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class LoginViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioUseCase obtenerUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.ExisteCuentaUsuarioUseCase existeCuentaUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> _uiStateLogin = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> uiStateLogin = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> _uiStateExisteCuenta = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> uiStateExisteCuenta = null;
    
    @javax.inject.Inject()
    public LoginViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.ObtenerUsuarioUseCase obtenerUsuarioUseCase, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.ExisteCuentaUsuarioUseCase existeCuentaUsuarioUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<pe.pcs.cursopv.domain.model.Usuario>> getUiStateLogin() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> getUiStateExisteCuenta() {
        return null;
    }
    
    public final void resetUiStateLogin() {
    }
    
    public final void resetUiStateExisteCuenta() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job login(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String clave) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job existeCuenta() {
        return null;
    }
}