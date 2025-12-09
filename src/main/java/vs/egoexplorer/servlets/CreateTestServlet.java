package vs.egoexplorer.servlets;

import vs.egoexplorer.entities.Answer;
import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Question;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.server.EEClientProxy;
import vs.egoexplorer.server.EEClientProxySingleton;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Ein Servlet, das für die Erstellung von Tests
 * und von Persönlichkeitstypen verantwortlich ist.
 * Es verarbeitet HTTP-Anfragen, um Tests zu erstellen und Persönlichkeitstypen hinzuzufügen.
 */
@WebServlet("/createTest")
public class CreateTestServlet extends HttpServlet {
    private EEClientProxy eeClient;
    /**
     * Initialisiert das Servlet und holt eine Instanz des EEClientProxy.
     *
     * @throws ServletException Wenn eine Ausnahme beim Initialisieren des Servlets auftritt.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        eeClient = EEClientProxySingleton.getInstance();
        System.out.println("CreateTestServlet initialisiert...");
    }
    /**
     * Verarbeitet POST-Anfragen, um Testdaten zu verarbeiten und zu speichern.
     *
     * @param request  Die HTTP-Anfrage, die die Testdaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            handleRequest(request, response);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * Verarbeitet GET-Anfragen, um Testdaten zu verarbeiten und anzuzeigen.
     *
     * @param request  Die HTTP-Anfrage, die die Testdaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            handleRequest(request, response);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * Verarbeitet die Anfrage basierend auf der angegebenen Aktion.
     *
     * @param request  Die HTTP-Anfrage, die die Testdaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     * @throws SQLException     Wenn eine SQL-Ausnahme auftritt.
     */
    protected void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        String action = request.getParameter("action");
        if ("addPersonalityTypes".equals(action)) {
            handlePersonalityTypes(request, response);
        } else if ("createTest".equals(action)) {
            handleTestCreation(request, response);
        }
    }
    /**
     * Verarbeitet die hinzugefügten Persönlichkeitstypen und speichert sie in der Datenbank
     * und in der Session.
     *
     * @param request  Die HTTP-Anfrage, die die Persönlichkeitstypen enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     */
    private void handlePersonalityTypes(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<PersonalityType> personalityTypes = new ArrayList<>();
        int maxPersonalityTypes = 5;
        for (int i = 1; i <= maxPersonalityTypes; i++) {
            String typeName = request.getParameter("personality" + i);
            String typeDescription = request.getParameter("description" + i);
            if (typeName != null && !typeName.trim().isEmpty()) {
                PersonalityType personalityType = new PersonalityType(typeName);
                personalityType.setDescription(typeDescription);
                personalityTypes.add(personalityType);
            }
        }
        request.getSession().setAttribute("personalityTypes", personalityTypes);
        request.getRequestDispatcher("createTest.jsp").forward(request, response);
    }
    /**
     * Erstellt einen neuen Test basierend auf den Informationen aus der JSP-Seite
     * und speichert ihn in der Datenbank. Der Test umfasst Fragen und Antworten
     * sowie Punkte für Persönlichkeitstypen.
     *
     * @param request  Die HTTP-Anfrage, die die Testdaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     * @throws SQLException     Wenn eine SQL-Ausnahme auftritt.
     */
    private void handleTestCreation(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
        Map<Integer, PersonalityType> personalityTypeCache = new HashMap<>();
        String title = request.getParameter("title");
        @SuppressWarnings("unchecked")
        List<PersonalityType> personalityTypes = (List<PersonalityType>) request.getSession().getAttribute("personalityTypes");
        if (personalityTypes == null) {
            personalityTypes = new ArrayList<>();
        }
        List<PersonalityType> typesWithGeneratedIds = new ArrayList<>();
        for (PersonalityType type : personalityTypes) {
            PersonalityType neu = eeClient.savePersonalityType(type);
            typesWithGeneratedIds.add(neu);
            personalityTypeCache.put(type.getId(), type);
        }
        Test test = new Test(title,System.currentTimeMillis());
        int maxQuestions = 10;
        for (int i = 1; i <= maxQuestions; i++) {
            String questionText = request.getParameter("question" + i);
            if (questionText != null && !questionText.trim().isEmpty()) {
                Question question = new Question();
                question.setText(questionText);
                int maxAnswers = 5;
                for (int j = 1; j <= maxAnswers; j++) {
                    String answerText = request.getParameter(i + "answer" + j);
                    if (answerText != null && !answerText.trim().isEmpty()) {
                        Answer answer = new Answer();
                        answer.setText(answerText);
                        for (int k = 0; k < typesWithGeneratedIds.size(); k++) {
                            String pointsParam = "personalityPoints" + i + "_" + j + "_" + (k + 1);
                            String pointsStr = request.getParameter(pointsParam);
                            if (pointsStr != null && !pointsStr.trim().isEmpty()) {
                                try {
                                    int points = Integer.parseInt(pointsStr);
                                    PersonalityType personalityType = personalityTypeCache.get(typesWithGeneratedIds.get(k).getId());
                                    if (personalityType == null) {
                                        personalityType = typesWithGeneratedIds.get(k);
                                        personalityTypeCache.put(personalityType.getId(), personalityType);
                                    }
                                    answer.addPoints(personalityType, points);
                                } catch (NumberFormatException e) {
                                    System.err.println("Ungültige Punktzahleingabe");
                                }
                            }
                        }
                        question.addAnswer(answer);
                    }
                }
                personalityTypeCache.clear();
                test.addQuestion(question);
            }
        }
        eeClient.saveTest(test);
        response.sendRedirect(request.getContextPath() + "/start?action=neu");
    }
}
