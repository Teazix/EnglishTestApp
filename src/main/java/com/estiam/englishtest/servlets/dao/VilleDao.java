package com.estiam.englishtest.servlets.dao;

import com.estiam.englishtest.servlets.pojos.Ville;
import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class VilleDao {
    private Session session;

    public Ville findById(Long id) {
        Ville ville = null;
        try {
            session = openSession();
            ville = session.find(Ville.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return ville;
    }

    public List<Ville> findAll() {
        List<Ville> villes = null;
        try {
            session = openSession();
            Query<Ville> query = session.createQuery("from Ville", Ville.class);
            villes = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return villes;
    }

    public Ville create(Ville ville) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(ville);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return ville;
    }

    public Ville update(Ville ville) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Ville mergedVille = session.merge(ville);
            transaction.commit();
            return mergedVille;
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public void delete(Ville ville) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Ville mergedVille = session.merge(ville);
            session.remove(mergedVille);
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