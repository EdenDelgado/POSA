package pe.pcs.cursopv.data.local.dao;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ$\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0097@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\bH\u0097@\u00a2\u0006\u0002\u0010\tJ.\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u00a7@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ.\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0097@\u00a2\u0006\u0002\u0010\u001dJ\u0018\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0017\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00110#2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\'J$\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00110#2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\'J\u0018\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u00112\u0006\u0010*\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00112\u0006\u0010*\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\rJ$\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00110#2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\'J$\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00110#2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\'J\u001c\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00110#2\u0006\u00104\u001a\u00020\u0019H\'\u00a8\u00065"}, d2 = {"Lpe/pcs/cursopv/data/local/dao/TicketDao;", "", "insertar", "", "entidad", "Lpe/pcs/cursopv/data/local/entity/TicketEntity;", "(Lpe/pcs/cursopv/data/local/entity/TicketEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarDetalle", "Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;", "(Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anularTicket", "", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ticketVenta", "insertarTicket", "detalles", "", "(Lpe/pcs/cursopv/data/local/entity/TicketEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agregarNuevoDetalle", "agregarProductoYActualizarTotal", "", "modificarDetalleTicket", "idTicket", "codProducto", "", "cantidad", "precio", "", "(ILjava/lang/String;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actualizarTotalTicket", "actualizarProductoYTotal", "codproducto", "obtenerEstadoTicket", "reporteCajaPorFecha", "Lkotlinx/coroutines/flow/Flow;", "Lpe/pcs/cursopv/data/local/entity/report/ReporteCajaEntity;", "desde", "hasta", "reporteTicketPorFecha", "Lpe/pcs/cursopv/data/local/entity/report/ReporteTicketEntity;", "obtenerTicketPorId", "idticket", "reporteTicketPorId", "reporteDetalleTicket", "Lpe/pcs/cursopv/data/local/entity/report/ReporteDetalleTicketEntity;", "exportaTicketPorFecha", "Lpe/pcs/cursopv/data/local/entity/report/ExportaTicketEntity;", "imprimeTicketPorId", "Lpe/pcs/cursopv/data/local/entity/report/ImprimeTicketEntity;", "reporteTicketMensual", "Lpe/pcs/cursopv/data/local/entity/report/ReporteTicketMensualEntity;", "anio", "app_debug"})
@androidx.room.Dao()
public abstract interface TicketDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.TicketEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarDetalle(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleTicketEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "UPDATE ticket SET estado = \'Anulado\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object anularTicket(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE ticket SET estado = \'Venta\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object ticketVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarTicket(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.TicketEntity entidad, @org.jetbrains.annotations.NotNull()
    java.util.List<pe.pcs.cursopv.data.local.entity.DetalleTicketEntity> detalles, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object agregarNuevoDetalle(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleTicketEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object agregarProductoYActualizarTotal(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleTicketEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "\n        UPDATE detalleticket \n        SET cantidad = :cantidad, \n            precio = :precio, \n            importe = :cantidad * :precio \n        WHERE idticket = :idTicket AND codproducto = :codProducto\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object modificarDetalleTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codProducto, int cantidad, double precio, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "\n        UPDATE ticket \n        SET total = (SELECT COALESCE(SUM(importe), 0.0) FROM detalleticket WHERE idticket = :idTicket) \n        WHERE id = :idTicket\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarTotalTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarProductoYTotal(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto, int cantidad, double precio, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT estado FROM ticket WHERE id = :idTicket")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerEstadoTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion);
    
    @androidx.room.Query(value = "SELECT usuario.nombre as usuario, date(fecha) as fecha, sum(total) as total FROM usuario inner join ticket on usuario.id = ticket.idusuario WHERE date(fecha) BETWEEN :desde AND :hasta AND lower(ticket.estado) = lower(\'vigente\') GROUP BY date(fecha), usuario.nombre ORDER BY date(fecha) DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteCajaEntity>> reporteCajaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE date(fecha) >= :desde AND date(fecha) <= :hasta ORDER BY ticket.id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteTicketEntity>> reporteTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE ticket.id = :idticket")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTicketPorId(int idticket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.report.ReporteTicketEntity> $completion);
    
    @androidx.room.Query(value = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE ticket.id = :idticket")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reporteTicketPorId(int idticket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteTicketEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT producto.codigobarra as codproducto, producto.descripcion, detalleticket.precio, cantidad, importe FROM producto inner join detalleticket on producto.codigobarra = detalleticket.codproducto WHERE idticket=:idticket")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reporteDetalleTicket(int idticket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteDetalleTicketEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT distinct detalleticket.idticket, ticket.fecha, cliente.nrocli, detalleticket.id, detalleticket.cantidad, detalleticket.codproducto, detalleticket.precio FROM ((ticket inner join detalleticket on ticket.id = detalleticket.idticket) inner join cliente on ticket.idcliente = cliente.id)  WHERE date(fecha) >= :desde AND date(fecha) <= :hasta ORDER BY ticket.id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ExportaTicketEntity>> exportaTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT detalleticket.idticket, ticket.fecha, ticket.idcliente, cliente.nombre, detalleticket.id, detalleticket.cantidad, detalleticket.codproducto, detalleticket.precio, producto.descripcion, producto.codigobarra FROM ticket inner join detalleticket on ticket.id = detalleticket.idticket inner join cliente on ticket.idcliente=cliente.id inner join producto on detalleticket.codproducto=producto.codigobarra WHERE (date(fecha) >= :desde AND date(fecha) <= :hasta)  ORDER BY ticket.id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ImprimeTicketEntity>> imprimeTicketPorId(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @androidx.room.Query(value = "SELECT case strftime(\'%m\', fecha) when \'01\' then \'Ene\' when \'02\' then \'Feb\' when \'03\' then \'Mar\' when \'04\' then \'Abr\' when \'05\' then \'May\' when \'06\' then \'Jun\' when \'07\' then \'Jul\' when \'08\' then \'Ago\' when \'09\' then \'Set\' when \'10\' then \'Oct\' when \'11\' then \'Nov\' when \'12\' then \'Dic\' end as mes, sum(total) as total FROM ticket WHERE strftime(\'%Y\', fecha) = :anio AND lower(estado) = lower(\'vigente\') GROUP BY strftime(\'%m\', mes) ORDER BY strftime(\'%m\', mes) ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.report.ReporteTicketMensualEntity>> reporteTicketMensual(@org.jetbrains.annotations.NotNull()
    java.lang.String anio);
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object insertarTicket(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.dao.TicketDao $this, @org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.entity.TicketEntity entidad, @org.jetbrains.annotations.NotNull()
        java.util.List<pe.pcs.cursopv.data.local.entity.DetalleTicketEntity> detalles, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
            return null;
        }
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object agregarProductoYActualizarTotal(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.dao.TicketDao $this, @org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.entity.DetalleTicketEntity entidad, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object actualizarProductoYTotal(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.dao.TicketDao $this, int idTicket, @org.jetbrains.annotations.NotNull()
        java.lang.String codproducto, int cantidad, double precio, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}