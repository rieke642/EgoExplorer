package vs.egoexplorer.entities;

import java.io.Serializable;
import java.util.*;

/**
 * Die Klasse TestResult repräsentiert das Ergebnis eines Tests, das eine Sammlung von
 * Punkten für verschiedene Persönlichkeitstypen enthält. Diese Klasse ermöglicht es,
 * Punkte für Persönlichkeitstypen hinzuzufügen, die Ergebnisse zu sortieren und die
 * Typen mit den meisten Punkten zu ermitteln.
 */
public class TestResult implements Serializable {
    private int id;
    public int testID;
    private String testTitel;
    private Map<PersonalityType, Integer> points = new HashMap<>();
    private Map<Integer, PersonalityType> personalityTypeCache = new HashMap<>();
    public TestResult() {

    }
    public void setTestID(int testID) {
        this.testID = testID;
    }

    public int getTestID() {
        return testID;
    }
    /**
     * Fügt Punkte für einen Persönlichkeitstyp hinzu oder aktualisiert die vorhandenen Punkte.
     *
     * Wenn der Persönlichkeitstyp nicht im Cache vorhanden ist, wird er hinzugefügt.
     *
     * @param personalityType Der Persönlichkeitstyp, für den die Punkte hinzugefügt werden.
     * @param points Die Anzahl der hinzuzufügenden Punkte.
     */
    public void addGivenPoints(PersonalityType personalityType, int points) {
        PersonalityType cachedPersonalityType = personalityTypeCache.get(personalityType.getId());
        if (cachedPersonalityType == null) {
            cachedPersonalityType = personalityType;
            personalityTypeCache.put(personalityType.getId(), cachedPersonalityType);
        }
        this.points.put(cachedPersonalityType, this.points.getOrDefault(cachedPersonalityType, 0) + points);
    }
    /**
     * Gibt eine Liste der Persönlichkeitstypen zurück, die die höchste Punktzahl erreicht haben.
     *
     * @return Eine Liste von Persönlichkeitstypen mit der höchsten Punktzahl.
     */
    public List<PersonalityType> getResultTypes() {
        List<PersonalityType> resultTypes = new ArrayList<>();
        int maxPoints = 0;
        for (Map.Entry<PersonalityType, Integer> entry : points.entrySet()) {
            int currentPoints = entry.getValue();
            if (currentPoints > maxPoints) {
                // neuen Höchstwert gefunden, also Liste leeren und diesen Typ hinzufügen
                maxPoints = currentPoints;
                resultTypes.clear();
                resultTypes.add(entry.getKey());
            } else if (currentPoints == maxPoints) {
                // gleichen Höchstwert gefunden, Typ zur Liste hinzufügen
                resultTypes.add(entry.getKey());
            }
        }
        return resultTypes;
    }
    /**
     * Gibt die Punkte für die Persönlichkeitstypen sortiert nach Punktzahl absteigend zurück.
     *
     * @return Ein Map, das die Persönlichkeitstypen und ihre Punkte sortiert nach Punktzahl enthält.
     */
    public Map<PersonalityType, Integer> getSortedPoints() {
        List<Map.Entry<PersonalityType, Integer>> entryList = new ArrayList<>(points.entrySet());
        entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        Map<PersonalityType, Integer> sortedPoints = new LinkedHashMap<>();
        for (Map.Entry<PersonalityType, Integer> entry : entryList) {
            sortedPoints.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<PersonalityType, Integer> entry : sortedPoints.entrySet()) {
            System.out.println("Personality Type: " + entry.getKey().getTypeName() +
                    ", Points: " + entry.getValue());
        }
        return sortedPoints;
    }
    public String getTestTitel() {
        return testTitel;
    }
    public void setTestTitel(String testTitel) {
        this.testTitel = testTitel;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setPoints(Map<PersonalityType, Integer> points) {
        this.points = points;
    }
    public Map<PersonalityType, Integer> getPoints() {
        return points;
    }
    public int getId() {
        return id;
    }
}
