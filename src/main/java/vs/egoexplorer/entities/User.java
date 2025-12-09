package vs.egoexplorer.entities;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Die Klasse User repräsentiert einen Benutzer des Persönlichkeitstest-Webapp.
 * Jeder Benutzer hat eine ID, einen Benutzernamen, ein Passwort und eine Liste von Testergebnissen.
 */
public class User implements Serializable {
    private int id;
    private String username;
    private String password;
    private ArrayList<TestResult> results = new ArrayList<>();
    public User() {
    }
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
