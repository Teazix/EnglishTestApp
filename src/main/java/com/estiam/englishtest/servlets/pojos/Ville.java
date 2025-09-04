package com.estiam.englishtest.servlets.pojos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "ville")
public class Ville implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code_postal")
    private String cp;

    @Column(nullable = false)
    private String nom;

    public Ville() {}

    public Ville(String cp, String nom) {
        this.cp = cp;
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}