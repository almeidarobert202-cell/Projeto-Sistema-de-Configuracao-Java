public interface ConfigObserver {
    void onConfigChanged(String key, String oldValue, String newValue);
}