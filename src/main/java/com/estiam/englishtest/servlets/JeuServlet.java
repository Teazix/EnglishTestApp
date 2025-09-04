package com.estiam.englishtest.servlets;

import com.estiam.englishtest.servlets.pojos.Joueur;
import com.estiam.englishtest.servlets.pojos.Partie;
import com.estiam.englishtest.servlets.pojos.Question;
import com.estiam.englishtest.servlets.pojos.Verbe;
import com.estiam.englishtest.servlets.services.JoueurService;
import com.estiam.englishtest.servlets.services.PartieService;
import com.estiam.englishtest.servlets.services.QuestionService;
import com.estiam.englishtest.servlets.services.VerbeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@WebServlet(name = "jeuServlet", value = "/jeu")
public class JeuServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        if (session.getAttribute("joueur") == null) {
            response.sendRedirect("index");
            return;
        }

        Joueur joueur = (Joueur) session.getAttribute("joueur");
        request.setAttribute("joueur", joueur);

        Integer meilleurScore = new JoueurService().getBestScoreByJoueur(joueur);
        session.setAttribute("meilleurScore", meilleurScore == null ? 0 : meilleurScore);

        List<Verbe> listeVerbes = new VerbeService().findAll();
        int listeLength = listeVerbes.size();

        Random random = new Random();
        int randomNumber = random.nextInt(listeLength);
        Verbe verbeAleatoire = listeVerbes.get(randomNumber);

        session.setAttribute("verbe", verbeAleatoire);

        session.setAttribute("numeroQuestion", 1);
        session.setAttribute("score", 0);

        Partie partie = new Partie(joueur);
        new PartieService().create(partie);

        session.setAttribute("partie", partie);
        session.setAttribute("dateEnvoie", LocalDateTime.now());

        this.getServletContext().getRequestDispatcher("/WEB-INF/jeu.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String reponsePreterit = request.getParameter("preterit");
        String reponseParticipePasse = request.getParameter("participePasse");

        HttpSession session = request.getSession();

        Verbe verbeAleatoire = (Verbe) session.getAttribute("verbe");

        Integer score = (Integer) session.getAttribute("score");

        Partie partie = (Partie) session.getAttribute("partie");

        LocalDateTime dateEnvoie = (LocalDateTime) session.getAttribute("dateEnvoie");
        LocalDateTime dateReponse = LocalDateTime.now();

        Question question = new Question(partie, verbeAleatoire, reponsePreterit, reponseParticipePasse, dateEnvoie, dateReponse);
        new QuestionService().create(question);

        boolean reponseIncorrecte = !verbeAleatoire.getParticipePasse().equals(reponseParticipePasse) || !verbeAleatoire.getPreterit().equals(reponsePreterit);
        boolean delaiDepasse = Duration.between(dateEnvoie, dateReponse).toMinutes() > 1;

        Joueur joueur = (Joueur) session.getAttribute("joueur");

        if (reponseIncorrecte || delaiDepasse) {
            session.setAttribute("question", question);
            session.setAttribute("aGagne", false);
            response.sendRedirect("fin");

            Integer meilleurScore = (Integer) session.getAttribute("meilleurScore");
            if (score > meilleurScore) {
                session.setAttribute("meilleurScore", score);
                joueur.setMeilleurScore(score);
                new JoueurService().update(joueur);
            }

            return;
        }

        List<Verbe> listeVerbes = new VerbeService().findAll();
        int listeLength = listeVerbes.size();

        Random random = new Random();
        int randomNumber = random.nextInt(listeLength);
        session.setAttribute("verbe", listeVerbes.get(randomNumber));

        score += 1;
        session.setAttribute("score", score);

        if (score > listeLength) {
            joueur.setMeilleurScore(score);
            new JoueurService().update(joueur);

            session.setAttribute("aGagne", true);
            response.sendRedirect("fin");

            return;
        }

        Integer numeroQuestion = (Integer) session.getAttribute("numeroQuestion");
        session.setAttribute("numeroQuestion", numeroQuestion + 1);

        this.getServletContext().getRequestDispatcher("/WEB-INF/jeu.jsp").forward(request, response);
    }
}
