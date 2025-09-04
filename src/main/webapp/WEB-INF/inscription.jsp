<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Inscription</title>
  <link href="styles/inscription.css" rel="stylesheet" type="text/css" />
</head>
<body>
  <h1>Bienvenue sur English Test</h1>
  <a href="index">Connexion</a>
  <div class="form-div">
    <form class="form-display" method="post">
      <div class="form-control">
        <label for="nom">Nom</label>
        <input type="text" value="${nom == null ? '' : nom}" name="nom" >
      </div>

      <div class="form-control">
        <label for="prenom">Prénom</label>
        <input type="text" value="${prenom == null ? '' : prenom}" name="prenom">
      </div>

      <div class="form-control">
        <label for="email">Email</label>
        <input type="email" value="${email == null ? '' : email}" name="email">
      </div>

      <div class="form-control">
        <label for="motDePasse">Mot de passe</label>
        <input type="password" name="motDePasse">
      </div>

      <div class="form-control">
        <label for="confirmationMotDePasse">Confirmation mot de passe</label>
        <input type="password" name="confirmationMotDePasse">
      </div>

      <select name="ville">
        <option hidden>Selection d'une option</option>
        <c:forEach var="v" items="${villes}">
          <option ${v.id == ville.id ? 'selected' : ""} value="${v.id}">${v.nom}</option>
        </c:forEach>
      </select>

      <div class="errors">
        <c:forEach var="error" items="${errorMessage}">
          <c:out value="${error}"/><br>
        </c:forEach>
      </div>
      <button type="submit">Valider</button>
    </form>
  </div>
  <p class="realise">Blog réalisé par FONTAINE Nicolas & PINAY Corentin</p>
</body>
</html>
