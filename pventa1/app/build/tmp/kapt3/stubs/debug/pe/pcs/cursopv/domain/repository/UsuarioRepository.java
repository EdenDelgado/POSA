package pe.pcs.cursopv.domain.repository;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ \u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u000bH&\u00a8\u0006\u0019"}, d2 = {"Lpe/pcs/cursopv/domain/repository/UsuarioRepository;", "", "grabar", "", "usuario", "Lpe/pcs/cursopv/domain/model/Usuario;", "(Lpe/pcs/cursopv/domain/model/Usuario;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminar", "actualizarClave", "id", "clave", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerUsuario", "email", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerUsuarioPorId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "existeCuenta", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grabarCuenta", "listar", "Lkotlinx/coroutines/flow/Flow;", "", "dato", "app_debug"})
public abstract interface UsuarioRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object grabar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Usuario usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Usuario usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarClave(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String clave, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerUsuario(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String clave, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Usuario> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerUsuarioPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Usuario> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object existeCuenta(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object grabarCuenta(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.model.Usuario usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Usuario> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.Usuario>> listar(@org.jetbrains.annotations.NotNull()
    java.lang.String dato);
}