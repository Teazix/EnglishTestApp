package com.estiam.englishtest.servlets;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


import com.estiam.englishtest.servlets.pojos.Joueur;
import com.estiam.englishtest.servlets.pojos.Ville;
import com.estiam.englishtest.servlets.services.JoueurService;
import com.estiam.englishtest.servlets.services.VilleService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


@WebServlet(name = "inscriptionServlet", value = "/inscription")
public class InscriptionServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        List<Ville> villes = new VilleService().findAll();
        request.setAttribute("villes", villes);

        this.getServletContext().getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");
        String confirmationMotDePasse = request.getParameter("confirmationMotDePasse");
        String villeId = request.getParameter("ville");

        Ville ville = null;
        List<String> errorMessage = new ArrayList<>();

        try {
            ville = new VilleService().findById(Long.parseLong(villeId));
        } catch (NumberFormatException e) {
            errorMessage.add("ID de ville invalide.");
        }

        if (nom == null || nom.trim().isEmpty()) {
            errorMessage.add("Le nom est obligatoire.");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            errorMessage.add("Le prénom est obligatoire.");
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errorMessage.add("Email invalide.");
        }
        if (ville == null) {
            errorMessage.add("Ville invalide.");
        }
        if (motDePasse == null || motDePasse.length() < 6) {
            errorMessage.add("Le mot de passe doit contenir au moins 6 caractères.");
        }
        if (confirmationMotDePasse == null) {
            errorMessage.add("La confirmation invalide.");
        }
        if(!confirmationMotDePasse.equals(motDePasse)) {
            errorMessage.add("Les mots de passe doivent être identique.");
        }

        if (!errorMessage.isEmpty()) {
            request.setAttribute("errorMessage", errorMessage);
            request.setAttribute("nom", nom);
            request.setAttribute("prenom", prenom);
            request.setAttribute("email", email);
            request.setAttribute("motDePasse", motDePasse);
            request.setAttribute("ville", ville);

            List<Ville> villes = new VilleService().findAll();
            request.setAttribute("villes", villes);

            request.getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
            return;
        }

        Joueur joueur = new Joueur(email, nom, prenom, motDePasse, ville, 0);

        new JoueurService().create(joueur);

        response.sendRedirect("index");
    }
}
