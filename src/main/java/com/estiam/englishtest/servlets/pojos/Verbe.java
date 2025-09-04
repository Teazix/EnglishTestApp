package com.estiam.englishtest.servlets.pojos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "verbe")
public class Verbe implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String baseVerbale;

    @Column(nullable = false)
    private String preterit;

    @Column(nullable = false)
    private String participePasse;

    private String traduction;

    public Verbe() {
    }

    public Verbe(String baseVerbale, String preterit, String participePasse, String traduction) {
        this.baseVerbale = baseVerbale;
        this.preterit = preterit;
        this.participePasse = participePasse;
        this.traduction = traduction;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBaseVerbale() {
        return baseVerbale;
    }

    public void setBaseVerbale(String baseVerbale) {
        this.baseVerbale = baseVerbale;
    }

    public String getPreterit() {
        return preterit;
    }

    public void setPreterit(String preterit) {
        this.preterit = preterit;
    }

    public String getParticipePasse() {
        return participePasse;
    }

    public void setParticipePasse(String participePasse) {
        this.participePasse = participePasse;
    }

    public String getTraduction() {
        return traduction;
    }

    public void setTraduction(String traduction) {
        this.traduction = traduction;
    }
}