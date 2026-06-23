import java.util.Properties;

public class ConfigManager {
    private static ConfigManager instancia;
    private Properties props = new Properties();

    private ConfigManager() {
        props.setProperty("provedorPagamento", "Simulado");
    }

    public static synchronized ConfigManager getInstancia() {
        if (instancia == null) instancia = new ConfigManager();
        return instancia;
    }

    public String get(String chave) {
        return props.getProperty(chave);
    }
}