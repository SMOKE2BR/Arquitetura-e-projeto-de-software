import java.util.List;

public class PedidoMemento {
    private final List<ItemMenu> itens;
    public PedidoMemento(List<ItemMenu> itens) { this.itens = itens; }
    public List<ItemMenu> getItens() { return itens; }
}
