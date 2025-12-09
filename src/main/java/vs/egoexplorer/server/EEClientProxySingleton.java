package vs.egoexplorer.server;

/**
 * Die Klasse implementiert das Singleton-Muster für
 * die EEClientProxy Instanz. Dieses Muster stellt sicher, dass nur eine einzige
 * Instanz der EEClientProxy Klasse existiert und bietet eine globale Zugriffsmöglichkeit
 * auf diese Instanz.
 */
public class EEClientProxySingleton {
    private static EEClientProxy instance;
    private EEClientProxySingleton() {}
    /**
     * Gibt die einzige Instanz der EEClientProxy Klasse zurück.
     * Wenn die Instanz noch nicht erstellt wurde, wird sie erstellt.
     * Diese Methode ist synchronisiert, um Threadsicherheit bei der Instanziierung zu gewährleisten.
     *
     * @return Die einzige Instanz von EEClientProxy.
     */
    public static synchronized EEClientProxy getInstance() {
        if (instance == null) {
            instance = new EEClientProxy();
        }
        return instance;
    }
}
