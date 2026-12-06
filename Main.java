public class Main {
    public static void main(String[] args) {
        ConfigManager config = ConfigManager.getInstance();

        // Registra um observador para acompanhar mudanças.
        ConsoleLogger logger = new ConsoleLogger();
        config.addObserver(logger);

        config.set("idioma", "pt-BR");
        config.set("tema", "escuro");
        config.set("idioma", "en-US");

        System.out.println("Tema atual: " + config.get("tema"));

        config.removeObserver(logger);
    }
}