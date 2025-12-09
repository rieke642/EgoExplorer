package vs.egoexplorer.server;

import vs.egoexplorer.database.Repository;
import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.entities.TestResult;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.*;

/**
 * Die EEServer Klasse implementiert das Server-seitige Interface EEServer_.
 * Sie verwaltet die Kommunikation mit dem Client und führt die Geschäftslogik aus,
 * indem sie auf ein Repository zugreift, um Benutzerdaten und Testergebnisse zu speichern
 * und abzurufen.
 */
public class EEServer implements EEServer_ {
    private static final int PORT = 1098;
    private ArrayList<String> loggedInUsers;
    private Repository repository;
    /**
     * Konstruktor der EEServer Klasse. Initialisiert das Repository und
     * die Liste der angemeldeten Benutzer.
     *
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    protected EEServer() throws RemoteException {
        super();
        this.repository = Repository.getInstance();
        loggedInUsers = new ArrayList<>();
        System.out.println("EEServer erstellt...");
    }
    /**
     * Der Einstiegspunkt der Anwendung. Erstellt und registriert den EEServer
     * und bindet ihn an den RMI-Registry-Dienst.
     *
     * @param args Die Befehlszeilenargumente.
     */
    public static void main(String[] args) {
        Registry registry = null;
        try {
            registry = LocateRegistry.createRegistry(PORT);
        } catch (RemoteException rex) {
            System.err.println("RemoteException aufgetreten: " + rex);
        }
        if (registry == null) {
            System.err.println("Register nicht gefunden...");
            System.exit(0);
        }
        try {
            EEServer server = new EEServer();
            EEServer_ stub = (EEServer_) UnicastRemoteObject.exportObject(server, PORT);
            registry.rebind("EEServer", stub);
            System.out.println("EEServer registriert als 'EEServer' auf Port " + PORT + "...");
        } catch (java.rmi.ConnectException cex) {
            System.err.println("ConnectException bei Zugriff auf Register (Port = " + PORT + ")");
            System.err.println("Verlassen... Entferne vom Port ('rmiregistry " + PORT + "') und starte neu!");
            System.exit(0);
        } catch (java.rmi.ServerException rex) {
            System.err.println("ServerException während Serverregistrierung (Port = " + PORT + ")");
            System.err.println("Register benötigt Zugriff auf Verzeichnis mit Interfaces. Verlassen... ");
            System.exit(0);
        } catch (Exception ex) {
            System.err.println("Ausnahme während Registrierung (Port = " + PORT + "). Verlassen...");
            ex.printStackTrace();
            System.exit(0);
        }
        System.out.println("EEServer hört auf Anfragen...");
    }
    /**
     * Überprüft, ob ein Benutzer mit dem angegebenen Benutzernamen existiert.
     *
     * @param username Der Benutzername, der überprüft werden soll.
     * @return true, wenn der Benutzer existiert, andernfalls false.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public boolean userExists(String username) throws RemoteException {
        return repository.userExists(username);
    }
    /**
     * Überprüft, ob das angegebene Passwort für den angegebenen Benutzernamen korrekt ist.
     *
     * @param username Der Benutzername des Benutzers.
     * @param password Das zu überprüfende Passwort.
     * @return true, wenn das Passwort korrekt ist, andernfalls false.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public boolean checkPassword(String username, String password) throws RemoteException {
        return repository.checkPassword(username,password);
    }
    /**
     * Erstellt einen neuen Benutzer mit dem angegebenen Benutzernamen und Passwort
     * und fügt den Benutzer zur Liste der angemeldeten Benutzer hinzu.
     *
     * @param username Der Benutzername des neuen Benutzers.
     * @param password Das Passwort des neuen Benutzers.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public void createUser(String username, String password) throws RemoteException {
        repository.createUser(username,password);
        loggedInUsers.add(username);
    }
    /**
     * Meldet einen Benutzer an. Wenn der Benutzer bereits angemeldet ist, wird false
     * zurückgegeben. Andernfalls wird der Benutzer angemeldet und true zurückgegeben.
     *
     * @param username Der Benutzername des Benutzers.
     * @return true, wenn der Benutzer erfolgreich angemeldet wurde, andernfalls false.
     */
    @Override
    public boolean login(String username) {
        if (loggedInUsers.contains(username)) {
            return false;
        }
        loggedInUsers.add(username);
        return true;
    }
    /**
     * Meldet einen Benutzer ab. Wenn der Benutzer in der Liste der angemeldeten Benutzer enthalten ist,
     * wird er entfernt.
     *
     * @param username Der Benutzername des abzumeldenden Benutzers.
     */
    @Override
    public void logout(String username) {
        if (loggedInUsers.contains(username)) {
            loggedInUsers.remove(username);
        }
    }
    /**
     * Gibt eine Liste von Tests zurück, die der angegebene Benutzer noch nicht durchgeführt hat.
     *
     * @param user Der Benutzername des Benutzers.
     * @return Eine Liste von Test-Objekten, die der Benutzer noch nicht durchgeführt hat.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public List<Test> getOpenTests(String user) throws RemoteException {
        return repository.getTestsNotTakenByUser(user);
    }
    /**
     * Gibt die Testergebnisse für den angegebenen Benutzer zurück.
     *
     * @param username Der Benutzername des Benutzers.
     * @return Eine Liste von TestResult-Objekten für den Benutzer.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException Wenn ein Fehler bei der Datenbankabfrage auftritt.
     */
    @Override
    public List<TestResult> getTestResultsForUser(String username) throws RemoteException, SQLException {
        return repository.getTestResultsForUser(username);
    }
    /**
     * Speichert einen Test im Repository.
     *
     * @param test Das Test-Objekt, das gespeichert werden soll.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public void saveTest(Test test) throws RemoteException {
        repository.saveTest(test);
    }
    /**
     * Speichert ein TestResult im Repository für den angegebenen Benutzer.
     *
     * @param result Das TestResult-Objekt, das gespeichert werden soll.
     * @param username Der Benutzername des Benutzers.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException Wenn ein Fehler bei der Datenbankabfrage auftritt.
     */
    @Override
    public void saveResult(TestResult result, String username) throws RemoteException, SQLException {
        repository.saveTestResult(result, username);
    }
    /**
     * Gibt eine Liste von Tests zurück, die seit dem angegebenen Zeitstempel erstellt wurden.
     *
     * @param timeStamp Der Zeitstempel, ab dem Tests abgerufen werden sollen.
     * @return Eine Liste von Test-Objekten, die seit dem angegebenen Zeitstempel erstellt wurden.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public List<Test> getTestsSince(long timeStamp) throws RemoteException {
        return repository.getTestsSince(timeStamp);
    }
    /**
     * Speichert einen PersonalityType im Repository und gibt das gespeicherte Objekt zurück.
     *
     * @param type Das PersonalityType-Objekt, das gespeichert werden soll.
     * @return Das gespeicherte PersonalityType-Objekt.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException Wenn ein Fehler bei der Datenbankabfrage auftritt.
     */
    @Override
    public PersonalityType savePersonalityType(PersonalityType type) throws RemoteException {
        return repository.savePersonalityType(type);
    }
}

