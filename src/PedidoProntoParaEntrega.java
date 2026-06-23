public class PedidoProntoParaEntrega implements PedidoEstado {
    private Pedido pedido;
    public PedidoProntoParaEntrega(Pedido pedido) { this.pedido = pedido; }
    public void avancar() {
        System.out.println("[State] ProntoParaEntrega -> EmTransito");
        pedido.setEstado(new PedidoEmTransito(pedido));
    }
    public String getNome() { return "ProntoParaEntrega"; }
}