public class ValidadorEndereco extends ValidadorPedido {
    @Override
    protected boolean executarValidacao(Pedido pedido) {
        boolean ok = pedido.getEndereco() != null && pedido.getEndereco().getEndereco() != null && !pedido.getEndereco().getEndereco().isEmpty();
        if (!ok) System.out.println("[ValidadorEndereco] Falha: endereço inválido.");
        return ok;
    }
}