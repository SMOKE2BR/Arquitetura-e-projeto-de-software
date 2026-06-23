public class PedidoEntregue implements PedidoEstado {
    private Pedido pedido;
    public PedidoEntregue(Pedido pedido) { this.pedido = pedido; }
    public void avancar() { System.out.println("[State] Entregue (fim do fluxo)"); }
    public String getNome() { return "Entregue"; }
}