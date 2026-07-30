package pe.pcs.cursopv.data.local.database;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&\u00a8\u0006\u000e"}, d2 = {"Lpe/pcs/cursopv/data/local/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "usuarioDao", "Lpe/pcs/cursopv/data/local/dao/UsuarioDao;", "clienteDao", "Lpe/pcs/cursopv/data/local/dao/ClienteDao;", "productoDao", "Lpe/pcs/cursopv/data/local/dao/ProductoDao;", "ticketDao", "Lpe/pcs/cursopv/data/local/dao/TicketDao;", "ventaDao", "Lpe/pcs/cursopv/data/local/dao/VentaDao;", "app_debug"})
@androidx.room.Database(entities = {pe.pcs.cursopv.data.local.entity.UsuarioEntity.class, pe.pcs.cursopv.data.local.entity.ClienteEntity.class, pe.pcs.cursopv.data.local.entity.ProductoEntity.class, pe.pcs.cursopv.data.local.entity.TicketEntity.class, pe.pcs.cursopv.data.local.entity.DetalleTicketEntity.class, pe.pcs.cursopv.data.local.entity.VentaEntity.class, pe.pcs.cursopv.data.local.entity.DetalleVentaEntity.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract pe.pcs.cursopv.data.local.dao.UsuarioDao usuarioDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract pe.pcs.cursopv.data.local.dao.ClienteDao clienteDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract pe.pcs.cursopv.data.local.dao.ProductoDao productoDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract pe.pcs.cursopv.data.local.dao.TicketDao ticketDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract pe.pcs.cursopv.data.local.dao.VentaDao ventaDao();
}