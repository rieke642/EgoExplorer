<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Persönlichkeitstypen hinzufügen</title>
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
            max-width: 800px;
            margin: 20px auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            max-height: calc(100vh - 40px);
            overflow-y: auto;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        form {
            display: flex;
            flex-direction: column;
        }

        label {
            font-weight: bold;
            margin-top: 10px;
            color: #555;
        }

        input[type="text"] {
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            margin-top: 5px;
            width: 100%;
        }

        .personality-type-container {
            margin-bottom: 10px;
            padding: 10px;
            background-color: #f9f9f9;
            border: 1px solid #ddd;
            border-radius: 4px;
            position: relative;
        }

        .add-personality {
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #5b2cb1;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .add-personality:hover {
            background-color: #5b2cb1;
        }

        input[type="submit"] {
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #4c28a7;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #4c28a7;
        }

        button.remove-personality {
            margin-top: 10px;
            padding: 5px 10px;
            background-color: #dc35c6;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            position: absolute;
            top: 10px;
            right: 10px;
        }

        button.remove-personality:hover {
            background-color: #a878a1;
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
            background-color: #5f4e81;
        }
    </style>
</head>
<body>
<div class="create-test-container">
    <h2>Persönlichkeitstypen hinzufügen</h2>
    <form id="personalityForm" method="post" action="<%= request.getContextPath() %>/createTest">
        <div id="personalityTypesContainer">
            <div class="personality-type-container" id="personality1Container">
                <label for="personality1">Persönlichkeitstyp 1 </label>
                <input type="text" id="personality1" name="personality1" required>
                <label for="description1">Beschreibung:</label>
                <input type="text" id="description1" name="description1">
                <button type="button" class="remove-personality" style="display: none;" onclick="removePersonality(1)">Entfernen</button>

            </div>
            <div class="personality-type-container" id="personality2Container">
                <label for="personality2">Persönlichkeitstyp 2 </label>
                <input type="text" id="personality2" name="personality2" required>
                <label for="description2">Beschreibung:</label>
                <input type="text" id="description2" name="description2">
                <button type="button" class="remove-personality" style="display: none;" onclick="removePersonality(2)">Entfernen</button>
            </div>
        </div>
        <button type="button" class="add-personality" onclick="addPersonality()">Weitere Persönlichkeitstyp hinzufügen</button>
        <button type="submit" class="btn" name="action" value="addPersonalityTypes">Weiter zu Test erstellen</button>
    </form>
</div>
<script>

    let personalityCount = 2;

    function addPersonality() {
        if (personalityCount < 5) {
            personalityCount++;
            const newElement = document.createElement('div');
            newElement.className = 'personality-type-container';
            newElement.id = "personality"+personalityCount+"Container";

            newElement.innerHTML =
                '<label for="personality' + personalityCount + '">Persönlichkeitstyp ' + personalityCount + '</label>' +
                '<input type="text" id="personality' + personalityCount + '" name="personality' + personalityCount + '" required>' +
                '<label for="description' + personalityCount + '">Beschreibung:</label>' +
                '<input type="text" id="description' + personalityCount + '" name="description' + personalityCount + '">' +
                '<button type="button" class="remove-personality" onclick="removePersonality(' + personalityCount + ')">Entfernen</button>';

            document.getElementById('personalityTypesContainer').appendChild(newElement);

        } else {
            alert("Es können maximal 5 Persönlichkeitstypen hinzugefügt werden.");
        }
    }

    function removePersonality(id) {
        console.log("entfernter Container: "+id);
        const container = document.getElementById("personality"+id+"Container");
        container.parentNode.removeChild(container);
        personalityCount--;
        updatePersonalityLabels();
    }

    function updatePersonalityLabels() {
        const containers = document.querySelectorAll('.personality-type-container');
        containers.forEach((container, index) => {
            const newIndex = index + 1;
            container.id = "personality"+newIndex+"Container";

            const personalityLabel = container.querySelector('label[for^="personality"]');
            const personalityInput = container.querySelector('input[id^="personality"]');
            const descriptionLabel = container.querySelector('label[for^="description"]');
            const descriptionInput = container.querySelector('input[id^="description"]');
            const removeButton = container.querySelector('button.remove-personality');

            personalityLabel.setAttribute('for', "personality"+newIndex);
            personalityLabel.textContent = "Persönlichkeitstyp "+newIndex;
            personalityInput.id = "personality"+newIndex;
            personalityInput.name = "personality"+newIndex;
            descriptionLabel.setAttribute('for', "description"+newIndex);
            descriptionInput.id = "description"+newIndex;
            descriptionInput.name = "description"+newIndex;
            removeButton.setAttribute('onclick', "removePersonality(" + newIndex + ")");

            console.log("Container IDs nach Änderung:"+container.id);
        });
    }
</script>
</body>
</html>
