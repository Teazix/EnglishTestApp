package com.estiam.englishtest.servlets.services;

import com.estiam.englishtest.servlets.dao.PartieDao;
import com.estiam.englishtest.servlets.pojos.Partie;

import java.util.List;

public class PartieService {
    private final PartieDao partieDao;

    public PartieService() {
        this.partieDao = new PartieDao();
    }

    public Partie findById(Long id) {
        return partieDao.findById(id);
    }

    public List<Partie> findAll() {
        return partieDao.findAll();
    }

    public Partie create(Partie partie) {
        return partieDao.create(partie);
    }

    public Partie update(Partie partie) {
        return partieDao.update(partie);
    }

    public void delete(Partie partie) {
        partieDao.delete(partie);
    }
}