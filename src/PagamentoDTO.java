public class PagamentoDTO {
    private double valor;
    private String metodo;
    public PagamentoDTO() {}
    public PagamentoDTO(double valor, String metodo) { this.valor = valor; this.metodo = metodo; }
    public double getValor() { return valor; }
    public String getMetodo() { return metodo; }
    public void setValor(double valor) { this.valor = valor; }
    public void setMetodo(String metodo) { this.metodo = metodo; }
}
