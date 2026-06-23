public class ObservadorCozinha implements PedidoObservador {
    @Override
    public void atualizar(Pedido pedido) {
        System.out.println("[ObservadorCozinha] Pedido atualizado: " + pedido);
    }
}
