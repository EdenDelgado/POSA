package pe.pcs.cursopv.data.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ.\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016J$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001e0\u001d2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016J$\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001e0\u001d2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016J$\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\'0\u001e0\u001d2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001e2\u0006\u0010\f\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001e0\u001d2\u0006\u0010.\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lpe/pcs/cursopv/data/repository/TicketRepositoryImpl;", "Lpe/pcs/cursopv/domain/repository/TicketRepository;", "ticketDao", "Lpe/pcs/cursopv/data/local/dao/TicketDao;", "<init>", "(Lpe/pcs/cursopv/data/local/dao/TicketDao;)V", "insertar", "", "entidad", "Lpe/pcs/cursopv/domain/model/Ticket;", "(Lpe/pcs/cursopv/domain/model/Ticket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anularTicket", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ticketVenta", "modificarProductoTicket", "", "idTicket", "codproducto", "", "cantidad", "precio", "", "(ILjava/lang/String;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agregarProductoATicket", "detalle", "Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;", "(Lpe/pcs/cursopv/data/local/entity/DetalleTicketEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reporteCajaPorFecha", "Lkotlinx/coroutines/flow/Flow;", "", "Lpe/pcs/cursopv/domain/model/ReporteCaja;", "desde", "hasta", "reporteTicketPorFecha", "Lpe/pcs/cursopv/domain/model/ReporteTicket;", "exportaTicketPorFecha", "Lpe/pcs/cursopv/domain/model/ExportaTicket;", "imprimeTicketPorId", "Lpe/pcs/cursopv/domain/model/ImprimeTicket;", "reporteDetalleTicket", "Lpe/pcs/cursopv/domain/model/ReporteDetalleTicket;", "obtenerTicketPorId", "idticket", "reporteTicketMensual", "Lpe/pcs/cursopv/domain/model/ReporteTicketMensual;", "anio", "app_debug"})
public final class TicketRepositoryImpl implements pe.pcs.cursopv.domain.repository.TicketRepository {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.data.local.dao.TicketDao ticketDao = null;
    
    @javax.inject.Inject()
    public TicketRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.TicketDao ticketDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Ticket entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object anularTicket(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object ticketVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object modificarProductoTicket(int idTicket, @org.jetbrains.annotations.NotNull()
    java.lang.String codproducto, int cantidad, double precio, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object agregarProductoATicket(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.DetalleTicketEntity detalle, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteCaja>> reporteCajaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteTicket>> reporteTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ExportaTicket>> exportaTicketPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ImprimeTicket>> imprimeTicketPorId(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object reporteDetalleTicket(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleTicket>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerTicketPorId(int idticket, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.ReporteTicket> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteTicketMensual>> reporteTicketMensual(@org.jetbrains.annotations.NotNull()
    java.lang.String anio) {
        return null;
    }
}