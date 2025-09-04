package com.estiam.englishtest.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "finServlet", value = "/fin")
public class FinServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        HttpSession session = request.getSession();
        if (session.getAttribute("joueur") == null) {
            response.sendRedirect("index");
            return;
        }

        request.setAttribute("meilleurScore", session.getAttribute("meilleurScore"));
        request.setAttribute("numeroQuestion", session.getAttribute("numeroQuestion"));
        boolean aGagne = (boolean) session.getAttribute("aGagne");

        if(aGagne) {
            request.setAttribute("titre", "Félicitation");
        } else {
            request.setAttribute("titre", "Game over");
        }

        this.getServletContext().getRequestDispatcher("/WEB-INF/fin.jsp").forward(request, response);
    }
}