package com.estiam.englishtest.servlets.dao;

import com.estiam.englishtest.servlets.pojos.Joueur;
import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class JoueurDao {
    private Session session;

    public Joueur findById(Long id) {
        Joueur joueur = null;
        try {
            session = openSession();
            joueur = session.find(Joueur.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return joueur;
    }

    public List<Joueur> findAll() {
        List<Joueur> joueurs = null;
        try {
            session = openSession();
            Query<Joueur> query = session.createQuery("from Joueur", Joueur.class);
            joueurs = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return joueurs;
    }

    public Joueur create(Joueur joueur) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(joueur);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return joueur;
    }

    public Joueur update(Joueur joueur) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Joueur mergedJoueur = session.merge(joueur);
            transaction.commit();
            return mergedJoueur;
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public void delete(Joueur joueur) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Joueur mergedJoueur = session.merge(joueur);
            session.remove(mergedJoueur);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public Joueur findByEmailAndMotDePasse(String email, String motDePasse) {
        Joueur joueur = null;
        try {
            session = openSession();
            Query<Joueur> query = session.createQuery("from Joueur where email = :email and motDePasse = :motDePasse", Joueur.class);
            query.setParameter("email", email);
            query.setParameter("motDePasse", motDePasse);
            joueur = query.uniqueResult();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return joueur;
    }

    public List<Joueur> getTopTroisMeilleurScore() {
        List<Joueur> joueurs = null;
        try {
            session = openSession();
            Query<Joueur> query = session.createQuery("from Joueur order by meilleurScore desc limit 3", Joueur.class);
            joueurs = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return joueurs;
    }

    private Session openSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }

    private void closeSession() {
        session.close();
    }
}