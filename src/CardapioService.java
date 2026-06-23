public void aplicarDecorators(Pedido pedido) {
    System.out.println("[CardapioService] Aplicando decoradores (se aplicável)...");
    if (pedido == null || pedido.getItens().isEmpty()) return;

    ItemMenu original = pedido.getItens().get(0);
    ItemMenu decorado = new AdicionalQueijo(original);
    pedido.getItens().set(0, decorado);

    System.out.println("[CardapioService] Aplicado AdicionalQueijo ao primeiro item: " + decorado);
}

void main() {
}