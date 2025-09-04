package com.estiam.englishtest.servlets.dao;

import com.estiam.englishtest.servlets.pojos.Question;
import com.estiam.englishtest.servlets.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class QuestionDao {
    private Session session;

    public Question findById(Long id) {
        Question question = null;
        try {
            session = openSession();
            question = session.find(Question.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return question;
    }

    public List<Question> findAll() {
        List<Question> questions = null;
        try {
            session = openSession();
            Query<Question> query = session.createQuery("from Question", Question.class);
            questions = query.list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return questions;
    }

    public Question create(Question question) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(question);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return question;
    }

    public Question update(Question question) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Question mergedQuestion = session.merge(question);
            transaction.commit();
            return mergedQuestion;
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
    }

    public void delete(Question question) {
        Transaction transaction = null;

        try {
            session = openSession();
            transaction = session.beginTransaction();
            Question mergedQuestion = session.merge(question);
            session.remove(mergedQuestion);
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