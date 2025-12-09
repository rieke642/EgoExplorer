<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Einloggen</title>
    <link rel="icon" type="image/png" href="images/markpink.png">
    <style>
        html, body {
            height: 100%;
            margin: 0;
        }
        body {
            background-image: url("images/purple.jpg");
            font-family: 'Lucida Handwriting', serif;
            background-repeat: no-repeat;
            background-size: cover;
            background-position: center;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .header-container {
            width: 350px;
            padding: 15px;
            background-color: white;
            text-align: center;
            margin-bottom: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }
        .header-container h1 {
            margin: 0;
            font-size: 32px;
            font-weight: bold;
            color: #333;
        }
        .login-container {
            width: 300px;
            margin: 0 auto;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        .login-container h2 {
            text-align: center;
        }
        .login-container input[type="text"],
        .login-container input[type="password"] {
            width: 80%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .login-container input[type="submit"] {
            width: 80%;
            padding: 10px;
            border: none;
            border-radius: 5px;
            background-color: #5b2cb1;
            color: white;
            font-size: 16px;
        }
    </style>
</head>
<body>
<div class="header-container">
    <h1>Ego Explorer</h1>
</div>
<div class="login-container">
    <h2>Einloggen</h2>
    <form action="login" method="post">
        <label for="username">Benutzername:</label>
        <input type="text" id="username" name="username" required>
        <label for="password">Passwort:</label>
        <input type="password" id="password" name="password" required>
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>
        <input type="submit" value="Einloggen">
    </form>
</div>
</body>
</html>
