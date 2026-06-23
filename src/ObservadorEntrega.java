public class ObservadorEntrega implements PedidoObservador {
    @Override
    public void atualizar(Pedido pedido) {
        System.out.println("[ObservadorEntrega] Pedido atualizado: " + pedido);
    }
}
