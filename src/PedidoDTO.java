import java.util.ArrayList;
import java.util.List;

public class PedidoDTO {
    private List<ItemMenuDTO> itens = new ArrayList<>();
    private EnderecoDTO endereco;

    public PedidoDTO() {}

    public void adicionarItem(String nome, int quantidade) {
        itens.add(new ItemMenuDTO(nome, quantidade, 10.0));
    }

    public void adicionarItem(ItemMenuDTO item) {
        if (item != null) itens.add(item);
    }

    public List<ItemMenuDTO> getItens() { return itens; }
    public EnderecoDTO getEndereco() { return endereco; }
    public void setEndereco(EnderecoDTO endereco) { this.endereco = endereco; }

    public double calcularTotal() {
        double total = 0;
        for (ItemMenuDTO i : itens) total += i.getCustoTotal();
        return total;
    }

    @Override
    public String toString() {
        return "PedidoDTO{itens=" + itens.size() + ", total=R$" + String.format("%.2f", calcularTotal()) + "}";
    }
}
