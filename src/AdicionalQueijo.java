public class AdicionalQueijo extends ItemDecorator {
    private double precoAdicional = 2.0;

    public AdicionalQueijo(ItemMenu componente) {
        super(componente);
    }

    @Override
    public double getCustoTotal() {
        return componente.getCustoTotal() + precoAdicional * componente.getQuantidade();
    }

    @Override
    public String toString() {
        return componente.toString() + " + Queijo (R$" + String.format("%.2f", precoAdicional) + ")";
    }
}