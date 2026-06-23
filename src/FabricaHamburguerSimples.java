public class FabricaHamburguerSimples extends AbstractFabricaHamburguer {
    @Override
    public Hamburguer criarHamburguer(String tipo) {
        if ("Cheeseburger".equalsIgnoreCase(tipo)) return new Hamburguer("Cheeseburger", 12.0);
        if ("Batata Frita".equalsIgnoreCase(tipo)) return new Hamburguer("Batata Frita", 6.0);
        return new Hamburguer("Hamburguer Simples", 8.0);
    }
}
