package pe.pcs.cursopv.data.local.dao;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\'\u00a8\u0006\u0012"}, d2 = {"Lpe/pcs/cursopv/data/local/dao/ClienteDao;", "", "insertar", "", "entidad", "Lpe/pcs/cursopv/data/local/entity/ClienteEntity;", "(Lpe/pcs/cursopv/data/local/entity/ClienteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actualizar", "", "eliminar", "obtenerClientePorId", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listarPorNombre", "Lkotlinx/coroutines/flow/Flow;", "", "dato", "", "app_debug"})
@androidx.room.Dao()
public abstract interface ClienteDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ClienteEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ClienteEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ClienteEntity entidad, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT id, nombre, nrocli, calle, numero, numint, colonia, estado, mail, vigente FROM cliente WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerClientePorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.ClienteEntity> $completion);
    
    @androidx.room.Query(value = "SELECT id, nombre, nrocli,  calle, numero, numint, colonia, estado, mail, vigente FROM cliente WHERE nombre Like \'%\'||:dato||\'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.ClienteEntity>> listarPorNombre(@org.jetbrains.annotations.NotNull()
    java.lang.String dato);
}