public class HamburgueriaFacade {
    public void realizarPedido(PedidoDTO pedidoDTO) {
        System.out.println("[Facade] Iniciando realização de pedido...");

        PedidoService pedidoService = new PedidoService();
        PagamentoService pagamentoService = new PagamentoService();
        EntregaService entregaService = new EntregaService();
        CardapioService cardapioService = new CardapioService();

        MediatorPedido mediator = new MediatorPedido(pedidoService, pagamentoService, entregaService);


        PedidoBuilder builder = new PedidoBuilder();
        Pedido pedido = builder.comEndereco(pedidoDTO.getEndereco()).comItensDTO(pedidoDTO.getItens()).construir();

        cardapioService.aplicarDecorators(pedido);

        pedido.registrarObservador(new ObservadorCozinha());
        pedido.registrarObservador(new ObservadorEntrega());

        pedidoService.coordenarComunicacao(pedido);
        pedidoService.prepararPedidoTemplate(pedido);

        pagamentoService.executarPagamentoComCommand(pedido);
        mediator.pagamentoConcluido(pedido);

        entregaService.enviarComProxy(pedido);
        pedidoService.executarChain(pedido);

        pedidoService.interpretarInstrucoes(pedido, "ENTREGAR_COM_CUIDADO");

        pedidoService.salvarEstado(pedido);
        entregaService.entregar(pedido);
        entregaService.finalizar(pedido);

        System.out.println("[Facade] Pedido processado com sucesso.");
    }
}
