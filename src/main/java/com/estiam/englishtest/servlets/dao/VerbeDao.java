package com.estiam.englishtest.servlets.dao;

import com.estiam.englishtest.servlets.pojos.Verbe;
import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class VerbeDao {
    private Session session;

    public Verbe findById(Long id) {
        Verbe verbe = null;
        try {
            session = openSession();
            verbe = session.find(Verbe.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return verbe;
    }

    public List<Verbe> findAll() {
        List<Verbe> verbes = null;
        try {
            session = openSession();
            Query<Verbe> query = session.createQuery("from Verbe", Verbe.class);
            verbes = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return verbes;
    }

    public Verbe create(Verbe verbe) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(verbe);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return verbe;
    }

    public Verbe update(Verbe verbe) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Verbe mergedVerbe = session.merge(verbe);
            transaction.commit();
            return mergedVerbe;
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public void delete(Verbe verbe) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Verbe mergedVerbe = session.merge(verbe);
            session.remove(mergedVerbe);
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