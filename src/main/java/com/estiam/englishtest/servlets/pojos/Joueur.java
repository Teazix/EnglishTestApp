package com.estiam.englishtest.servlets.pojos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "joueur")
public class Joueur implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private String motDePasse;

    @ManyToOne
    @JoinColumn(name = "idVille")
    private Ville ville;

    @Column(nullable = false)
    private Integer meilleurScore;

    public Joueur() {
    }

    public Joueur(String email, String nom, String prenom, String motDePasse, Ville ville, Integer meilleurScore) {
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.motDePasse = motDePasse;
        this.ville = ville;
        this.meilleurScore = meilleurScore;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Ville getVille() {
        return ville;
    }

    public void setVille(Ville ville) {
        this.ville = ville;
    }

    public Integer getMeilleurScore() {
        return meilleurScore;
    }

    public void setMeilleurScore(Integer score) {
        this.meilleurScore = score;
    }
}