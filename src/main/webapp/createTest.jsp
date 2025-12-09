<%@ page import="java.util.List" %>
<%@ page import="vs.egoexplorer.entities.PersonalityType" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Test erstellen</title>
    <link rel="icon" type="image/png" href="images/markpink.png">
    <style>
        html, body {
            height: 100%;
            margin: 0;
        }
        body {
            background-color: grey;
            background-image: url("images/purple.jpg");
            font-family: 'Lucida Handwriting', serif;
            background-repeat: no-repeat;
            background-size: cover;
            background-position: center;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            height: 100%;
            margin: 0;
            overflow: auto;
        }
        .create-test-container {
            margin-top: 20px;
            margin-bottom: 20px;
            width: 70%;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            max-height: calc(100vh - 40px);
            overflow-y: auto;
        }
        .create-test-container h2 {
            text-align: center;
            font-family: 'Lucida Handwriting', serif;
        }
        .create-test-container input[type="text"],
        .create-test-container textarea {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-family: 'Lucida Handwriting', serif;
        }
        .create-test-container input[type="submit"] {
            width: 100%;
            padding: 10px;
            border: none;
            border-radius: 5px;
            background-color: #744caf;
            color: white;
            font-size: 16px;
            font-family: 'Lucida Handwriting', serif;
            cursor: pointer;
        }
        .create-test-container input[type="submit"]:hover {
            background-color: #744caf;
        }
        .question-container {
            margin-bottom: 20px;
        }
        .question-container .answers {
            margin-top: 10px;
        }
        .answer-button {
            display: inline-block;
            margin: 5px;
            padding: 5px 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            background-color: #f1f1f1;
            font-family: 'Lucida Handwriting', serif;
            cursor: pointer;
        }
        .answer-button:hover {
            background-color: #e1e1e1;
        }
        .add-question, .add-answer {
            display: inline-block;
            margin-top: 10px;
            padding: 5px 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            background-color: #744caf;
            font-family: 'Lucida Handwriting', serif;
            color: white;
            cursor: pointer;
        }

        .remove-button {
            display: inline-block;
            margin-top: 10px;
            padding: 5px 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            background-color: #744caf;
            font-family: 'Lucida Handwriting', serif;
            color: white;
            cursor: pointer;
        }
        .add-question:hover, .add-answer:hover {
            background-color: #744caf;
        }
        .container-button {
            text-align: center;
            margin: 20px 0;
        }



        .points_input{
            width: calc(5ch);
            margin-left: 5px;
            margin-right: 10px;
            padding: 1px;
        }
    </style>
</head>
<body>
<div class="create-test-container">
    <h2>Neuen Test erstellen</h2>
    <form id="testForm" action="createTest" method="post">
        <label for="title">Titel des Tests:</label>
        <input type="text" id="title" name="title" required>
        <div id="questionsContainer">
            <div class="question-container" id="question1Container">
                <label for="question1">Frage 1:</label>
                <textarea id="question1" name="question1" required></textarea>
                <div class="answers" id="answers1Container">
                    <div class="answer-container" id="answer1_1Container">
                        <label for="1answer1">Antwort 1:</label>
                        <textarea id="1answer1" name="1answer1" required></textarea>
                        <div class="points" id="personalityPoints1Answer1Container"></div>
                        <button type="button" class="remove-button" onclick="removeAnswer(1, 1)" style="display: none;">Antwort entfernen</button>
                    </div>
                    <div class="answer-container" id="answer1_2Container">
                        <label for="1answer2">Antwort 2:</label>
                        <textarea id="1answer2" name="1answer2" required></textarea>
                        <div class="points" id="personalityPoints1Answer2Container"></div>
                        <button type="button" class="remove-button" onclick="removeAnswer(1, 2)" style="display: none;">Antwort entfernen</button>
                    </div>
                </div>
                <button type="button" class="remove-button" onclick="removeQuestion(1)" style="display: none;">Frage entfernen</button>
                <button type="button" class="add-answer" onclick="addAnswer(1)">Weitere Antwort hinzufügen</button>
            </div>
        </div>

        <div class="container-button">
            <button type="button" class="add-question" onclick="addQuestion()">Weitere Frage hinzufügen</button>
        </div>

        <div id="personalityTypes">
            <%
                List<PersonalityType> personalityTypes = (List<PersonalityType>) session.getAttribute("personalityTypes");

                String jsonPersonalityTypes = "[]";
                if (personalityTypes != null && !personalityTypes.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("[");
                    for (int i = 0; i < personalityTypes.size(); i++) {
                        if (i > 0) {
                            sb.append(",");
                        }
                        sb.append("\"").append(personalityTypes.get(i).getTypeName().replace("\"", "\\\"")).append("\"");
                    }
                    sb.append("]");
                    jsonPersonalityTypes = sb.toString();
                }
            %>
            <script>
                let personalityTypes = <%= jsonPersonalityTypes %>;
                console.log(personalityTypes);
            </script>
        </div>


        <input type="hidden" name="action" value="createTest">
        <input type="submit" value="Test erstellen">
    </form>
</div>

