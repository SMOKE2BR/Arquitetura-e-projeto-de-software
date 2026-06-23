import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Pedido implements Iterable<ItemMenu> {
    private List<ItemMenu> itens = new ArrayList<>();
    private EnderecoDTO endereco;
    private List<PedidoObservador> observadores = new ArrayList<>();

    public Pedido() {}

    public void adicionarItem(ItemMenu item) {
        if (item == null) return;
        itens.add(item);
        notificarObservadores();
    }

    public List<ItemMenu> getItens() { return itens; }

    public void setEndereco(EnderecoDTO endereco) { this.endereco = endereco; }
    public EnderecoDTO getEndereco() { return endereco; }

    public void registrarObservador(PedidoObservador obs) {
        if (obs != null && !observadores.contains(obs)) observadores.add(obs);
    }
    public void removerObservador(PedidoObservador obs) { observadores.remove(obs); }
    private void notificarObservadores() {
        for (PedidoObservador o : observadores) o.atualizar(this);
    }

    public PedidoMemento salvar() {
        List<ItemMenu> copia = new ArrayList<>();
        for (ItemMenu i : itens) copia.add(new ItemMenu(i.getNome(), i.getQuantidade(), i.getPrecoUnitario()));
        return new PedidoMemento(copia);
    }

    public void restaurar(PedidoMemento m) {
        if (m == null) return;
        this.itens = new ArrayList<>(m.getItens());
        notificarObservadores();
    }

    @Override
    public Iterator<ItemMenu> iterator() { return itens.iterator(); }

    @Override
    public String toString() {
        return "Pedido{itens=" + itens.size() + ", endereco=" + (endereco != null ? endereco.getEndereco() : "N/A") + "}";
    }
}
