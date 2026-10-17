package pe.pcs.cursopv.domain.model;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u0007H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003Jk\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H\u00c6\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020\u0003H\u00d6\u0001J\t\u0010=\u001a\u00020\u0005H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001a\u00a8\u0006>"}, d2 = {"Lpe/pcs/cursopv/domain/model/Ticket;", "", "id", "", "fecha", "", "total", "", "estado", "idusuario", "detalles", "", "Lpe/pcs/cursopv/domain/model/DetalleTicket;", "cliente", "Lpe/pcs/cursopv/domain/model/Cliente;", "uuid", "daterecord", "<init>", "(ILjava/lang/String;DLjava/lang/String;ILjava/util/List;Lpe/pcs/cursopv/domain/model/Cliente;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getFecha", "()Ljava/lang/String;", "setFecha", "(Ljava/lang/String;)V", "getTotal", "()D", "setTotal", "(D)V", "getEstado", "setEstado", "getIdusuario", "setIdusuario", "getDetalles", "()Ljava/util/List;", "setDetalles", "(Ljava/util/List;)V", "getCliente", "()Lpe/pcs/cursopv/domain/model/Cliente;", "setCliente", "(Lpe/pcs/cursopv/domain/model/Cliente;)V", "getUuid", "setUuid", "getDaterecord", "setDaterecord", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class Ticket {
    private int id;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String fecha;
    private double total;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String estado;
    private int idusuario;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> detalles;
    @org.jetbrains.annotations.Nullable()
    private pe.pcs.cursopv.domain.model.Cliente cliente;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String uuid;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String daterecord;
    
    public Ticket(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, double total, @org.jetbrains.annotations.NotNull()
    java.lang.String estado, int idusuario, @org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> detalles, @org.jetbrains.annotations.Nullable()
    pe.pcs.cursopv.domain.model.Cliente cliente, @org.jetbrains.annotations.NotNull()
    java.lang.String uuid, @org.jetbrains.annotations.NotNull()
    java.lang.String daterecord) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    public final void setId(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFecha() {
        return null;
    }
    
    public final void setFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final double getTotal() {
        return 0.0;
    }
    
    public final void setTotal(double p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEstado() {
        return null;
    }
    
    public final void setEstado(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final int getIdusuario() {
        return 0;
    }
    
    public final void setIdusuario(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> getDetalles() {
        return null;
    }
    
    public final void setDetalles(@org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final pe.pcs.cursopv.domain.model.Cliente getCliente() {
        return null;
    }
    
    public final void setCliente(@org.jetbrains.annotations.Nullable()
    pe.pcs.cursopv.domain.model.Cliente p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUuid() {
        return null;
    }
    
    public final void setUuid(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDaterecord() {
        return null;
    }
    
    public final void setDaterecord(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public Ticket() {
        super();
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final pe.pcs.cursopv.domain.model.Cliente component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.model.Ticket copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, double total, @org.jetbrains.annotations.NotNull()
    java.lang.String estado, int idusuario, @org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.domain.model.DetalleTicket> detalles, @org.jetbrains.annotations.Nullable()
    pe.pcs.cursopv.domain.model.Cliente cliente, @org.jetbrains.annotations.NotNull()
    java.lang.String uuid, @org.jetbrains.annotations.NotNull()
    java.lang.String daterecord) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}