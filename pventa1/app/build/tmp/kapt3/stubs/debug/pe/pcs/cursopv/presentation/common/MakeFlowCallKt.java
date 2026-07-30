package pe.pcs.cursopv.presentation.common;

@kotlin.Metadata(mv = {2, 1, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"makeFlowCall", "Lkotlinx/coroutines/flow/Flow;", "Lpe/pcs/cursopv/presentation/common/UiState;", "T", "call", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MakeFlowCallKt {
    
    /**
     * Función suspendida que transforma un flujo (`Flow`) de datos en un flujo de estados de interfaz de usuario (`UiState`).
     *
     * Esta función toma una función lambda `call` que retorna un `Flow` de tipo `T`. El flujo resultante de `call` es
     * transformado en un flujo de estados de la interfaz de usuario (`UiState<T>`). El estado puede ser de éxito o error.
     *
     * - `Success`: Representa un estado exitoso que contiene los datos del flujo.
     * - `Error`: Representa un estado de error que contiene el mensaje de error en caso de que ocurra una excepción.
     *
     * @param call Una función lambda que retorna un `Flow<T>`, donde `T` es el tipo de los datos.
     * @return Un `Flow<UiState<T>>` que emite `UiState.Success` con los datos del flujo en caso de éxito o `UiState.Error`
     * con el mensaje de error en caso de excepción.
     *
     * @author Jack Chavez Saravia.
     */
    @org.jetbrains.annotations.Nullable()
    public static final <T extends java.lang.Object>java.lang.Object makeFlowCall(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<? extends kotlinx.coroutines.flow.Flow<? extends T>> call, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends pe.pcs.cursopv.presentation.common.UiState<? extends T>>> $completion) {
        return null;
    }
}