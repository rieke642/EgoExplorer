package vs.egoexplorer.entities;

import java.io.Serializable;

/**
 * Die Klasse PersonalityType repräsentiert einen Persönlichkeitstyp in einem Persönlichkeitstest.
 * Jeder Persönlichkeitstyp hat einen Namen, eine Beschreibung und eine eindeutige ID.
 */
public class PersonalityType implements Serializable {
    private int id;
    private String typeName;
    private String description;
    public PersonalityType(String typeName) {
        this.typeName = typeName;
    }
    public PersonalityType(int id, String typeName) {
        this.id = id;
        this.typeName = typeName;
    }
    public PersonalityType() {}
    public String getTypeName() {
        return typeName;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
