public class Main {
    public static void main(String[] args) {
        System.out.println("=== Iniciando Hamburgueria (Fluxo obrigatório) ===");

        PedidoDTO pedidoDTO = new PedidoDTO();
        pedidoDTO.adicionarItem("Cheeseburger", 1);
        pedidoDTO.adicionarItem("Batata Frita", 1);
        pedidoDTO.setEndereco(new EnderecoDTO("Rua das Laranjeiras, 100"));

        HamburgueriaFacade facade = new HamburgueriaFacade();
        facade.realizarPedido(pedidoDTO);

        System.out.println("=== Fluxo concluído ===");
    }
}
