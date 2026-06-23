public class PedidoEmPreparo implements PedidoEstado {
    private Pedido pedido;
    public PedidoEmPreparo(Pedido pedido) { this.pedido = pedido; }
    public void avancar() {
        System.out.println("[State] EmPreparo -> ProntoParaEntrega");
        pedido.setEstado(new PedidoProntoParaEntrega(pedido));
    }
    public String getNome() { return "EmPreparo"; }
}