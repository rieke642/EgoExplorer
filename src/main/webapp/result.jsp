<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    response.setHeader("Cache-Control", "public, max-age=3600");
    response.setHeader("Pragma", "cache");
    response.setDateHeader("Expires", System.currentTimeMillis() + 3600 * 1000);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Testergebnis</title>
    <link rel="icon" type="image/png" href="images/markpink.png">
    <style>
        html, body {
            height: 100%;
            margin: 0;
        }
        body {
            background-image: url("images/questionmarks.jpeg");
            font-family: 'Lucida Handwriting', serif;
            background-repeat: no-repeat;
            background-size: cover;
            background-position: center;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            overflow: auto;
        }
        .result-container {
            width: 600px;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            text-align: center;
            max-height: calc(100vh - 40px);
            overflow-y: auto;
        }
        .result-container h2 {
            margin: 0;
        }
        .result-container p {
            font-size: 18px;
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
</head>
<body>
<div class="result-container">
    <c:if test="${result != null}">
        <c:choose>
            <c:when test="${ergebnisse == 1}">
                <h1>Testergebnis: ${type.typeName}</h1>
            </c:when>
            <c:otherwise>
                <h1>Gleichstand:</h1>
            </c:otherwise>
        </c:choose>
        <c:forEach var="entry" items="${result.points}">
            <p>${entry.key.typeName}: ${entry.value} Punkte</p>
            <p>${entry.key.description}</p>
        </c:forEach>
    </c:if>
    <c:if test="${result == null}">
        <p>Es konnte kein Ergebnis ermittelt werden.</p>
    </c:if>
    <form id="resultToHome" method="post" action="<%= request.getContextPath() %>/start?action=neu">
        <button class="btn" name="action">Startseite</button>
    </form>
</div>
</body>
</html>
