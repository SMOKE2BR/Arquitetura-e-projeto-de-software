public class EntregaNormal implements EstrategiaEntrega {
    @Override
    public double calcularFrete(Pedido pedido) {
        return 5.0;
    }
}