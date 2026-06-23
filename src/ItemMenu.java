public class ItemMenu implements ComponenteItem {
    private String nome;
    private int quantidade;
    private double precoUnitario;

    public ItemMenu(String nome, int quantidade, double precoUnitario) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public double getCustoTotal() { return precoUnitario * quantidade; }

    public void accept(Visitor v) {
        v.visitar(this);
    }

    @Override
    public String toString() {
        return nome + " x" + quantidade + " R$" + String.format("%.2f", getCustoTotal());
    }
}
