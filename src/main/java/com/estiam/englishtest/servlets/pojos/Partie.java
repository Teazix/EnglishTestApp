package com.estiam.englishtest.servlets.pojos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "partie")
public class Partie implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idJoueur")
    private Joueur joueur;

    public Partie() {}

    public Partie(Joueur joueur) {
        this.joueur = joueur;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }
}
