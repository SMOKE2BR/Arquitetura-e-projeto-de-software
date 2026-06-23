public class Hamburguer implements Cloneable {
    private String nome;
    private double preco;

    public Hamburguer(String nome, double preco) { this.nome = nome; this.preco = preco; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public Hamburguer clone() {
        try { return (Hamburguer) super.clone(); }
        catch (CloneNotSupportedException e) { return new Hamburguer(nome, preco); }
    }

    @Override
    public String toString() { return nome + " R$" + String.format("%.2f", preco); }
}
