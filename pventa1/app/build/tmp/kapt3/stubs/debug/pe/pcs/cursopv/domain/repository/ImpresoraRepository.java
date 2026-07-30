package pe.pcs.cursopv.domain.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bH&\u00a8\u0006\t"}, d2 = {"Lpe/pcs/cursopv/domain/repository/ImpresoraRepository;", "", "grabar", "", "model", "Lpe/pcs/cursopv/domain/model/Impresora;", "(Lpe/pcs/cursopv/domain/model/Impresora;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtener", "Lkotlinx/coroutines/flow/Flow;", "app_debug"})
public abstract interface ImpresoraRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Impresora model, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<pe.pcs.cursopv.domain.model.Impresora> obtener();
}