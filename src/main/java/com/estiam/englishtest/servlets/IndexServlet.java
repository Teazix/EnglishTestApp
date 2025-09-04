package com.estiam.englishtest.servlets;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import com.estiam.englishtest.servlets.pojos.Joueur;
import com.estiam.englishtest.servlets.services.JoueurService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "indexServlet", urlPatterns = {"", "/index"})
public class IndexServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        HttpSession session = request.getSession();
        List<Joueur> hallOfFame = new JoueurService().getTopTroisMeilleurScore();
        session.setAttribute("joueurs", hallOfFame);

        if (session.getAttribute("joueur") != null) {
            response.sendRedirect("jeu");
            return;
        }

        this.getServletContext().getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        List<String> errorMessage = new ArrayList<>();

        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errorMessage.add("Email invalide.");
        }
        if (motDePasse == null) {
            errorMessage.add("Le mot de passe doit être renseigné");
        }

        if (!errorMessage.isEmpty()) {
            request.setAttribute("errorMessage", errorMessage);
            request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
            return;
        }

        Joueur joueur = new JoueurService().findByEmailAndMotDePasse(email, motDePasse);

        if  (joueur == null) {
            request.setAttribute("email", email);

            errorMessage.add("Identifiant incorrect");
            request.setAttribute("errorMessage", errorMessage);

            request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("joueur", joueur);

        response.sendRedirect("jeu");

    }
}
