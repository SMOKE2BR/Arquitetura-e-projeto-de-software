public abstract class ValidadorPedido {
    protected ValidadorPedido proximo;

    public void setProximo(ValidadorPedido proximo) {
        this.proximo = proximo;
    }

    public void validar(Pedido pedido) {
        if (executarValidacao(pedido) && proximo != null) {
            proximo.validar(pedido);
        }
    }

    protected abstract boolean executarValidacao(Pedido pedido);
}