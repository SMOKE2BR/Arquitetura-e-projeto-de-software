public class PagamentoBridge {
    private ProvedorPagamento provedor;
    public PagamentoBridge() { this.provedor = new ProvedorPagamentoSimulado(); }
    public void processarPagamento(PagamentoDTO pagamento) {
        System.out.println("[PagamentoBridge] Adaptando pagamento...");
        provedor.pagar(pagamento.getValor(), pagamento.getMetodo());
    }
}

interface ProvedorPagamento {
    void pagar(double valor, String metodo);
}

class ProvedorPagamentoSimulado implements ProvedorPagamento {
    public void pagar(double valor, String metodo) {
        System.out.println("[ProvedorPagamentoSimulado] Pagamento de R$" + String.format("%.2f", valor) + " via " + metodo + " processado.");
    }
}
