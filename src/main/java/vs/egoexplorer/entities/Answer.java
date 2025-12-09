package vs.egoexplorer.entities;

import java.io.Serializable;
import java.util.Map;
import java.util.HashMap;

/**
 * Die Klasse Answer repräsentiert eine Antwort, die in einem Persönlichkeitstest verwendet wird.
 * Jede Antwort hat einen Text, eine eindeutige ID und eine Zuordnung von Persönlichkeitstypen
 * zu Punktwerten.
 */
public class Answer implements Serializable {
    private int id;
    private String text;
    private Map<PersonalityType, Integer> points = new HashMap<>();
    public Answer() {
    }
    public Answer(int id, String text) {
        this.id = id;
        this.text = text;
    }
    public Answer(String text) {
        this.text = text;
    }
    /**
     * Fügt einer Antwort Punktwerte für einen bestimmten Persönlichkeitstyp hinzu.
     *
     * @param personalityType Der Persönlichkeitstyp, dem die Punkte zugeordnet werden.
     * @param points          Die Punktzahl, die dem Persönlichkeitstyp zugewiesen wird.
     */
    public void addPoints(PersonalityType personalityType, int points) {
        this.points.put(personalityType, points);
    }
    public int getId() {
        return id;
    }
    public String getText() {
        return text;
    }
    /**
     * Gibt die Zuordnung von Persönlichkeitstypen zu Punktwerten zurück.
     *
     * @return Eine Map, die Persönlichkeitstypen den zugehörigen Punkten zuordnet.
     */
    public Map<PersonalityType, Integer> getPoints() {
        return points;
    }
    public void setAnswerId(int id) {
        this.id = id;
    }
    public void setPoints(Map<PersonalityType, Integer> points) {
        this.points = points;
    }
    public void setText(String text) {
        this.text = text;
    }
}
