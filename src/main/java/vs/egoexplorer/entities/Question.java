package vs.egoexplorer.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Die Klasse Question repräsentiert eine Frage in einem Persönlichkeitstest.
 * Jede Frage hat einen Text, eine eindeutige ID und eine Liste von möglichen Antworten.
 */
public class Question implements Serializable {
    private int id;
    private String text;
    private List<Answer> answers = new ArrayList<>();
    public Question(int id, String text) {
        this.id = id;
        this.text = text;
    }
    public Question(String text) {
        this.text = text;
    }
    public Question() {
    }
    public void addAnswer(Answer answer) {
        if (answers == null) {
            answers = new ArrayList<>();
        }
        answers.add(answers.size(), answer);
    }
    public int getId() {
        return this.id;
    }
    public List<Answer> getAnswers() {
        return answers;
    }
    public String getText() {
        return text;
    }
    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
    public void setText(String text) {
        this.text = text;
    }
    /**
     * Sucht eine Antwort anhand ihrer ID.
     *
     * @param answerId Die ID der gesuchten Antwort.
     * @return Die Antwort mit der angegebenen ID oder null, wenn keine Antwort gefunden wurde.
     */
    public Answer getAnswerById(int answerId) {
        for (Answer answer : answers) {
            if (answer.getId() == answerId) {
                return answer;
            }
        }
        return null;
    }
    public void setId(int id) {
        this.id = id;
    }
}
