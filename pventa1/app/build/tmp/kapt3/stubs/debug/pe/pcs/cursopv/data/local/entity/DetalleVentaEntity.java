package pe.pcs.cursopv.data.local.entity;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\u0007H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001J\t\u0010.\u001a\u00020\u0005H\u00d6\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015\u00a8\u0006/"}, d2 = {"Lpe/pcs/cursopv/data/local/entity/DetalleVentaEntity;", "", "id", "", "descripcion", "", "precio", "", "importe", "cantidad", "idventa", "codproducto", "<init>", "(ILjava/lang/String;DDIILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getDescripcion", "()Ljava/lang/String;", "setDescripcion", "(Ljava/lang/String;)V", "getPrecio", "()D", "setPrecio", "(D)V", "getImporte", "setImporte", "getCantidad", "setCantidad", "getIdventa", "setIdventa", "getCodproducto", "setCodproducto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "detalleventa", foreignKeys = {@androidx.room.ForeignKey(entity = pe.pcs.cursopv.data.local.entity.VentaEntity.class, parentColumns = {"id"}, childColumns = {"idventa"}, onDelete = 5), @androidx.room.ForeignKey(entity = pe.pcs.cursopv.data.local.entity.ProductoEntity.class, parentColumns = {"id"}, childColumns = {"codproducto"}, onDelete = 1)})
public final class DetalleVentaEntity {
    @androidx.room.PrimaryKey(autoGenerate = true)
    @androidx.room.ColumnInfo(name = "id")
    private int id;
    @androidx.room.ColumnInfo(name = "descripcion")
    @org.jetbrains.annotations.NotNull()
    private java.lang.String descripcion;
    @androidx.room.ColumnInfo(name = "precio")
    private double precio;
    @androidx.room.ColumnInfo(name = "importe")
    private double importe;
    @androidx.room.ColumnInfo(name = "cantidad")
    private int cantidad;
    @androidx.room.ColumnInfo(name = "idventa")
    private int idventa;
    @androidx.room.ColumnInfo(name = "codproducto")
    @org.jetbrains.annotations.NotNull()
    private java.lang.String codproducto;
    
    public DetalleVentaEntity(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, double precio, double importe, int cantidad, int idventa, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    public final void setId(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescripcion() {
        return null;
    }
    
    public final void setDescripcion(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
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
    
    public final int getCantidad() {
        return 0;
    }
    
    public final void setCantidad(int p0) {
    }
    
    public final int getIdventa() {
        return 0;
    }
    
    public final void setIdventa(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCodproducto() {
        return null;
    }
    
    public final void setCodproducto(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public DetalleVentaEntity() {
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
    
    public final double component4() {
        return 0.0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.entity.DetalleVentaEntity copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, double precio, double importe, int cantidad, int idventa, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto) {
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