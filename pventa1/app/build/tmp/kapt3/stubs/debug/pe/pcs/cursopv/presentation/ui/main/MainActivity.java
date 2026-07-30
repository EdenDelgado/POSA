package pe.pcs.cursopv.presentation.ui.main;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/main/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "utilsAdmob", "Lpe/pcs/cursopv/presentation/common/UtilsAdmob;", "getUtilsAdmob", "()Lpe/pcs/cursopv/presentation/common/UtilsAdmob;", "setUtilsAdmob", "(Lpe/pcs/cursopv/presentation/common/UtilsAdmob;)V", "appBarConfiguration", "Landroidx/navigation/ui/AppBarConfiguration;", "binding", "Lpe/pcs/cursopv/databinding/ActivityMainBinding;", "barcodeBuffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "dispatchKeyEvent", "", "event", "Landroid/view/KeyEvent;", "onSupportNavigateUp", "Companion", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    @javax.inject.Inject()
    public pe.pcs.cursopv.presentation.common.UtilsAdmob utilsAdmob;
    private androidx.navigation.ui.AppBarConfiguration appBarConfiguration;
    private pe.pcs.cursopv.databinding.ActivityMainBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.StringBuilder barcodeBuffer = null;
    @org.jetbrains.annotations.Nullable()
    private static pe.pcs.cursopv.domain.model.Usuario mUsuario;
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.presentation.ui.main.MainActivity.Companion Companion = null;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.presentation.common.UtilsAdmob getUtilsAdmob() {
        return null;
    }
    
    public final void setUtilsAdmob(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.presentation.common.UtilsAdmob p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    /**
     * Intercepta los eventos físicos de teclado/scanner antes de que afecten la UI.
     */
    @java.lang.Override()
    public boolean dispatchKeyEvent(@org.jetbrains.annotations.NotNull()
    android.view.KeyEvent event) {
        return false;
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/main/MainActivity$Companion;", "", "<init>", "()V", "mUsuario", "Lpe/pcs/cursopv/domain/model/Usuario;", "getMUsuario", "()Lpe/pcs/cursopv/domain/model/Usuario;", "setMUsuario", "(Lpe/pcs/cursopv/domain/model/Usuario;)V", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final pe.pcs.cursopv.domain.model.Usuario getMUsuario() {
            return null;
        }
        
        public final void setMUsuario(@org.jetbrains.annotations.Nullable()
        pe.pcs.cursopv.domain.model.Usuario p0) {
        }
    }
}