package pe.pcs.cursopv.data.local.dao;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00140\u00132\u0006\u0010\u0015\u001a\u00020\fH\'\u00a8\u0006\u0016"}, d2 = {"Lpe/pcs/cursopv/data/local/dao/ProductoDao;", "", "insertar", "", "producto", "Lpe/pcs/cursopv/data/local/entity/ProductoEntity;", "(Lpe/pcs/cursopv/data/local/entity/ProductoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actualizar", "", "eliminar", "existeCodigoBarra", "codigobarra", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerProductoPorId", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerProductoPorCodigoBarra", "listar", "Lkotlinx/coroutines/flow/Flow;", "", "dato", "app_debug"})
@androidx.room.Dao()
public abstract interface ProductoDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ProductoEntity producto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ProductoEntity producto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.ProductoEntity producto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT count(id) FROM producto Where codigobarra = :codigobarra")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object existeCodigoBarra(@org.jetbrains.annotations.NotNull()
    java.lang.String codigobarra, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerProductoPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.ProductoEntity> $completion);
    
    @androidx.room.Query(value = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where codigobarra = :codigobarra")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerProductoPorCodigoBarra(@org.jetbrains.annotations.NotNull()
    java.lang.String codigobarra, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.ProductoEntity> $completion);
    
    @androidx.room.Query(value = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where descripcion LIKE \'%\' || :dato || \'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.ProductoEntity>> listar(@org.jetbrains.annotations.NotNull()
    java.lang.String dato);
}