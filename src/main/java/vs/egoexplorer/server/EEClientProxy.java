package vs.egoexplorer.server;

import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.entities.TestResult;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

/**
 * Die Klasse EEClientProxy dient als Client-Seite Proxy für die Kommunikation mit dem Server.
 * Sie implementiert das Interface EEClientProxy_ und ermöglicht es dem Client,
 * Methoden des Remote-Servers aufzurufen.
 */
public class EEClientProxy implements EEClientProxy_, Serializable {
    private static final long serialVersionUID = 1L;
    private static EEServer_ serverStub;
    /**
     * Konstruktor für EEClientProxy.
     * Initialisiert den Stub für den Remote-Server und stellt die Verbindung her.
     */
    public EEClientProxy() {
        String refURL = "rmi://localhost:1098/EEServer";
        try {
            serverStub = (EEServer_) Naming.lookup(refURL);
            System.out.println("EE Stub: " + serverStub);
        } catch (RemoteException e) {
            System.err.println("RemoteException bei Zugriff auf '" + refURL +
                    "'.\nLaufen Server und Register?");
        } catch (NotBoundException e) {
            System.err.println("RemoteException bei Zugriff auf '" + refURL +
                    "'.\nRemoteobjekt nicht gefunden... Starte den Server!");
        } catch (MalformedURLException e) {
            System.err.println("MalformedURLException: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Überprüft, ob ein Benutzer mit dem angegebenen Benutzernamen existiert.
     *
     * @param username Der Benutzername des zu überprüfenden Benutzers.
     * @return true, wenn der Benutzer existiert, andernfalls false.
     */
    @Override
    public boolean userExists(String username) {
        try {
            return serverStub.userExists(username);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Überprüft, ob das angegebene Passwort für den angegebenen Benutzernamen korrekt ist.
     *
     * @param username Der Benutzername des Benutzers.
     * @param password Das zu überprüfende Passwort.
     * @return true, wenn das Passwort korrekt ist, andernfalls false.
     */
    @Override
    public boolean checkPassword(String username, String password) {
        try {
            return serverStub.checkPassword(username, password);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Erstellt einen neuen Benutzer mit dem angegebenen Benutzernamen und Passwort.
     *
     * @param username Der Benutzername des neuen Benutzers.
     * @param password Das Passwort des neuen Benutzers.
     */
    @Override
    public void createUser(String username, String password) {
        try {
            serverStub.createUser(username, password);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
        }
    }
    /**
     * Ruft eine Liste der offenen Tests für den angegebenen Benutzer ab.
     *
     * @param user Der Benutzer, für den die offenen Tests abgerufen werden sollen.
     * @return Eine Liste der offenen Tests für den Benutzer oder null bei Fehlern.
     */
    @Override
    public List<Test> getOpenTests(String user) {
        try {
            return serverStub.getOpenTests(user);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    /**
     * Ruft die Testergebnisse für den angegebenen Benutzer ab.
     *
     * @param username Der Benutzername des Benutzers, dessen Testergebnisse abgerufen werden sollen.
     * @return Eine Liste der Testergebnisse für den Benutzer oder null bei Fehlern.
     */
    @Override
    public List<TestResult> getTestResultsForUser(String username) {
        try {
            return serverStub.getTestResultsForUser(username);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    /**
     * Schickt Anfrage zum Speichern des Tests in der Datenbank an den Server.
     *
     * @param test Der Test, der gespeichert werden soll.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public void saveTest(Test test) throws RemoteException {
        try {
            serverStub.saveTest(test);
        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
        }
    }
    /**
     * Schickt Anfrage zum Speichern des TestResulty in der Datenbank an den Server.
     *
     * @param result   Das Testergebnis, das gespeichert werden soll.
     * @param username Der Benutzername des Benutzers, dem das Ergebnis zugeordnet ist.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException    Wenn ein Fehler bei der Datenbankkommunikation auftritt.
     */
    @Override
    public void saveResult(TestResult result, String username) throws RemoteException, SQLException {
        serverStub.saveResult(result, username);
    }
    /**
     * Ruft eine Liste der Tests ab, die seit dem angegebenen Zeitstempel erstellt wurden.
     *
     * @param timeStamp Der Zeitstempel, ab dem die Tests abgerufen werden sollen.
     * @return Eine Liste der Tests, die seit dem angegebenen Zeitstempel erstellt wurden.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException    Wenn ein Fehler bei der Datenbankkommunikation auftritt.
     */
    @Override
    public List<Test> getTestsSince(long timeStamp) throws RemoteException, SQLException {
        return serverStub.getTestsSince(timeStamp);
    }
    /**
     * Speichert einen Persönlichkeitstyp auf dem Server.
     *
     * @param type Der Persönlichkeitstyp, der gespeichert werden soll.
     * @return Der gespeicherte Persönlichkeitstyp.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     * @throws SQLException    Wenn ein Fehler bei der Datenbankkommunikation auftritt.
     */
    @Override
    public PersonalityType savePersonalityType(PersonalityType type) throws RemoteException, SQLException {
        return serverStub.savePersonalityType(type);
    }
    /**
     * Meldet einen Benutzer beim Server an.
     *
     * @param username Der Benutzername des Benutzers, der sich anmelden möchte.
     * @return true, wenn die Anmeldung erfolgreich war, also er noch nicht eingeloggt war, andernfalls false.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public boolean login(String username) throws RemoteException {
        return serverStub.login(username);
    }
    /**
     * Meldet einen Benutzer vom Server ab.
     *
     * @param username Der Benutzername des Benutzers, der sich abmelden möchte.
     * @throws RemoteException Wenn ein Fehler bei der Remote-Kommunikation auftritt.
     */
    @Override
    public void logout(String username) throws RemoteException {
        serverStub.logout(username);
    }

}
