<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>English Test - Jeu</title>
  <meta charset="UTF-8">
  <link href="styles/jeu.css" rel="stylesheet" type="text/css" />
</head>
<body>
  <h1>English Test, ${joueur.prenom}, meilleur score : ${meilleurScore} verbe${meilleurScore > 0 ? 's' : ''}</h1>
  <a href="deconnexion">Déconnexion</a>
  <div class="question">
    <p>Question ${numeroQuestion} : Le verbe ${verbe.traduction}</p>

      <div class="flex">
        <p class="mr">${verbe.baseVerbale}</p>
        <form method="post">
          <input class="mr" type="text" name="preterit">
          <input type="text" name="participePasse">
          <button type="submit">Envoyer</button>
        </form>
      </div>
  </div>
  <p class="realise">Blog réalisé par FONTAINE Nicolas & PINAY Corentin</p>
</body>
</html>
