public interface ComponenteItem {
    double getCustoTotal();
    String getNome();
    void accept(Visitor v);
}
