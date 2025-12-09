package vs.egoexplorer.database;

import vs.egoexplorer.action.Password;
import vs.egoexplorer.entities.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Die Repository-Klasse ist eine zentrale Schnittstelle für den Datenbankzugriff.
 * Sie implementiert verschiedene Methoden zum Speichern, Abrufen und Verarbeiten von Daten
 * für die Ego-Explorer-Anwendung.
 */
public class Repository {
    private Database database;
    private static Repository instance = null;
    // Caches zur Vermeidung von Mehrfacherstellung derselben PersonalityType-Objekte:
    private Map<Integer, PersonalityType> personalityTypeCacheForAnswerPoints = new HashMap<>();
    private Map<Integer, PersonalityType> personalityTypeCacheForPersonalityPoints = new HashMap<>();
    private Repository() {
        this.database = Database.getInstance();
    }
    /**
     * Gibt die Singleton-Instanz des Repositorys zurück.
     *
     * @return Die einzige Instanz des Repositorys.
     */
    public static Repository getInstance() {
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }
    /**
     * Erstellt einen neuen Benutzer in der Datenbank mit einem gehashten Passwort und Salt.
     *
     * @param username Der Benutzername des neuen Benutzers.
     * @param password Das Passwort des neuen Benutzers.
     */
    public void createUser(String username, String password) {
        try {
            String salt = Password.generateSalt();
            String hashedPassword = Password.hashPassword(password, salt);
            String query = "INSERT INTO \"User\" (username, password, salt) VALUES (?, ?, ?) RETURNING id";

            try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
                statement.setString(1, username);
                statement.setString(2, hashedPassword);
                statement.setString(3, salt);
                try (ResultSet generatedKeys = statement.executeQuery()) {
                    if (generatedKeys.next()) {
                        int userId = generatedKeys.getInt(1);
                        System.out.println("User " + username + " successfully added with ID: " + userId);
                    } else {
                        throw new SQLException("Creating user failed, no ID obtained.");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error adding user: " + e.getMessage());
            e.printStackTrace();
        }
    }
    /**
     * Überprüft, ob das eingegebene Passwort mit dem gespeicherten Passwort für den gegebenen Benutzer übereinstimmt.
     *
     * @param username Der Benutzername des zu überprüfenden Benutzers.
     * @param password Das eingegebene Passwort.
     * @return true, wenn das Passwort korrekt ist, false ansonsten.
     */
    public boolean checkPassword(String username, String password) {
        String query = "SELECT password, salt FROM \"User\" WHERE username = ?";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setString(1, username);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    String storedHash = resultSet.getString("password");
                    String salt = resultSet.getString("salt");
                    String hashedPassword = Password.hashPassword(password, salt);
                    return storedHash.equals(hashedPassword);
                } else {
                    return false;
                }
            }
        } catch (Exception e) {
            System.err.println("Error checking password: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    /**
     * Überprüft, ob ein Benutzer mit dem angegebenen Benutzernamen in der Datenbank existiert.
     *
     * @param username Der Benutzername, der überprüft werden soll.
     * @return true, wenn der Benutzer existiert, false ansonsten.
     */
    public boolean userExists(String username) {
        String query = "SELECT COUNT(*) FROM \"User\" WHERE username = ?";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setString(1, username);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0;
                } else {
                    throw new SQLException("Error retrieving user count.");
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for userExists: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for userExists: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    /**
     * Speichert ein neues Test-Objekt in der Datenbank und fügt dazugehörige Fragen und Antworten hinzu.
     *
     * @param test Das zu speichernde Test-Objekt.
     */
    public void saveTest(Test test) {
        String query = "INSERT INTO Test (title, timeStamp) VALUES (?, ?) RETURNING id";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, test.getTitle());
            statement.setLong(2, System.currentTimeMillis());
            statement.executeUpdate();
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int testId = generatedKeys.getInt(1);
                    test.setId(testId);
                    for (Question question : test.getQuestions()) {
                        insertQuestion(question, testId);
                    }
                } else {
                    throw new SQLException("Creating test failed, no ID obtained.");
                }
            } catch (SQLException e) {
                System.err.println("Error processing generated keys for saveTest: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for saveTest: " + e.getMessage());
            e.printStackTrace();
        }
    }
    /**
     * Fügt eine neue Frage mit ID des Tests in die Datenbank ein.
     *
     * @param question Die Frage
     * @param testId Die ID des Tests, zu dem die Frage gehört
     * @throws SQLException wenn ein Datenbankfehler auftritt
     */
    private void insertQuestion(Question question, int testId) throws SQLException {
        String query = "INSERT INTO Question (text, test_id) VALUES (?, ?) RETURNING id";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, question.getText());
            statement.setInt(2, testId);
            statement.executeUpdate();
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int questionId = generatedKeys.getInt(1);
                    question.setId(questionId);
                    for (Answer answer : question.getAnswers()) {
                        insertAnswer(answer, questionId);
                    }
                } else {
                    throw new SQLException("Creating question failed, no ID obtained.");
                }
            } catch (SQLException e) {
                System.err.println("Error processing generated keys for saveQuestion: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for saveQuestion: " + e.getMessage());
            e.printStackTrace();
        }
    }
    /**
     * Fügt eine neue Antwort mit ID der Frage in die Datenbank ein.
     *
     * @param answer Die Antwort
     * @param questionId Die ID der Frage, zu der die Antwort gehört
     * @throws SQLException wenn ein Datenbankfehler auftritt
     */
    private void insertAnswer(Answer answer, int questionId) throws SQLException {
        String query = "INSERT INTO Answer (text, question_id) VALUES (?, ?) RETURNING id";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, answer.getText());
            statement.setInt(2, questionId);
            statement.executeUpdate();
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int answerId = generatedKeys.getInt(1);
                    answer.setAnswerId(answerId);
                    for (Map.Entry<PersonalityType, Integer> entry : answer.getPoints().entrySet()) {
                        insertAnswerPoints(entry.getKey(), entry.getValue(), answerId);
                    }
                } else {
                    throw new SQLException("Creating answer failed, no ID obtained.");
                }
            } catch (SQLException e) {
                System.err.println("Error processing generated keys for saveAnswer: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for saveAnswer: " + e.getMessage());
            e.printStackTrace();
        }
    }
    /**
     * Fügt die Punkte für eine Antwort hinzu und verknüpft diese mit einem Persönlichkeitstyp.
     *
     * @param personalityType Der zugehörige Persönlichkeitstyp
     * @param points Die Punktzahl
     * @param answerId Die ID der zugehörigen Antwort
     * @throws SQLException wenn ein Datenbankfehler auftritt
     */
    private void insertAnswerPoints(PersonalityType personalityType, int points, int answerId) throws SQLException {
        String query = "INSERT INTO answer_points (answer_id, personality_type_id, points) VALUES (?, ?, ?)";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setInt(1, answerId);
            statement.setInt(2, personalityType.getId());
            statement.setInt(3, points);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error preparing statement for savePersonalityPoints: " + e.getMessage());
            e.printStackTrace();
        }
    }
    /**
     * Ruft eine Liste von Tests ab, die ein Benutzer noch nicht gemacht hat.
     *
     * @param username Name des Benutzers
     * @return Eine Liste von Tests, die der Benutzer noch nicht gemacht hat
     * @throws SQLException wenn ein Datenbankfehler auftritt
     */
    public List<Test> getTestsNotTakenByUser(String username) {
        List<Test> openTests = new ArrayList<>();
        String query = "SELECT t.id, t.title, t.timeStamp " +
                "FROM Test t " +
                "WHERE t.id NOT IN ( " +
                "    SELECT tr.test_id " +
                "    FROM TestResult tr " +
                "    JOIN \"User\" u ON tr.user_id = u.id " +
                "    WHERE u.username = ? " +
                ")";

        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setString(1, username);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int testId = resultSet.getInt("id");
                    String title = resultSet.getString("title");
                    long timeStamp = resultSet.getLong("timeStamp");
                    Test test = new Test(testId, title, timeStamp);
                    test.setQuestions(getQuestionsByTestId(testId));
                    openTests.add(test);
                    personalityTypeCacheForAnswerPoints.clear();
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for getTestsNotTakenByUser: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getTestsNotTakenByUser: " + e.getMessage());
            e.printStackTrace();
        }
        return openTests;
    }
    /**
     * Speichert einen neuen Persönlichkeitstyp in der Datenbank.
     *
     * @param personalityType Der zu speichernde Persönlichkeitstyp.
     * @return Der gespeicherte Persönlichkeitstyp mit der generierten ID, oder null, falls ein Fehler auftritt.
     */
    public PersonalityType savePersonalityType(PersonalityType personalityType) {
        String query = "INSERT INTO PersonalityType (type_name, description) VALUES (?, ?) RETURNING id";
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, personalityType.getTypeName());
            statement.setString(2, personalityType.getDescription());
            statement.executeUpdate();
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    personalityType.setId(generatedId);
                    System.out.println("PersonalityType " + personalityType.getTypeName() + " successfully added with ID: " + generatedId);
                    return personalityType;
                } else {
                    throw new SQLException("Creating PersonalityType failed, no ID obtained.");
                }
            } catch (SQLException e) {
                System.err.println("Error processing generated keys for savePersonalityType: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for savePersonalityType: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    /**
     * Ruft die Testergebnisse eines Benutzers anhand seines Benutzernamens ab.
     *
     * @param username Der Benutzername des Benutzers.
     * @return Eine Liste der Testergebnisse des Benutzers.
     * @throws SQLException Wenn der Benutzer nicht gefunden wird oder ein anderer Fehler auftritt.
     */
    public List<TestResult> getTestResultsForUser(String username) throws SQLException {
        List<TestResult> testResults = new ArrayList<>();
        int userId = getUserIdByUsername(username);
        if (userId == 0) {
            throw new SQLException("Benutzer nicht gefunden...");
        }
        testResults = getTestResultsByUserId(userId);
        return testResults;
    }
    /**
     * Ruft die Testergebnisse eines Benutzers anhand seiner Benutzer-ID ab.
     *
     * @param userId Die Benutzer-ID.
     * @return Eine Liste der Testergebnisse des Benutzers.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private List<TestResult> getTestResultsByUserId(int userId) throws SQLException {
        List<TestResult> testResults = new ArrayList<>();
        String testResultQuery = "SELECT tr.id, t.title " +
                "FROM TestResult tr " +
                "JOIN Test t ON tr.test_id = t.id " +
                "WHERE tr.user_id = ?";
        try (PreparedStatement testResultStmt = this.database.getConnection().prepareStatement(testResultQuery)) {
            testResultStmt.setInt(1, userId);
            try (ResultSet resultSet = testResultStmt.executeQuery()) {
                if (!resultSet.isBeforeFirst()) {
                    return testResults;
                }
                while (resultSet.next()) {
                    int testResultId = resultSet.getInt("id");
                    String testTitle = resultSet.getString("title");
                    TestResult testResult = new TestResult();
                    testResult.setId(testResultId);
                    testResult.setTestTitel(testTitle);
                    Map<PersonalityType, Integer> points = getPersonalityPointsByTestResultId(testResultId);
                    testResult.getPoints().putAll(points);
                    testResults.add(testResult);
                    personalityTypeCacheForPersonalityPoints.clear();
                }
            }
        } catch (SQLException e) {
            System.err.println("An error occurred while retrieving test results for user ID " + userId + ": " + e.getMessage());
            throw e;
        }
        return testResults;
    }
    /**
     * Ruft die Persönlichkeitspunkte für ein bestimmtes Testergebnis ab.
     *
     * @param testResultId Die ID des Testergebnisses.
     * @return Eine Map, die Persönlichkeitstypen den zugehörigen Punkten zuordnet.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private Map<PersonalityType, Integer> getPersonalityPointsByTestResultId(int testResultId) throws SQLException {
        Map<PersonalityType, Integer> points = new HashMap<>();
        String pointsQuery = "SELECT personality_type_id, points FROM personality_points WHERE test_result_id = ?";

        try (PreparedStatement pointsStmt = this.database.getConnection().prepareStatement(pointsQuery)) {
            pointsStmt.setInt(1, testResultId);
            try (ResultSet pointsResultSet = pointsStmt.executeQuery()) {
                while (pointsResultSet.next()) {
                    int personalityTypeId = pointsResultSet.getInt("personality_type_id");
                    PersonalityType type = personalityTypeCacheForPersonalityPoints.get(personalityTypeId);
                    if (type == null) {
                        type = getPersonalityTypeById(personalityTypeId);
                        personalityTypeCacheForPersonalityPoints.put(personalityTypeId, type);
                    }
                    int score = pointsResultSet.getInt("points");
                    points.put(type, score);
                }
            }
        } catch (SQLException e) {
            System.err.println("An error occurred while retrieving personality points: " + e.getMessage());
            throw e;
        }
        return points;
    }
    /**
     * Ruft einen Persönlichkeitstyp anhand seiner ID aus der Datenbank ab.
     *
     * @param id Die ID des Persönlichkeitstyps.
     * @return Der entsprechende Persönlichkeitstyp oder null, wenn er nicht gefunden wird.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    public PersonalityType getPersonalityTypeById(int id) throws SQLException {
        String query = "SELECT id, type_name, description FROM PersonalityType WHERE id = ?";
        PersonalityType personalityType = null;

        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int personalityTypeId = resultSet.getInt("id");
                    String typeName = resultSet.getString("type_name");
                    String description = resultSet.getString("description");
                    personalityType = new PersonalityType(personalityTypeId, typeName);
                    personalityType.setDescription(description);
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for getPersonalityTypeById: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getPersonalityTypeById: " + e.getMessage());
            e.printStackTrace();
        }

        return personalityType;
    }
    /**
     * Ruft die Fragen eines Tests anhand seiner Test-ID ab.
     *
     * @param testId Die ID des Tests.
     * @return Eine Liste der Fragen des Tests.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private List<Question> getQuestionsByTestId(int testId) throws SQLException {
        String query = "SELECT id, text FROM Question WHERE test_id = ?";
        List<Question> questions = new ArrayList<>();
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setInt(1, testId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String text = resultSet.getString("text");
                    Question question = new Question(id, text);
                    question.setAnswers(getAnswersByQuestionId(id));
                    questions.add(question);
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for getQuestionsByTestId: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getQuestionsByTestId: " + e.getMessage());
            e.printStackTrace();
        }
        return questions;
    }
    /**
     * Ruft die Antworten einer Frage anhand ihrer Frage-ID ab.
     *
     * @param questionId Die ID der Frage.
     * @return Eine Liste der Antworten.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private List<Answer> getAnswersByQuestionId(int questionId) throws SQLException {
        String query = "SELECT id, text FROM Answer WHERE question_id = ?";
        List<Answer> answers = new ArrayList<>();
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setInt(1, questionId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String text = resultSet.getString("text");
                    Answer answer = new Answer(id, text);
                    answer.setPoints(getAnswerPointsByAnswerId(id));
                    answers.add(answer);
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for getAnswersByQuestionId: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getAnswersByQuestionId: " + e.getMessage());
            e.printStackTrace();
        }
        return answers;
    }
    /**
     * Ruft die Persönlichkeitspunkte für eine Antwort anhand ihrer Antwort-ID ab.
     *
     * @param answerId Die ID der Antwort.
     * @return Eine Map, die Persönlichkeitstypen den zugehörigen Punkten zuordnet.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private Map<PersonalityType, Integer> getAnswerPointsByAnswerId(int answerId) throws SQLException {
        String query = "SELECT ap.points, pt.id, pt.type_name, pt.description FROM answer_points ap " +
                "JOIN PersonalityType pt ON ap.personality_type_id = pt.id " +
                "WHERE ap.answer_id = ?";
        Map<PersonalityType, Integer> points = new HashMap<>();
        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            statement.setInt(1, answerId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int personalityTypeId = resultSet.getInt("id");
                    String typeName = resultSet.getString("type_name");
                    String description = resultSet.getString("description");
                    int pointValue = resultSet.getInt("points");
                    PersonalityType personalityType = personalityTypeCacheForAnswerPoints.get(personalityTypeId);
                    if (personalityType == null) {
                        personalityType = new PersonalityType(personalityTypeId, typeName);
                        personalityType.setDescription(description);
                        personalityTypeCacheForAnswerPoints.put(personalityTypeId, personalityType);
                    }
                    points.put(personalityType, pointValue);
                }
            } catch (SQLException e) {
                System.err.println("Error processing result set for getPersonalityPointsByAnswerId: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getPersonalityPointsByAnswerId: " + e.getMessage());
            e.printStackTrace();
        }
        return points;
    }
    /**
     * Speichert ein Testergebnis und ordnet es einem Benutzer zu.
     *
     * @param testResult Das zu speichernde Testergebnis.
     * @param username Der Benutzername des Benutzers, dem das Testergebnis zugeordnet wird.
     * @throws SQLException Wenn ein Fehler beim Speichern auftritt.
     */
    public void saveTestResult(TestResult testResult, String username) throws SQLException {
        int userId = getUserIdByUsername(username);
        int testResultId = insertTestResult(testResult, userId);
        insertPersonalityPoints(testResultId, testResult.getPoints());
    }
    /**
     * Ruft die Benutzer-ID anhand des Benutzernamens ab.
     *
     * @param username Der Benutzername.
     * @return Die Benutzer-ID, oder 0, wenn der Benutzer nicht gefunden wird.
     * @throws SQLException Wenn ein Fehler beim Abrufen der Daten auftritt.
     */
    private int getUserIdByUsername(String username) throws SQLException {
        String userQuery = "SELECT id FROM \"User\" WHERE username = ?";
        int userId = 0;
        try (PreparedStatement userStmt = this.database.getConnection().prepareStatement(userQuery)) {
            userStmt.setString(1, username);
            try (ResultSet userResultSet = userStmt.executeQuery()) {
                if (userResultSet.next()) {
                    userId = userResultSet.getInt("id");
                }
            }
        }
        return userId;
    }
    /**
     * Fügt ein neues Testergebnis für einen Benutzer in die Datenbank ein.
     *
     * @param testResult Das zu speichernde Testergebnis.
     * @param userId Die ID des Benutzers, dem das Testergebnis zugeordnet wird.
     * @return Die generierte ID des Testergebnisses.
     * @throws SQLException Wenn ein Fehler beim Einfügen auftritt.
     */
    private int insertTestResult(TestResult testResult, int userId) throws SQLException {
        String insertResultQuery = "INSERT INTO TestResult (test_id, user_id) VALUES (?, ?) RETURNING id";
        try (PreparedStatement insertResultStmt = this.database.getConnection().prepareStatement(insertResultQuery, Statement.RETURN_GENERATED_KEYS)) {
            insertResultStmt.setInt(1, testResult.getTestID());
            insertResultStmt.setInt(2, userId);
            insertResultStmt.executeUpdate();
            try (ResultSet generatedKeys = insertResultStmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int testResultId = generatedKeys.getInt(1);
                    System.out.println("TestResult successfully created with ID: " + testResultId);
                    return testResultId;
                } else {
                    throw new SQLException("Creating test result failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error processing generated keys for insertResultQuery: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    /**
     * Fügt die Persönlichkeitspunkte für ein Testergebnis in die Datenbank ein.
     *
     * @param testResultId Die ID des Testergebnisses.
     * @param points Die Map der Persönlichkeitspunkte.
     * @throws SQLException Wenn ein Fehler beim Einfügen auftritt.
     */
    private void insertPersonalityPoints(int testResultId, Map<PersonalityType, Integer> points) throws SQLException {
        String insertPersonalityPointsQuery = "INSERT INTO personality_points (test_result_id, personality_type_id, points) VALUES (?, ?, ?)";
        try (PreparedStatement insertPersonalityPointsStmt = this.database.getConnection().prepareStatement(insertPersonalityPointsQuery)) {
            for (Map.Entry<PersonalityType, Integer> entry : points.entrySet()) {
                insertPersonalityPointsStmt.setInt(1, testResultId);
                insertPersonalityPointsStmt.setInt(2, entry.getKey().getId());
                insertPersonalityPointsStmt.setInt(3, entry.getValue());
                insertPersonalityPointsStmt.addBatch();
            }
            insertPersonalityPointsStmt.executeBatch();
        } catch (SQLException e) {
            System.err.println("Error preparing statement for insertPersonalityPointsQuery: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    /**
     * Ruft eine Liste von Tests ab, die seit einem bestimmten Zeitpunkt erstellt wurden.
     *
     * @param sinceTimeStamp Der Zeitpunkt in Millisekunden, ab dem Tests abgerufen werden sollen.
     * @return Eine Liste der Tests
     */
    public List<Test> getTestsSince(long sinceTimeStamp) {
        String query = "SELECT id, title, timeStamp FROM Test WHERE timeStamp >= ?";
        List<Test> tests = new ArrayList<>();

        try (PreparedStatement statement = this.database.getConnection().prepareStatement(query)) {
            try {
                statement.setLong(1, sinceTimeStamp);
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        int testId = resultSet.getInt("id");
                        String title = resultSet.getString("title");
                        long timeStamp = resultSet.getLong("timeStamp");
                        Test test = new Test(testId, title, timeStamp);
                        try {
                            test.setQuestions(getQuestionsByTestId(testId));
                        } catch (SQLException e) {
                            System.err.println("Error fetching questions for Test ID " + testId + ": " + e.getMessage());
                            e.printStackTrace();
                        }
                        tests.add(test);
                    }
                } catch (SQLException e) {
                    System.err.println("Error processing result set for getTestsSince: " + e.getMessage());
                    e.printStackTrace();
                }
            } catch (SQLException e) {
                System.err.println("Error setting parameters or executing query for getTestsSince: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error preparing statement for getTestsSince: " + e.getMessage());
            e.printStackTrace();
        }
        return tests;
    }

}
