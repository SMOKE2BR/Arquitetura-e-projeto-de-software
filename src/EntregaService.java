// EntregaService.java
public class EntregaService {
    // Strategy padrão (pode ser trocada via setter)
    private EstrategiaEntrega estrategia = new EntregaNormal();

    public EntregaService() { }

    // Setter para injetar outra estratégia de entrega
    public void setEstrategiaEntrega(EstrategiaEntrega estrategia) {
        if (estrategia != null) this.estrategia = estrategia;
    }

    // Calcula e exibe o frete usando a estratégia atual
    public void calcularEExibirFrete(Pedido pedido) {
        double frete = estrategia.calcularFrete(pedido);
        System.out.println("[EntregaService] Frete calculado: R$" + String.format("%.2f", frete));
    }

    // Envia usando proxy e calcula frete antes do envio
    public void enviarComProxy(Pedido pedido) {
        calcularEExibirFrete(pedido);
        Entrega real = new EntregaReal();
        Entrega proxy = new EntregaProxy(real);
        proxy.enviar(pedido);
    }

    public void entregar(Pedido pedido) {
        System.out.println("[EntregaService] Entregando para: " + (pedido.getEndereco() != null ? pedido.getEndereco().getEndereco() : "N/A"));
    }

    public void finalizar(Pedido pedido) {
        System.out.println("[EntregaService] Pedido finalizado. Gerando rastreio...");
    }
}

interface Entrega {
    void enviar(Pedido pedido);
}

class EntregaReal implements Entrega {
    public void enviar(Pedido pedido) { System.out.println("[EntregaReal] Enviando pedido..."); }
}

class EntregaProxy implements Entrega {
    private Entrega entrega;
    public EntregaProxy(Entrega entrega) { this.entrega = entrega; }
    public void enviar(Pedido pedido) {
        System.out.println("[EntregaProxy] Log antes do envio");
        entrega.enviar(pedido);
    }
}
