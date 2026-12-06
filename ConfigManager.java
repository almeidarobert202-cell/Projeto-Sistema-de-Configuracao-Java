import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Singleton: existe uma única instância do gerenciador.
public final class ConfigManager {
    private static ConfigManager instance;

    private final Map<String, String> settings;
    private final List<ConfigObserver> observers;

    private ConfigManager() {
        settings = new HashMap<>();
        observers = new ArrayList<>();
    }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public void addObserver(ConfigObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(ConfigObserver observer) {
        observers.remove(observer);
    }

    public void set(String key, String value) {
        String oldValue = settings.put(key, value);
        if (oldValue == null || !oldValue.equals(value)) {
            notifyObservers(key, oldValue, value);
        }
    }

    public String get(String key) {
        return settings.get(key);
    }

    private void notifyObservers(String key, String oldValue, String newValue) {
        for (ConfigObserver observer : new ArrayList<>(observers)) {
            observer.onConfigChanged(key, oldValue, newValue);
        }
    }
}