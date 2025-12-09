package vs.egoexplorer.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Die Klasse Test repräsentiert einen Persönlichkeitstest.
 * Jeder Test hat einen Titel, einen Zeitstempel, an dem er erstelt wurde, und eine Liste von Fragen.
 */
public class Test implements Serializable {
    private int id;
    private String title;
    private long timeStamp;
    private List<Question> questions = new ArrayList<>();
    public Test(){
    }
    public Test (String title, long timeStamp) {
        this.title = title;
        this.timeStamp = timeStamp;
    }
    public Test (String title) {
        this.title = title;
    }
    public Test (int id, String title, long timeStamp) {
        this.id = id;
        this.title = title;
        this.timeStamp = timeStamp;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void addQuestion(Question question) {
        this.questions.add(question);
    }
    public String getTitle() {
        return title;
    }
    public List<Question> getQuestions() {
        return questions;
    }
    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
    public void setTitle(String title) {
        this.title = title;
    }
}
