<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <title>English Test</title>
  <meta charset="UTF-8">
  <link href="styles/index.css" rel="stylesheet" type="text/css" />
</head>
<body>
  <h1>Bienvenue sur English Test</h1>
  <form class="form-display" method="post">
    <div class="form-control">
      <label for="email">Email</label>
      <input type="email" name="email" value="${email != null ? email : ''}">
    </div>

    <div class="form-control">
      <label for="motDePasse">Mot de passe</label>
      <input type="password" name="motDePasse">
    </div>

    <div class="errors">
      <c:forEach var="error" items="${errorMessage}">
        <c:out value="${error}"/><br>
      </c:forEach>
    </div>
    <button type="submit">Connexion</button>
  </form>
  <a href="inscription">Inscription</a>

  <div class="hall">
    <h2>🔥 Hall of Fame 🔥</h2>
    <div>
      <c:forEach var="joueur" items="${joueurs}">
        <p>${joueur.nom} ${joueur.prenom} - ${joueur.meilleurScore} verbe${joueur.meilleurScore > 1 ? "s" : ""}</p>
      </c:forEach>
    </div>
    <p class="realise">Blog réalisé par FONTAINE Nicolas & PINAY Corentin</p>
  </div>
</body>
</html>
