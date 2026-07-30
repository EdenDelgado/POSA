package pe.pcs.cursopv.data.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lpe/pcs/cursopv/data/repository/ProductoRepositoryImpl;", "Lpe/pcs/cursopv/domain/repository/ProductoRepository;", "dao", "Lpe/pcs/cursopv/data/local/dao/ProductoDao;", "<init>", "(Lpe/pcs/cursopv/data/local/dao/ProductoDao;)V", "grabar", "", "entidad", "Lpe/pcs/cursopv/domain/model/Producto;", "(Lpe/pcs/cursopv/domain/model/Producto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminar", "obtenerPorId", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerPorCodigoBarra", "codigoBarra", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listar", "Lkotlinx/coroutines/flow/Flow;", "", "dato", "app_debug"})
public final class ProductoRepositoryImpl implements pe.pcs.cursopv.domain.repository.ProductoRepository {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.data.local.dao.ProductoDao dao = null;
    
    @javax.inject.Inject()
    public ProductoRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.ProductoDao dao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Producto entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Producto entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Producto> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerPorCodigoBarra(@org.jetbrains.annotations.NotNull()
    java.lang.String codigoBarra, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Producto> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.Producto>> listar(@org.jetbrains.annotations.NotNull()
    java.lang.String dato) {
        return null;
    }
}