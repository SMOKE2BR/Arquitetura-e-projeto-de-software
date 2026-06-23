public class Ingrediente {
    private final String nome;

    public Ingrediente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Ingrediente{" + nome + "}";
    }
}