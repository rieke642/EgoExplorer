package vs.egoexplorer.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Die Klasse `Database` implementiert ein Singleton-Muster, um eine einzige Instanz einer
 * Datenbankverbindung zu verwalten. Sie stellt Methoden zum Abrufen der Datenbankverbindung
 * und zur Initialisierung der Datenbank bereit.
 */
public class Database {
    private Connection connection;
    private static Database instance = null;
    /**
     * Privater Konstruktor zur Initialisierung der Datenbankverbindung.
     *
     * @throws SQLException            wenn ein Fehler beim Aufbau der Datenbankverbindung auftritt.
     * @throws ClassNotFoundException  wenn der Datenbanktreiber nicht gefunden wird.
     */
    private Database() throws SQLException, ClassNotFoundException {
        this.initDatabase();
    }
    /**
     * Liefert die Singleton-Instanz der `Database`-Klasse.
     * Falls die Instanz noch nicht existiert, wird sie erstellt.
     *
     * @return Die einzige Instanz der `Database`-Klasse.
     */
    public static Database getInstance() {
        if (instance == null) {
            try {
                instance = new Database();
            } catch (SQLException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        return instance;
    }
    /**
     * Gibt die aktuelle Datenbankverbindung zurück.
     *
     * @return Ein `Connection`-Objekt, das die Datenbankverbindung darstellt.
     */
    public Connection getConnection() {
        return this.connection;
    }
    /**
     * Initialisiert die Datenbankverbindung, indem der PostgreSQL-Treiber geladen und
     * eine Verbindung zur Datenbank aufgebaut wird.
     *
     * @throws SQLException            wenn ein Fehler beim Aufbau der Datenbankverbindung auftritt.
     * @throws ClassNotFoundException  wenn der Datenbanktreiber nicht gefunden wird.
     */
    private void initDatabase() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        //String url = "jdbc:postgresql://localhost:5432/ee_db";
        //String user = "ee_user";
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String pw = "ee_password";
        this.connection = DriverManager.getConnection(url, user, pw);
        System.out.println("Connection successful!");
    }
}