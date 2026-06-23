public class ValidadorItens extends ValidadorPedido {
    @Override
    protected boolean executarValidacao(Pedido pedido) {
        boolean ok = !pedido.getItens().isEmpty();
        if (!ok) System.out.println("[ValidadorItens] Falha: pedido sem itens.");
        return ok;
    }
}