<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Test durchführen</title>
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
            margin: 0;
            padding: 0;
            overflow: auto;
        }
        .container {
            display: flex;
            flex-direction: column;
            align-items: center;
            padding: 20px;
        }
        .test-container {
            width: 600px;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            max-height: calc(100vh - 40px);
            overflow-y: auto;
        }
        .test-container h2 {
            text-align: center;
        }
        .test-container fieldset {
            border: none;
            margin: 15px 0;
        }
        .test-container legend {
            font-weight: bold;
        }
        .test-container input[type="radio"] {
            margin-right: 10px;
        }
        .test-container input[type="submit"] {
            width: 100%;
            padding: 10px;
            border: none;
            border-radius: 5px;
            background-color: #5b2cb1;
            color: white;
            font-size: 16px;
        }
        .test-container input[type="submit"]:hover {
            background-color: #8772af;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="test-container">
        <h2>Test durchführen: ${test.title}</h2>
        <form action="doTest?action=auswerten" method="post">
            <c:forEach var="question" items="${test.questions}">
                <fieldset>
                    <legend>${question.text}</legend>
                    <c:forEach var="answer" items="${question.answers}">
                        <input type="radio" id="q${question.id}a${answer.id}" name="q${question.id}" value="${answer.id}" required>
                        <label for="q${question.id}a${answer.id}">${answer.text}</label><br>
                    </c:forEach>
                </fieldset>
            </c:forEach>
            <input type="submit" value="Test abschließen">
        </form>
    </div>
</div>
</body>
</html>
