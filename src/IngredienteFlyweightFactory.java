import java.util.Map;
import java.util.HashMap;

public class IngredienteFlyweightFactory {
    private static final Map<String, Ingrediente> pool = new HashMap<>();
    public static Ingrediente getIngrediente(String nome) {
        if (nome == null) return null;
        String chave = nome.trim().toLowerCase();
        if (!pool.containsKey(chave)) pool.put(chave, new Ingrediente(nome));
        return pool.get(chave);
    }
    public static int tamanhoPool() { return pool.size(); }
}
