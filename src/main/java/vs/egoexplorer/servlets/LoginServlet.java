package vs.egoexplorer.servlets;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vs.egoexplorer.server.EEClientProxy;
import vs.egoexplorer.server.EEClientProxySingleton;

/**
 * Ein Servlet, das für die Authentifizierung und Anmeldung von Benutzern zuständig ist.
 * Es verarbeitet die Anmeldedaten und leitet Benutzer entsprechend zu den richtigen Seiten weiter.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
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
        System.out.println("LoginServlet initialisiert...");
    }
    /**
     * Verarbeitet POST-Anfragen für die Anmeldung eines Benutzers. Überprüft den Benutzernamen und das Passwort.
     * Wenn der Benutzer bereits existiert und das Passwort korrekt ist, wird der Benutzer angemeldet und zur
     * Startseite weitergeleitet.
     * Falls der Benutzer nicht existiert, wird er neu erstellt und ebenfalls zur Startseite weitergeleitet.
     * Bei fehlerhaften Anmeldedaten oder bereits erfolgter Anmeldung wird eine entsprechende Fehlermeldung angezeigt.
     *
     * @param request  Die HTTP-Anfrage, die die Anmeldedaten enthält.
     * @param response Die HTTP-Antwort, die an den Client gesendet wird.
     * @throws ServletException Wenn eine Ausnahme beim Verarbeiten der Anfrage auftritt.
     * @throws IOException      Wenn eine I/O-Ausnahme auftritt.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        if (eeClient.userExists(username)) {
            if (eeClient.checkPassword(username, password)) {
                session = request.getSession(true);
                session.setAttribute("username", username);
                if (eeClient.login(username)) {
                    response.sendRedirect(request.getContextPath() + "/start?action=neu");
                } else {
                    request.setAttribute("error", "Benutzer schon eingeloggt...");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
                    dispatcher.forward(request, response);
                }
            } else {
                request.setAttribute("error", "Falsches Passwort...");
                RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
                dispatcher.forward(request, response);
            }
        } else {
            eeClient.createUser(username, password);
            session = request.getSession(true);
            session.setAttribute("username", username);
            eeClient.login(username);
            response.sendRedirect(request.getContextPath() + "/start?action=neu");
        }
    }
}

