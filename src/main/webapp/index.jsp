<%@ page import="vs.egoexplorer.entities.PersonalityType" %>
<%@ page import="java.util.List" %>
<%@ page import="vs.egoexplorer.entities.Test" %>
<%@ page import="vs.egoexplorer.entities.TestResult" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Startseite</title>
    <link rel="icon" type="image/png" href="images/markpink.png">
    <style>
        html, body {
            height: 100%;
            margin: 0;
        }
        body {
            background-image: url("images/hearts.png");
            font-family: 'Lucida Handwriting', serif;
            background-repeat: no-repeat;
            background-size: cover;
            background-position: center;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            height: 100%;
            overflow: auto;
        }
        .start-container {
            width: 800px;
            margin: 0 auto;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            overflow-y: auto;
        }
        .start-container h2 {
            text-align: center;
        }
        .test-list, .results-list {
            list-style-type: none;
            padding: 0;
        }
        .test-list li, .results-list li {
            padding: 10px;
            margin: 5px 0;
            background-color: #f9f9f9;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .test-list li a, .results-list li a {
            text-decoration: none;
            color: #333;
        }
        .btn {
            display: block;
            width: 200px;
            padding: 10px;
            margin: 20px auto;
            text-align: center;
            color: white;
            background-color: #5b2cb1;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #8772af;
        }
    </style>
    <meta http-equiv="refresh" content="10">
</head>
<body>
<div class="start-container">
    <h2>Willkommen, <%= session.getAttribute("username") %>!</h2>
    <button class="btn" onclick="window.location.href='createPersonalityTypes.jsp'">Test erstellen</button>
    <button class="btn" onclick="window.location.href='start?action=logout'">Logout</button>
    <h3>Offene Tests</h3>
    <ul class="test-list">
        <%
            List<Test> openTests = (List<Test>) session.getAttribute("openTests");
            if (openTests != null && !openTests.isEmpty()) {
                for (Test test : openTests) {
                    out.println("<li><a href='start?action=dotest&id=" + test.getId() + "'>" + test.getTitle() + "</a></li>");
                }
            } else {
                out.println("<li>Keine offenen Tests verfügbar.</li>");
            }
        %>
    </ul>
    <h3>Vergangene Ergebnisse</h3>
    <ul class="results-list">
        <%
            List<TestResult> testResults = (List<TestResult>) session.getAttribute("testResults");

            if (testResults != null && !testResults.isEmpty()) {
                for (TestResult result : testResults) {
                    List<PersonalityType> resultTypes = result.getResultTypes();
                    out.println("<li><b>" + result.getTestTitel() + "</b><br>");
                    if (resultTypes.size() == 1) {
                        PersonalityType type = resultTypes.get(0);
                        out.println("<span style='color: purple; font-weight: bold;'>" + type.getTypeName() + "</span>: " +
                                (type.getDescription() != null ? type.getDescription() : "Keine Beschreibung verfügbar"));
                    } else {
                        out.println("<span style='color: purple; font-weight: bold;'>Gleichstand</span><br>");
                        for (PersonalityType type : resultTypes) {
                            out.println("<span style='color: purple; font-weight: bold;'>" + type.getTypeName() + "</span>: " +
                                    (type.getDescription() != null ? type.getDescription() : "Keine Beschreibung verfügbar") + "<br>");
                        }
                    }
                    out.println("</li>");
                }
            } else {
                out.println("<li>Keine Ergebnisse verfügbar.</li>");
            }
        %>

    </ul>
</div>
</body>
</html>
