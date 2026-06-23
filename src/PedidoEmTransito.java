public class PedidoEmTransito implements PedidoEstado {
    private Pedido pedido;
    public PedidoEmTransito(Pedido pedido) { this.pedido = pedido; }
    public void avancar() {
        System.out.println("[State] EmTransito -> Entregue");
        pedido.setEstado(new PedidoEntregue(pedido));
    }
    public String getNome() { return "EmTransito"; }
}