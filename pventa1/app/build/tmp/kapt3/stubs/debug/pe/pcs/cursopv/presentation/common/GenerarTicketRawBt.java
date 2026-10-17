package pe.pcs.cursopv.presentation.common;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0002J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lpe/pcs/cursopv/presentation/common/GenerarTicketRawBt;", "", "<init>", "()V", "TOT_CARACTER_LINEA", "", "TOT_CARACTER_DETALLE", "comprobante", "", "entidad", "Lpe/pcs/cursopv/domain/model/Ticket;", "empresa", "Lpe/pcs/cursopv/domain/model/Empresa;", "generarDetalle", "ticket", "agregaArticulo", "cantidad", "descripcion", "importe", "", "centrarLinea", "texto", "maxCaracteresPorLinea", "agregarTotales", "valor", "totCaracteres", "app_debug"})
public final class GenerarTicketRawBt {
    private static final int TOT_CARACTER_LINEA = 32;
    private static final int TOT_CARACTER_DETALLE = 22;
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.presentation.common.GenerarTicketRawBt INSTANCE = null;
    
    private GenerarTicketRawBt() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String comprobante(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Ticket entidad, @org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Empresa empresa) {
        return null;
    }
    
    private final java.lang.String generarDetalle(pe.pcs.cursopv.domain.model.Ticket ticket) {
        return null;
    }
    
    private final java.lang.String agregaArticulo(int cantidad, java.lang.String descripcion, double importe) {
        return null;
    }
    
    private final java.lang.String centrarLinea(java.lang.String texto, int maxCaracteresPorLinea) {
        return null;
    }
    
    private final java.lang.String agregarTotales(java.lang.String texto, double valor, int totCaracteres) {
        return null;
    }
}