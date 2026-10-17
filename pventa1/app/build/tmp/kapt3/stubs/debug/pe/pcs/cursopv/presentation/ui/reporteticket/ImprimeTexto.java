package pe.pcs.cursopv.presentation.ui.reporteticket;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ImprimeTexto;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "editTextFileName", "Landroid/widget/EditText;", "editTextContent", "buttonSaveExternal", "Landroid/widget/Button;", "tex", "", "getTex", "()Ljava/lang/String;", "setTex", "(Ljava/lang/String;)V", "createFileLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "promptForFileCreation", "saveContentToUri", "uri", "Landroid/net/Uri;", "Companion", "app_debug"})
public final class ImprimeTexto extends androidx.appcompat.app.AppCompatActivity {
    private android.widget.EditText editTextFileName;
    private android.widget.EditText editTextContent;
    private android.widget.Button buttonSaveExternal;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String tex = "";
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> createFileLauncher = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String EXTRA_NOMBRE_REPORTE = "nombre_reporte";
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.presentation.ui.reporteticket.ImprimeTexto.Companion Companion = null;
    
    public ImprimeTexto() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTex() {
        return null;
    }
    
    public final void setTex(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void promptForFileCreation() {
    }
    
    private final void saveContentToUri(android.net.Uri uri) {
    }
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lpe/pcs/cursopv/presentation/ui/reporteticket/ImprimeTexto$Companion;", "", "<init>", "()V", "EXTRA_NOMBRE_REPORTE", "", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "nombreReporte", "app_debug"})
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