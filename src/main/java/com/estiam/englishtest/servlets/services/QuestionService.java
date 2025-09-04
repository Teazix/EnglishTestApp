package com.estiam.englishtest.servlets.services;

import com.estiam.englishtest.servlets.dao.QuestionDao;
import com.estiam.englishtest.servlets.pojos.Question;

import java.util.List;

public class QuestionService {
    private final QuestionDao questionDao;

    public QuestionService() {
        this.questionDao = new QuestionDao();
    }

    public Question findById(Long id) {
        return questionDao.findById(id);
    }

    public List<Question> findAll() {
        return questionDao.findAll();
    }

    public Question create(Question question) {
        return questionDao.create(question);
    }

    public Question update(Question question) {
        return questionDao.update(question);
    }

    public void delete(Question question) {
        questionDao.delete(question);
    }
}