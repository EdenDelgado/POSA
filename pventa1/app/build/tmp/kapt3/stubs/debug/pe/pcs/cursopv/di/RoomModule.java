package pe.pcs.cursopv.di;

@dagger.Module()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0010H\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0012H\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0007J\u0010\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lpe/pcs/cursopv/di/RoomModule;", "", "<init>", "()V", "DATABASE_NAME", "", "provideDatabase", "Lpe/pcs/cursopv/data/local/database/AppDatabase;", "context", "Landroid/content/Context;", "provideDataStore", "Lpe/pcs/cursopv/data/storage/LocalDataStore;", "provideUsuarioDao", "Lpe/pcs/cursopv/data/local/dao/UsuarioDao;", "db", "provideClienteDao", "Lpe/pcs/cursopv/data/local/dao/ClienteDao;", "provideProductoDao", "Lpe/pcs/cursopv/data/local/dao/ProductoDao;", "provideTicketDao", "Lpe/pcs/cursopv/data/local/dao/TicketDao;", "provideVentaDao", "Lpe/pcs/cursopv/data/local/dao/VentaDao;", "provideUsuarioRepository", "Lpe/pcs/cursopv/domain/repository/UsuarioRepository;", "dao", "provideClienteRepository", "Lpe/pcs/cursopv/domain/repository/ClienteRepository;", "provideProductoRepository", "Lpe/pcs/cursopv/domain/repository/ProductoRepository;", "provideTicketRepository", "Lpe/pcs/cursopv/domain/repository/TicketRepository;", "provideVentaRepository", "Lpe/pcs/cursopv/domain/repository/VentaRepository;", "provideEmpresaRepository", "Lpe/pcs/cursopv/domain/repository/EmpresaRepository;", "dataSotre", "provideImpresoraRepository", "Lpe/pcs/cursopv/domain/repository/ImpresoraRepository;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class RoomModule {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DATABASE_NAME = "CursoPv6";
    @org.jetbrains.annotations.NotNull()
    public static final pe.pcs.cursopv.di.RoomModule INSTANCE = null;
    
    private RoomModule() {
        super();
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.database.AppDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.storage.LocalDataStore provideDataStore(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.dao.UsuarioDao provideUsuarioDao(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.database.AppDatabase db) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.dao.ClienteDao provideClienteDao(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.database.AppDatabase db) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.dao.ProductoDao provideProductoDao(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.database.AppDatabase db) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.dao.TicketDao provideTicketDao(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.database.AppDatabase db) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.data.local.dao.VentaDao provideVentaDao(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.database.AppDatabase db) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.UsuarioRepository provideUsuarioRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.UsuarioDao dao) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.ClienteRepository provideClienteRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.ClienteDao dao) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.ProductoRepository provideProductoRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.ProductoDao dao) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.TicketRepository provideTicketRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.TicketDao dao) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.VentaRepository provideVentaRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.VentaDao dao) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.EmpresaRepository provideEmpresaRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.storage.LocalDataStore dataSotre) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pe.pcs.cursopv.domain.repository.ImpresoraRepository provideImpresoraRepository(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.storage.LocalDataStore dataSotre) {
        return null;
    }
}