package vs.egoexplorer.servlets;

import vs.egoexplorer.entities.Test;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vs.egoexplorer.entities.TestResult;
import vs.egoexplorer.server.EEClientProxy;
import vs.egoexplorer.server.EEClientProxySingleton;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Ein Servlet, das als Einstiegsseite für die Webanwendung dient.
 * Es verwaltet die Aktionen für das Starten von Tests, das Anzeigen neuer
 * Tests und das Abmelden von Benutzern.
 */
@WebServlet("/start")
public class HomeServlet extends HttpServlet {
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
        System.out.println("HomeServlet initialisiert...");
    }
    /**
     * Verarbeitet POST-Anfragen, indem die Anfrage an die handleRequest-Methode weitergeleitet wird.
     *
     * @param request  Die HTTP-Anfrage, die die Aktion enthält.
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
     * Verarbeitet GET-Anfragen, indem die Anfrage an die handleRequest-Methode weitergeleitet wird.
     *
     * @param request  Die HTTP-Anfrage, die die Aktion enthält.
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
     * Verarbeitet die Anfrage basierend auf der angegebenen Aktion. Die möglichen Aktionen sind:
     *
     * - "dotest" -> Startet einen Test basierend auf der ID.
     * - "neu" -> Lädt neue Tests und Ergebnisse.
     * - "logout" -> Loggt den Benutzer aus und leitet zur Login-Seite weiter.
     *
     * @param request  Die HTTP-Anfrage, die die Aktion und ggf. die Test-ID enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     * @throws SQLException     Wenn eine SQL-Ausnahme auftritt.
     */
    protected void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        if ("dotest".equals(action)) {
            Test aktuellerTest = getTest(request.getParameter("id"), session);
            session.setAttribute("test", aktuellerTest);
            session.removeAttribute("openTests");
            session.removeAttribute("testResults");
            response.sendRedirect(request.getContextPath() + "/doTest?action=begin");
        } else if ("neu".equals(action)) {
            List<Test> openTests = (List<Test>) session.getAttribute("openTests");
            List<TestResult> results = (List<TestResult>) session.getAttribute("testResults");
            Long letzteFrageNeueTests = (Long) session.getAttribute("letzteFrageNeueTests");
            if (openTests == null || openTests.isEmpty()) {
                openTests = eeClient.getOpenTests((String) session.getAttribute("username"));
                results = eeClient.getTestResultsForUser((String) session.getAttribute("username"));
                letzteFrageNeueTests = System.currentTimeMillis();
            } else {
                List<Test> newTests = eeClient.getTestsSince(letzteFrageNeueTests);
                openTests.addAll(newTests);
                letzteFrageNeueTests = System.currentTimeMillis();
            }
            session.setAttribute("openTests", openTests);
            session.setAttribute("testResults", results);
            session.setAttribute("letzteFrageNeueTests", letzteFrageNeueTests);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else if ("logout".equals(action)) {
            eeClient.logout((String) session.getAttribute("username"));
            session.removeAttribute("username");
            session.removeAttribute("openTests");
            session.removeAttribute("testResults");
            session.invalidate();
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
    /**
     * Holt einen Test basierend auf der angegebenen ID aus der Liste der offenen Tests in der Session.
     *
     * @param id      Die ID des gewünschten Tests.
     * @param session Die HTTP-Session, die die Liste der offenen Tests enthält.
     * @return Der Test mit der angegebenen ID oder null, wenn kein Test gefunden wird.
     */
    private Test getTest(String id, HttpSession session) {
        int testId = Integer.parseInt(id);
        List<Test> openTests = (List<Test>) session.getAttribute("openTests");
        if (openTests != null) {
            for (Test test : openTests) {
                if (test.getId() == testId) {
                    return test;
                }
            }
        }
        return null;
    }
}
