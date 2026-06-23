import java.util.ArrayList;
import java.util.List;
public class GrupoItem implements ComponenteItem {
    private String nome;
    private List<ComponenteItem> filhos = new ArrayList<>();
    public GrupoItem(String nome) { this.nome = nome; }
    public void adicionar(ComponenteItem c) { filhos.add(c); }
    public double getCustoTotal() {
        return filhos.stream().mapToDouble(ComponenteItem::getCustoTotal).sum();
    }
    public String getNome() { return nome; }

    @Override
    public void accept(Visitor v) {

    }
}