<script>
    let questionCount = 1;
    let answerCounts = [2];
    console.log("Array: "+personalityTypes);
    console.log("erstes Element: "+personalityTypes[0]);

    function addAnswer(questionId) {
        const maxAnswers = 5;
        const answersContainer = document.getElementById("answers"+questionId+"Container");
        const currentAnswerCount = answersContainer.querySelectorAll('.answer-container').length;

        if (currentAnswerCount < maxAnswers) {
            const newAnswerIndex = currentAnswerCount + 1;
            const newAnswerHtml = document.createElement('div');
            newAnswerHtml.className = 'answer-container';
            newAnswerHtml.id = "answer"+questionId+"_"+newAnswerIndex+"Container";
            newAnswerHtml.innerHTML =
                '<label for="' + questionId + 'answer' + newAnswerIndex + '">Antwort ' + newAnswerIndex + ':</label>' +
                '<textarea id="' + questionId + 'answer' + newAnswerIndex + '" name="' + questionId + 'answer' + newAnswerIndex + '" required></textarea>' +
                '<div class="points" id="personalityPoints' + questionId + 'Answer' + newAnswerIndex + 'Container"></div>' +
                '<button type="button" class="remove-button" onclick="removeAnswer(' + questionId + ', ' + newAnswerIndex + ')">Antwort entfernen</button>';

            answersContainer.appendChild(newAnswerHtml);
            addPersonalityPointsFields(questionId, newAnswerIndex);
        } else {
            alert("Es können maximal 5 Antworten pro Frage hinzugefügt werden.");
        }
    }


    function addQuestion() {
        const maxQuestions = 20;
        if (questionCount < maxQuestions) {
            questionCount++;
            answerCounts.push(2);

            const newQuestionHtml = document.createElement('div');
            newQuestionHtml.className = 'question-container';
            newQuestionHtml.id = "question"+questionCount+"Container";
            newQuestionHtml.innerHTML =
                '<label for="question' + questionCount + '"> Frage ' + questionCount + ':</label>' +
                '<textarea id="question' + questionCount + '" name="question' + questionCount + '" required></textarea>' +
                '<div class="answers" id="answers' + questionCount + 'Container">' +
                    '<div class="answer-container" id="answer' + questionCount + '_1Container">' +
                        '<label for="question' + questionCount + 'answer1">Antwort 1:</label>' +
                        '<textarea id="question' + questionCount + 'answer1" name="question' + questionCount + 'answer1" required></textarea>' +
                        '<div id="personalityPoints' + questionCount + 'Answer1Container"></div>' +
                        '<button type="button" class="remove-button" onclick="removeAnswer(' + questionCount + ', 1)" style="display: none;">Antwort entfernen</button>' +
                    '</div>' +
                    '<div class="answer-container" id="answer' + questionCount + '_2Container">' +
                        '<label for="question' + questionCount + 'answer2">Antwort 2:</label>' +
                        '<textarea id="question' + questionCount + 'answer2" name="question' + questionCount + 'answer2" required></textarea>' +
                        '<div id="personalityPoints' + questionCount + 'Answer2Container"></div>' +
                        '<button type="button" class="remove-button" onclick="removeAnswer(' + questionCount + ', 2)" style="display: none;">Antwort entfernen</button>' +
                    '</div>' +
                '</div>' +
                '<button type="button" class="remove-button" onclick="removeQuestion(' + questionCount + ')">Frage entfernen</button>' +
                '<button type="button" class="add-answer" onclick="addAnswer(' + questionCount + ')">Weitere Antwort hinzufügen</button>';

            document.getElementById('questionsContainer').appendChild(newQuestionHtml);

            addPersonalityPointsFields(questionCount, 1);
            addPersonalityPointsFields(questionCount, 2);
        } else {
            alert("Es können maximal 20 Fragen hinzugefügt werden.");
        }
    }

    function addPersonalityPointsFields(questionId, answerId) {
        const container = document.getElementById("personalityPoints"+questionId+"Answer"+answerId+"Container");

        if (personalityTypes && personalityTypes.length > 0) {
            container.innerHTML = '';
            const mainLabelDiv = document.createElement('div');
            mainLabelDiv.className = "points_container";
            const mainLabel = document.createElement('label');
            mainLabel.textContent = "Punkte:";
            mainLabelDiv.appendChild(mainLabel);
            container.appendChild(mainLabelDiv);

            personalityTypes.forEach((type, index) => {
                const html =
                    '<label for="personalityPoints' + questionId + '_' + answerId + '_' + (index + 1) + '">' + type + '</label>' +
                    '<input class="points_input" type="number" id="personalityPoints' + questionId + '_' + answerId + '_' + (index + 1) + '" name="personalityPoints' + questionId + '_' + answerId + '_' + (index + 1) + '" min="0" required>';
                const tempDiv = document.createElement('div');
                tempDiv.className = "points_container";
                tempDiv.innerHTML = html;
                while (tempDiv.firstChild) {
                    container.appendChild(tempDiv.firstChild);
                }
            });
        }
    }

    function removeAnswer(questionId, answerId) {
        const answerContainer = document.getElementById("answer"+questionId+"_"+answerId+"Container");
        if (answerContainer) {
            answerContainer.remove();
        }
    }

    function removeQuestion(questionId) {
        const questionContainer = document.getElementById("question"+questionId+"Container");
        if (questionContainer) {
            questionContainer.remove();
        }
    }

    document.addEventListener('DOMContentLoaded', function() {
        addPersonalityPointsFields(1, 1);
        addPersonalityPointsFields(1, 2);
    });
</script>
</body>
</html>
