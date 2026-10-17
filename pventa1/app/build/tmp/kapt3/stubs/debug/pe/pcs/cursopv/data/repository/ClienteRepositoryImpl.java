package pe.pcs.cursopv.data.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lpe/pcs/cursopv/data/repository/ClienteRepositoryImpl;", "Lpe/pcs/cursopv/domain/repository/ClienteRepository;", "clienteDao", "Lpe/pcs/cursopv/data/local/dao/ClienteDao;", "<init>", "(Lpe/pcs/cursopv/data/local/dao/ClienteDao;)V", "grabar", "", "entidad", "Lpe/pcs/cursopv/domain/model/Cliente;", "(Lpe/pcs/cursopv/domain/model/Cliente;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminar", "obtenerClientePorId", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listar", "Lkotlinx/coroutines/flow/Flow;", "", "dato", "", "app_debug"})
public final class ClienteRepositoryImpl implements pe.pcs.cursopv.domain.repository.ClienteRepository {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.data.local.dao.ClienteDao clienteDao = null;
    
    @javax.inject.Inject()
    public ClienteRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.dao.ClienteDao clienteDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Cliente entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Cliente entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerClientePorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Cliente> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.Cliente>> listar(@org.jetbrains.annotations.NotNull()
    java.lang.String dato) {
        return null;
    }
}