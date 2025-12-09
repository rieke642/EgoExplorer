package vs.egoexplorer.servlets;

import vs.egoexplorer.entities.Answer;
import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Question;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.entities.TestResult;
import vs.egoexplorer.server.EEClientProxy;
import vs.egoexplorer.server.EEClientProxySingleton;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

/**
 * Ein Servlet, das für die Durchführung und Auswertung von Tests zuständig ist.
 * Es verarbeitet HTTP-Anfragen, um Tests zu starten und die Ergebnisse zu speichern.
 */
@WebServlet("/doTest")
public class DoTestServlet extends HttpServlet {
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
        System.out.println("DoTestServlet initialisiert...");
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
        handleRequest(request, response);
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
        handleRequest(request, response);
    }
    /**
     * Verarbeitet die Anfrage basierend auf der angegebenen Aktion.
     * Je nach Aktion wird entweder die Testseite angezeigt oder das Testresultat ausgewertet.
     *
     * @param request  Die HTTP-Anfrage, die die Testdaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     */
    public void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        if ("begin".equals(action)) {
            request.getRequestDispatcher("doTest.jsp").forward(request, response);
        } else if ("auswerten".equals(action)) {
            Test aktuellerTest = (Test) session.getAttribute("test");
            TestResult result = new TestResult();
            for (Question question : aktuellerTest.getQuestions()) {
                String answerIdStr = request.getParameter("q" + question.getId());
                if (answerIdStr != null) {
                    int answerId = Integer.parseInt(answerIdStr);
                    Answer selectedAnswer = question.getAnswerById(answerId);
                    if (selectedAnswer != null) {
                        for (Map.Entry<PersonalityType, Integer> entry : selectedAnswer.getPoints().entrySet()) {
                            result.addGivenPoints(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            result.setTestTitel(aktuellerTest.getTitle());
            result.setTestID(aktuellerTest.getId());
            try {
                eeClient.saveResult(result, (String) session.getAttribute("username"));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            session.removeAttribute("test");
            result.setPoints(result.getSortedPoints());
            request.setAttribute("result", result);
            request.setAttribute("ergebnisse", + result.getResultTypes().size());
            request.setAttribute("type" , result.getResultTypes().get(0));
            request.getRequestDispatcher("result.jsp").forward(request, response);
        }
    }
}
