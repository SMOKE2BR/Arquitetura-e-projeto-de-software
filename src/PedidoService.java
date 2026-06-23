public class PedidoService {

    public void executarChain(Pedido pedido) {
        System.out.println("[PedidoService] Montando cadeia de validações...");
        ValidadorPedido v1 = new ValidadorItens();
        ValidadorPedido v2 = new ValidadorEndereco();
        v1.setProximo(v2);

        v1.validar(pedido);
        System.out.println("[PedidoService] Validações concluídas.");
    }

    public void interpretarInstrucoes(Pedido pedido, String instrucoes) {
        System.out.println("[PedidoService] Interpretando instruções: " + instrucoes);
        Expressao expr = new ExpressaoEtiqueta();
        expr.interpretar(instrucoes, pedido);

    }

}
