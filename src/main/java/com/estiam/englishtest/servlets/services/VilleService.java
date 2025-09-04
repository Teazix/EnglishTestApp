package com.estiam.englishtest.servlets.services;

import com.estiam.englishtest.servlets.dao.VilleDao;
import com.estiam.englishtest.servlets.pojos.Ville;

import java.util.List;

public class VilleService {
    private final VilleDao villeDao;

    public VilleService() {
        this.villeDao = new VilleDao();
    }

    public Ville findById(Long id) {
        return villeDao.findById(id);
    }

    public List<Ville> findAll() {
        return villeDao.findAll();
    }

    public Ville create(Ville ville) {
        return villeDao.create(ville);
    }

    public Ville update(Ville ville) {
        return villeDao.update(ville);
    }

    public void delete(Ville ville) {
        villeDao.delete(ville);
    }
}