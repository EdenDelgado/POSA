package pe.pcs.cursopv.data.local.dao;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0097@\u00a2\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\'J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00100\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\'J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u001b\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00100\u00132\u0006\u0010 \u001a\u00020\u0016H\'\u00a8\u0006!"}, d2 = {"Lpe/pcs/cursopv/data/local/dao/VentaDao;", "", "insertar", "", "entidad", "Lpe/pcs/cursopv/data/local/entity/VentaEntity;", "(Lpe/pcs/cursopv/data/local/entity/VentaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarDetalle", "Lpe/pcs/cursopv/data/local/entity/DetalleVentaEntity;", "(Lpe/pcs/cursopv/data/local/entity/DetalleVentaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anularVenta", "", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarVenta", "detalles", "", "(Lpe/pcs/cursopv/data/local/entity/VentaEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reporteCajaPorFecha", "Lkotlinx/coroutines/flow/Flow;", "Lpe/pcs/cursopv/data/local/entity/report/ReporteCajaEntity;", "desde", "", "hasta", "reporteVentaPorFecha", "Lpe/pcs/cursopv/data/local/entity/report/ReporteVentaEntity;", "obtenerVentaPorId", "idventa", "reporteDetalleVenta", "Lpe/pcs/cursopv/data/local/entity/report/ReporteDetalleVentaEntity;", "reporteVentaMensual", "Lpe/pcs/cursopv/data/local/entity/report/ReporteVentaMensualEntity;", "anio", "app_debug"})
@androidx.room.Dao()
public abstract interface VentaDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.VentaEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarDetalle(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleVentaEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "UPDATE venta SET estado = \'Anulado\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object anularVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarVenta(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.VentaEntity entidad, @org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.data.local.entity.DetalleVentaEntity> detalles, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT usuario.nombre as usuario, date(fecha) as fecha, sum(total) as total FROM usuario inner join venta on usuario.id = venta.idusuario WHERE date(fecha) BETWEEN :desde AND :hasta AND lower(venta.estado) = lower(\'vigente\') GROUP BY date(fecha), usuario.nombre ORDER BY date(fecha) DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteCajaEntity>> reporteCajaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT venta.id, fecha, total, venta.estado, cliente.nombre as cliente FROM cliente inner join venta on cliente.id = venta.idcliente WHERE date(fecha) >= :desde AND date(fecha) <= :hasta ORDER BY venta.id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteVentaEntity>> reporteVentaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT venta.id, fecha, total, venta.estado, cliente.nombre as cliente FROM cliente inner join venta on cliente.id = venta.idcliente WHERE venta.id = :idventa")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerVentaPorId(int idventa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.report.ReporteVentaEntity> $completion);
    
    @androidx.room.Query(value = "SELECT producto.descripcion, detalleventa.precio, cantidad, importe FROM producto inner join detalleventa on producto.id = detalleventa.codproducto WHERE idventa=:idventa")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reporteDetalleVenta(int idventa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteDetalleVentaEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT case strftime(\'%m\', fecha) when \'01\' then \'Ene\' when \'02\' then \'Feb\' when \'03\' then \'Mar\' when \'04\' then \'Abr\' when \'05\' then \'May\' when \'06\' then \'Jun\' when \'07\' then \'Jul\' when \'08\' then \'Ago\' when \'09\' then \'Set\' when \'10\' then \'Oct\' when \'11\' then \'Nov\' when \'12\' then \'Dic\' end as mes, sum(total) as total FROM venta WHERE strftime(\'%Y\', fecha) = :anio AND lower(estado) = lower(\'vigente\') GROUP BY strftime(\'%m\', mes) ORDER BY strftime(\'%m\', mes) ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteVentaMensualEntity>> reporteVentaMensual(@org.jetbrains.annotations.NotNull()
    java.lang.String anio);
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object insertarVenta(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.dao.VentaDao $this, @org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.entity.VentaEntity entidad, @org.jetbrains.annotations.NotNull()
        java.util.List<pe.pcs.cursopv.data.local.entity.DetalleVentaEntity> detalles, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
            return null;
        }
    }
}