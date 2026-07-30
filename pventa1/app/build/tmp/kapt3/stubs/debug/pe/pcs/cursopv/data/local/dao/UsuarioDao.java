package pe.pcs.cursopv.data.local.dao;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\'J \u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0097@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u001b"}, d2 = {"Lpe/pcs/cursopv/data/local/dao/UsuarioDao;", "", "insertar", "", "usuario", "Lpe/pcs/cursopv/data/local/entity/UsuarioEntity;", "(Lpe/pcs/cursopv/data/local/entity/UsuarioEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actualizar", "", "eliminar", "listarPorNombre", "Lkotlinx/coroutines/flow/Flow;", "", "nombre", "", "obtenerUsuario", "email", "clave", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerUsuarioPorId", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "existeCuenta", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actualizarClave", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grabarCuenta", "app_debug"})
@androidx.room.Dao()
public abstract interface UsuarioDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuario Where nombre Like \'%\' || :nombre || \'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.data.local.entity.UsuarioEntity>> listarPorNombre(@org.jetbrains.annotations.NotNull()
    java.lang.String nombre);
    
    @androidx.room.Query(value = "SELECT * FROM usuario Where vigente=1 AND email=:email AND clave=:clave")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerUsuario(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String clave, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.UsuarioEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuario Where id=:id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerUsuarioPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.UsuarioEntity> $completion);
    
    @androidx.room.Query(value = "SELECT ifnull(count(id), 0) FROM usuario")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object existeCuenta(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE usuario SET clave=:clave Where id=:id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarClave(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String clave, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object grabarCuenta(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.data.local.entity.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.UsuarioEntity> $completion);
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object grabarCuenta(@org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.dao.UsuarioDao $this, @org.jetbrains.annotations.NotNull()
        pe.pcs.cursopv.data.local.entity.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super pe.pcs.cursopv.data.local.entity.UsuarioEntity> $completion) {
            return null;
        }
    }
}