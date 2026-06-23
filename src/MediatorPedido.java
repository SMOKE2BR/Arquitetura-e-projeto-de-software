public class MediatorPedido {
    private PedidoService pedidoService;
    private PagamentoService pagamentoService;
    private EntregaService entregaService;

    public MediatorPedido(PedidoService pedidoService, PagamentoService pagamentoService, EntregaService entregaService) {
        this.pedidoService = pedidoService;
        this.pagamentoService = pagamentoService;
        this.entregaService = entregaService;
    }

    public void pagamentoConcluido(Pedido pedido) {
        System.out.println("[MediatorPedido] Pagamento concluído. Solicitando entrega...");
        entregaService.enviarComProxy(pedido);
    }

    public void pedidoPronto(Pedido pedido) {
        System.out.println("[MediatorPedido] Pedido pronto. Solicitando pagamento...");
        pagamentoService.executarPagamentoComCommand(pedido);
    }
}
