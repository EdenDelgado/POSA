package pe.pcs.cursopv.presentation.ui.cambiarclave;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0015"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/cambiarclave/CambiarClaveViewModel;", "Landroidx/lifecycle/ViewModel;", "actualizarClaveUsuarioUseCase", "Lpe/pcs/cursopv/domain/usecase/usuario/ActualizarClaveUsuarioUseCase;", "<init>", "(Lpe/pcs/cursopv/domain/usecase/usuario/ActualizarClaveUsuarioUseCase;)V", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Lpe/pcs/cursopv/presentation/common/UiState;", "", "uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "resetUiState", "", "actualizarClave", "Lkotlinx/coroutines/Job;", "id", "clave", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CambiarClaveViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.usecase.usuario.ActualizarClaveUsuarioUseCase actualizarClaveUsuarioUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> uiState = null;
    
    @javax.inject.Inject()
    public CambiarClaveViewModel(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.usecase.usuario.ActualizarClaveUsuarioUseCase actualizarClaveUsuarioUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<pe.pcs.cursopv.presentation.common.UiState<java.lang.Integer>> getUiState() {
        return null;
    }
    
    public final void resetUiState() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job actualizarClave(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String clave) {
        return null;
    }
}