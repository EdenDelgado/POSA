package pe.pcs.cursopv.data.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lpe/pcs/cursopv/data/repository/ImpresoraRepositoryImpl;", "Lpe/pcs/cursopv/domain/repository/ImpresoraRepository;", "localDataSotre", "Lpe/pcs/cursopv/data/storage/LocalDataStore;", "<init>", "(Lpe/pcs/cursopv/data/storage/LocalDataStore;)V", "grabar", "", "model", "Lpe/pcs/cursopv/domain/model/Impresora;", "(Lpe/pcs/cursopv/domain/model/Impresora;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtener", "Lkotlinx/coroutines/flow/Flow;", "app_debug"})
public final class ImpresoraRepositoryImpl implements pe.pcs.cursopv.domain.repository.ImpresoraRepository {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.data.storage.LocalDataStore localDataSotre = null;
    
    @javax.inject.Inject()
    public ImpresoraRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.storage.LocalDataStore localDataSotre) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Impresora model, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<pe.pcs.cursopv.domain.model.Impresora> obtener() {
        return null;
    }
}