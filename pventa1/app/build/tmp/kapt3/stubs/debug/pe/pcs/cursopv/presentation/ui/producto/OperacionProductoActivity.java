package pe.pcs.cursopv.presentation.ui.producto;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/producto/OperacionProductoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lpe/pcs/cursopv/databinding/ActivityOperacionProductoBinding;", "viewModel", "Lpe/pcs/cursopv/presentation/ui/producto/OperacionProductoViewModel;", "getViewModel", "()Lpe/pcs/cursopv/presentation/ui/producto/OperacionProductoViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "args", "Lpe/pcs/cursopv/presentation/ui/producto/OperacionProductoActivityArgs;", "getArgs", "()Lpe/pcs/cursopv/presentation/ui/producto/OperacionProductoActivityArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "_id", "", "permisos", "Lpe/pcs/libpcs/PermissionUtils;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initListener", "initObserver", "barcodeLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/journeyapps/barcodescanner/ScanOptions;", "kotlin.jvm.PlatformType", "leerCodigoBarra", "app_debug"})
public final class OperacionProductoActivity extends androidx.appcompat.app.AppCompatActivity {
    private pe.pcs.cursopv.databinding.ActivityOperacionProductoBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.navigation.NavArgsLazy args$delegate = null;
    private int _id = 0;
    private pe.pcs.libpcs.PermissionUtils permisos;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<com.journeyapps.barcodescanner.ScanOptions> barcodeLauncher = null;
    
    public OperacionProductoActivity() {
        super();
    }
    
    private final pe.pcs.cursopv.presentation.ui.producto.OperacionProductoViewModel getViewModel() {
        return null;
    }
    
    private final pe.pcs.cursopv.presentation.ui.producto.OperacionProductoActivityArgs getArgs() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initListener() {
    }
    
    private final void initObserver() {
    }
    
    private final void leerCodigoBarra() {
    }
}