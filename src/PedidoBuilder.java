import java.util.List;

public class PedidoBuilder {
    private Pedido pedido = new Pedido();

    public PedidoBuilder comEndereco(EnderecoDTO endereco) {
        pedido.setEndereco(endereco);
        return this;
    }

    public PedidoBuilder comItensDTO(List<ItemMenuDTO> itensDTO) {
        if (itensDTO == null) return this;
        for (ItemMenuDTO dto : itensDTO) {
            ItemMenu item = new ItemMenu(dto.getNome(), dto.getQuantidade(), dto.getPrecoUnitario());
            pedido.adicionarItem(item);
        }
        return this;
    }

    public Pedido construir() { return pedido; }
}
