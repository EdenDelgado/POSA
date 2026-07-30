package pe.pcs.cursopv.domain.usecase.ticket;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lpe/pcs/cursopv/domain/usecase/ticket/ImprimeTicketUseCase;", "", "ticketRepository", "Lpe/pcs/cursopv/domain/repository/TicketRepository;", "<init>", "(Lpe/pcs/cursopv/domain/repository/TicketRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lpe/pcs/cursopv/domain/model/ImprimeTicket;", "desde", "", "hasta", "app_debug"})
public final class ImprimeTicketUseCase {
    @org.jetbrains.annotations.NotNull()
    private final pe.pcs.cursopv.domain.repository.TicketRepository ticketRepository = null;
    
    @javax.inject.Inject()
    public ImprimeTicketUseCase(@org.jetbrains.annotations.NotNull()
    pe.pcs.cursopv.domain.repository.TicketRepository ticketRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<pe.pcs.cursopv.domain.model.ImprimeTicket>> invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String desde, @org.jetbrains.annotations.NotNull()
    java.lang.String hasta) {
        return null;
    }
}