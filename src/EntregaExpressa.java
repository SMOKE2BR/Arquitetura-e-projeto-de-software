public class EntregaExpressa implements EstrategiaEntrega {
    @Override
    public double calcularFrete(Pedido pedido) {
        return 12.0;
    }
}