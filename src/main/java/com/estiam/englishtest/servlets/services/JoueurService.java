package com.estiam.englishtest.servlets.services;

import com.estiam.englishtest.servlets.dao.JoueurDao;
import com.estiam.englishtest.servlets.pojos.Joueur;

import java.util.List;

public class JoueurService {
    private final JoueurDao joueurDao;

    public JoueurService() {
        this.joueurDao = new JoueurDao();
    }

    public Joueur findById(Long id) {
        return joueurDao.findById(id);
    }

    public List<Joueur> findAll() {
        return joueurDao.findAll();
    }

    public Joueur create(Joueur joueur) {
        return joueurDao.create(joueur);
    }

    public Joueur update(Joueur joueur) {
        return joueurDao.update(joueur);
    }

    public void delete(Joueur joueur) {
        joueurDao.delete(joueur);
    }

    public Joueur findByEmailAndMotDePasse(String email, String motDePasse) {
        return joueurDao.findByEmailAndMotDePasse(email, motDePasse);
    }

    public Integer getBestScoreByJoueur(Joueur joueur) {
        return joueurDao.findById(joueur.getId()).getMeilleurScore();
    }

    public List<Joueur>  getTopTroisMeilleurScore() {
        return joueurDao.getTopTroisMeilleurScore();
    }
}