public class PagamentoService {
    public void executarPagamentoComCommand(Pedido pedido) {
        double total = 0;
        for (ItemMenu i : pedido.getItens()) total += i.getCustoTotal();
        ComandoPagamento comando = new ComandoPagamento(new PagamentoDTO(total, "Cartao"));
        comando.executar();
    }
}

class ComandoPagamento {
    private PagamentoDTO pagamento;
    public ComandoPagamento(PagamentoDTO pagamento) { this.pagamento = pagamento; }
    public void executar() { System.out.println("[ComandoPagamento] Executando pagamento: " + pagamento.getValor()); }
}
