package pe.pcs.cursopv.domain.usecase.usuario;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086B\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lpe/pcs/cursopv/domain/usecase/usuario/ObtenerUsuarioUseCase;", "", "usuarioRepository", "Lpe/pcs/cursopv/domain/repository/UsuarioRepository;", "<init>", "(Lpe/pcs/cursopv/domain/repository/UsuarioRepository;)V", "invoke", "Lpe/pcs/cursopv/domain/model/Usuario;", "email", "", "clave", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ObtenerUsuarioUseCase {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.repository.UsuarioRepository usuarioRepository = null;
    
    @javax.inject.Inject()
    public ObtenerUsuarioUseCase(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.repository.UsuarioRepository usuarioRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String clave, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Usuario> $completion) {
        return null;
    }
}