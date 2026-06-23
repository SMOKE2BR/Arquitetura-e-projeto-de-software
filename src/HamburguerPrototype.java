public class HamburguerPrototype {
    private Hamburguer prototipo;
    public HamburguerPrototype(String nome, double preco) { this.prototipo = new Hamburguer(nome, preco); }
    public HamburguerPrototype(Hamburguer prototipo) { this.prototipo = prototipo; }
    public Hamburguer clonar() { return prototipo.clone(); }
}
