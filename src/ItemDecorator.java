public abstract class ItemDecorator extends ItemMenu {
    protected ItemMenu componente;

    public ItemDecorator(ItemMenu componente) {
        super(componente.getNome(), componente.getQuantidade(), componente.getPrecoUnitario());
        this.componente = componente;
    }

    @Override
    public double getCustoTotal() {
        return componente.getCustoTotal();
    }

    @Override
    public String toString() {
        return componente.toString();
    }
}