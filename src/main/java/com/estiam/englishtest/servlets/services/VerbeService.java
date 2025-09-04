package com.estiam.englishtest.servlets.services;

import com.estiam.englishtest.servlets.dao.VerbeDao;
import com.estiam.englishtest.servlets.pojos.Verbe;

import java.util.List;

public class VerbeService {
    private final VerbeDao verbeDao;

    public VerbeService() {
        this.verbeDao = new VerbeDao();
    }

    public Verbe findById(Long id) {
        return verbeDao.findById(id);
    }

    public List<Verbe> findAll() {
        return verbeDao.findAll();
    }

    public Verbe create(Verbe verbe) {
        return verbeDao.create(verbe);
    }

    public Verbe update(Verbe verbe) {
        return verbeDao.update(verbe);
    }

    public void delete(Verbe verbe) {
        verbeDao.delete(verbe);
    }
}