public class ExpressaoEtiqueta implements Expressao {
    @Override
    public void interpretar(String contexto, Pedido pedido) {
        if ("ENTREGAR_COM_CUIDADO".equalsIgnoreCase(contexto)) {
            System.out.println("[ExpressaoEtiqueta] Aplicar etiqueta: CUIDADO");
        }
    }
}
