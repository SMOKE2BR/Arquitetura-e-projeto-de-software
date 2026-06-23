public class VisitaCusto {
    public double visitar(Pedido pedido) {
        double total = 0;
        for (ItemMenu i : pedido.getItens()) total += i.getCustoTotal();
        System.out.println("[VisitaCusto] Total calculado: R$" + total);
        return total;
    }
}