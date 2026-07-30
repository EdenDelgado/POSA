package pe.pcs.cursopv.domain.usecase.producto;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086B\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lpe/pcs/cursopv/domain/usecase/producto/ObtenerProductoPorCodigoBarraUseCase;", "", "repository", "Lpe/pcs/cursopv/domain/repository/ProductoRepository;", "<init>", "(Lpe/pcs/cursopv/domain/repository/ProductoRepository;)V", "invoke", "Lpe/pcs/cursopv/domain/model/Producto;", "codigoBarra", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ObtenerProductoPorCodigoBarraUseCase {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.repository.ProductoRepository repository = null;
    
    @javax.inject.Inject()
    public ObtenerProductoPorCodigoBarraUseCase(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.repository.ProductoRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String codigoBarra, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super pe.pcs.cursopv.domain.model.Producto> $completion) {
        return null;
    }
}