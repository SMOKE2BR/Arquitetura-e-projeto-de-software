public class PedidoPendente implements PedidoEstado {
    private Pedido pedido;
    public PedidoPendente(Pedido pedido) { this.pedido = pedido; }
    public void avancar() {
        System.out.println("[State] Pendente -> EmPreparo");
        pedido.setEstado(new PedidoEmPreparo(pedido));
    }
    public String getNome() { return "Pendente"; }
}