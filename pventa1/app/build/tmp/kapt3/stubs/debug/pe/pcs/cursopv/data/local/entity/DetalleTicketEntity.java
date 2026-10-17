package pe.pcs.cursopv.data.local.entity;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0006H\u00c6\u0003J\t\u0010%\u001a\u00020\u0006H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\nH\u00c6\u0003J\t\u0010(\u001a\u00020\nH\u00c6\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001J\t\u0010.\u001a\u00020\u0006H\u00d6\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f\u00a8\u0006/"}, d2 = {"Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;", "", "id", "", "idticket", "codproducto", "", "descripcion", "cantidad", "precio", "", "importe", "<init>", "(IILjava/lang/String;Ljava/lang/String;IDD)V", "getId", "()I", "setId", "(I)V", "getIdticket", "setIdticket", "getCodproducto", "()Ljava/lang/String;", "setCodproducto", "(Ljava/lang/String;)V", "getDescripcion", "setDescripcion", "getCantidad", "setCantidad", "getPrecio", "()D", "setPrecio", "(D)V", "getImporte", "setImporte", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "detalleticket", foreignKeys = {@androidx.room.ForeignKey(entity = pe.pcs.cursopv.data.local.entity.TicketEntity.class, parentColumns = {"id"}, childColumns = {"idticket"}, onDelete = 5), @androidx.room.ForeignKey(entity = pe.pcs.cursopv.data.local.entity.ProductoEntity.class, parentColumns = {"codigobarra"}, childColumns = {"codproducto"}, onDelete = 1)})
public final class DetalleTicketEntity {
    @androidx.room.PrimaryKey(autoGenerate = true)
    @androidx.room.ColumnInfo(name = "id")
    private int id;
    @androidx.room.ColumnInfo(name = "idticket")
    private int idticket;
    @androidx.room.ColumnInfo(name = "codproducto")
    @org.jetbrains.annotations.NotNull()
    private java.lang.String codproducto;
    @androidx.room.ColumnInfo(name = "descripcion")
    @org.jetbrains.annotations.NotNull()
    private java.lang.String descripcion;
    @androidx.room.ColumnInfo(name = "cantidad")
    private int cantidad;
    @androidx.room.ColumnInfo(name = "precio")
    private double precio;
    @androidx.room.ColumnInfo(name = "importe")
    private double importe;
    
    public DetalleTicketEntity(int id, int idticket, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, int cantidad, double precio, double importe) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    public final void setId(int p0) {
    }
    
    public final int getIdticket() {
        return 0;
    }
    
    public final void setIdticket(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCodproducto() {
        return null;
    }
    
    public final void setCodproducto(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescripcion() {
        return null;
    }
    
    public final void setDescripcion(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final int getCantidad() {
        return 0;
    }
    
    public final void setCantidad(int p0) {
    }
    
    public final double getPrecio() {
        return 0.0;
    }
    
    public final void setPrecio(double p0) {
    }
    
    public final double getImporte() {
        return 0.0;
    }
    
    public final void setImporte(double p0) {
    }
    
    public DetalleTicketEntity() {
        super();
    }
    
    public final int component1() {
        return 0;
    }
    
    public final int component2() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.entity.DetalleTicketEntity copy(int id, int idticket, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, int cantidad, double precio, double importe) {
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