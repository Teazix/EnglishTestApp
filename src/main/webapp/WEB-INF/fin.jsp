<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>English Test - ${titre}</title>
  <link href="styles/fin.css" rel="stylesheet" type="text/css" />
</head>
<body>
  <h1>English Test, ${joueur.prenom}, meilleur score : ${meilleurScore} verbes</h1>
  <a href="deconnexion">Déconnexion</a>
  <h1>${titre}</h1>
  <div>
    <p>Question ${numeroQuestion} : Le verbe ${verbe.traduction}</p>
    <div class="flex" ${aGagne ? 'hidden' : ''}>
      <p class="mr">${verbe.baseVerbale}</p>
      <p class="mr">${verbe.preterit}</p>
      <p class="mr">${verbe.participePasse}</p>
    </div>
  </div>
  <a href="jeu">Recommencer</a>
  <p class="realise">Blog réalisé par FONTAINE Nicolas & PINAY Corentin</p>

</body>
</html>
