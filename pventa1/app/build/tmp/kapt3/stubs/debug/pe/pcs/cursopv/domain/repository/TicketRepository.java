package pe.pcs.cursopv.domain.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH&J$\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH&J$\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH&J$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH&J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010&\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\'\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u001c\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001a0\u00192\u0006\u0010*\u001a\u00020\u000fH&\u00a8\u0006+"}, d2 = {"Lpe/pcs/cursopv/domain/repository/TicketRepository;", "", "insertar", "", "entidad", "Lpe/pcs/cursopv/domain/model/Ticket;", "(Lpe/pcs/cursopv/domain/model/Ticket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anularTicket", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ticketVenta", "modificarProductoTicket", "", "idTicket", "codProducto", "", "cantidad", "precio", "", "(ILjava/lang/String;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agregarProductoATicket", "detalle", "Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;", "(Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reporteCajaPorFecha", "Lkotlinx/coroutines/flow/Flow;", "", "Lpe/pcs/cursopv/domain/model/ReporteCaja;", "desde", "hasta", "reporteTicketPorFecha", "Lpe/pcs/cursopv/domain/model/ReporteTicket;", "exportaTicketPorFecha", "Lpe/pcs/cursopv/domain/model/ExportaTicket;", "imprimeTicketPorId", "Lpe/pcs/cursopv/domain/model/ImprimeTicket;", "reporteDetalleTicket", "Lpe/pcs/cursopv/domain/model/ReporteDetalleTicket;", "obtenerTicketPorId", "idticket", "reporteTicketMensual", "Lpe/pcs/cursopv/domain/model/ReporteTicketMensual;", "anio", "app_debug"})
public abstract interface TicketRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Ticket entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object anularTicket(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object ticketVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object modificarProductoTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codProducto, int cantidad, double precio, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object agregarProductoATicket(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleTicketEntity detalle, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteCaja>> reporteCajaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteTicket>> reporteTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ExportaTicket>> exportaTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ImprimeTicket>> imprimeTicketPorId(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reporteDetalleTicket(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleTicket>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTicketPorId(int idticket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.ReporteTicket> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteTicketMensual>> reporteTicketMensual(@org.jetbrains.annotations.NotNull()
    java.lang.String anio);
}