package pe.pcs.cursopv.data.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\f\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lpe/pcs/cursopv/data/repository/VentaRepositoryImpl;", "Lpe/pcs/cursopv/domain/repository/VentaRepository;", "ventaDao", "Lpe/pcs/cursopv/data/local/dao/VentaDao;", "<init>", "(Lpe/pcs/cursopv/data/local/dao/VentaDao;)V", "insertar", "", "entidad", "Lpe/pcs/cursopv/domain/model/Venta;", "(Lpe/pcs/cursopv/domain/model/Venta;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anularVenta", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reporteCajaPorFecha", "Lkotlinx/coroutines/flow/Flow;", "", "Lpe/pcs/cursopv/domain/model/ReporteCaja;", "desde", "", "hasta", "reporteVentaPorFecha", "Lpe/pcs/cursopv/domain/model/ReporteVenta;", "reporteDetalleVenta", "Lpe/pcs/cursopv/domain/model/ReporteDetalleVenta;", "obtenerVentaPorId", "idventa", "reporteVentaMensual", "Lpe/pcs/cursopv/domain/model/ReporteVentaMensual;", "anio", "app_debug"})
public final class VentaRepositoryImpl implements pe.pcs.cursopv.domain.repository.VentaRepository {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.data.local.dao.VentaDao ventaDao = null;
    
    @javax.inject.Inject()
    public VentaRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.VentaDao ventaDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Venta entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object anularVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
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
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteVenta>> reporteVentaPorFecha(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object reporteDetalleVenta(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pe.pcs.cursopv.domain.model.ReporteDetalleVenta>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerVentaPorId(int idventa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.ReporteVenta> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ReporteVentaMensual>> reporteVentaMensual(@org.jetbrains.annotations.NotNull()
    java.lang.String anio) {
        return null;
    }
}