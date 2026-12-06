// Observer concreto: reage às alterações de configuração.
public class ConsoleLogger implements ConfigObserver {
    @Override
    public void onConfigChanged(String key, String oldValue, String newValue) {
        System.out.println(
            "[AVISO] Configuração '" + key + "' alterada de '" +
            oldValue + "' para '" + newValue + "'."
        );
    }
}