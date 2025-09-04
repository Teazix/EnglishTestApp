package com.estiam.englishtest.servlets.dao;

import com.estiam.englishtest.servlets.pojos.Partie;
import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class PartieDao {
    private Session session;

    public Partie findById(Long id) {
        Partie partie = null;
        try {
            session = openSession();
            partie = session.find(Partie.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return partie;
    }

    public List<Partie> findAll() {
        List<Partie> parties = null;
        try {
            session = openSession();
            Query<Partie> query = session.createQuery("from Partie", Partie.class);
            parties = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return parties;
    }

    public Partie create(Partie partie) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(partie);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return partie;
    }

    public Partie update(Partie partie) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Partie mergedPartie = session.merge(partie);
            transaction.commit();
            return mergedPartie;
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public void delete(Partie partie) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Partie mergedPartie = session.merge(partie);
            session.remove(mergedPartie);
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

    private Session openSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }

    private void closeSession() {
        session.close();
    }
}