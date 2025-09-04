package com.estiam.englishtest.servlets;

import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ContextListenerServlet implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initialisation de la SessionFactory Hibernate...");
        HibernateUtil.getSessionFactory();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Fermeture de la SessionFactory Hibernate...");
        HibernateUtil.shutdown();
    }
}