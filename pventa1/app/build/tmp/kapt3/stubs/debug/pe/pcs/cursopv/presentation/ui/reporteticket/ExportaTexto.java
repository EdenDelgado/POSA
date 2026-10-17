package pe.pcs.cursopv.presentation.ui.reporteticket;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTexto;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lpe/pcs/cursopv/databinding/TextoExportaBinding;", "contenidoTexto", "", "getContenidoTexto", "()Ljava/lang/String;", "setContenidoTexto", "(Ljava/lang/String;)V", "createFileLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "obtenerDatosIntent", "initListener", "promptForFileCreation", "saveContentToUri", "uri", "Landroid/net/Uri;", "Companion", "app_debug"})
public final class ExportaTexto extends androidx.appcompat.app.AppCompatActivity {
    private pe.pcs.cursopv.databinding.TextoExportaBinding binding;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String contenidoTexto = "";
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> createFileLauncher = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String EXTRA_NOMBRE_REPORTE = "nombre_reporte";
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.presentation.ui.reporteticket.ExportaTexto.Companion Companion = null;
    
    public ExportaTexto() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getContenidoTexto() {
        return null;
    }
    
    public final void setContenidoTexto(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void obtenerDatosIntent() {
    }
    
    private final void initListener() {
    }
    
    private final void promptForFileCreation() {
    }
    
    private final void saveContentToUri(android.net.Uri uri) {
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ExportaTexto$Companion;", "", "<init>", "()V", "EXTRA_NOMBRE_REPORTE", "", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "nombreReporte", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.content.Intent newIntent(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.Nullable()
        java.lang.String nombreReporte) {
            return null;
        }
    }
}