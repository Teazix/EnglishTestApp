package com.estiam.englishtest.servlets.pojos;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "question")
public class Question implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idPartie")
    private Partie partie;

    @ManyToOne
    @JoinColumn(name = "idVerbe")
    private Verbe verbe;

    @Column(nullable = false)
    private String reponsePreterit;

    @Column(nullable = false)
    private String reponseParticipePasse;

    @Column(nullable = false)
    private LocalDateTime dateEnvoi;

    @Column(nullable = false)
    private LocalDateTime dateReponse;

    public Question() {}

    public Question(Partie partie, Verbe verbe, String reponsePreterit, String reponseParticipePasse, LocalDateTime dateEnvoi, LocalDateTime dateReponse) {
        this.partie = partie;
        this.verbe = verbe;
        this.reponsePreterit = reponsePreterit;
        this.reponseParticipePasse = reponseParticipePasse;
        this.dateEnvoi = dateEnvoi;
        this.dateReponse = dateReponse;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateReponse(LocalDateTime dateReponse) {
        this.dateReponse = dateReponse;
    }

    public void setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
    }

    public void setReponseParticipePasse(String reponseParticipePasse) {
        this.reponseParticipePasse = reponseParticipePasse;
    }

    public void setReponsePreterit(String reponsePreterit) {
        this.reponsePreterit = reponsePreterit;
    }

    public void setVerbe(Verbe verbe) {
        this.verbe = verbe;
    }

    public void setPartie(Partie partie) {
        this.partie = partie;
    }

    public Long getId() {
        return id;
    }

    public Partie getPartie() {
        return partie;
    }

    public Verbe getVerbe() {
        return verbe;
    }

    public String getReponsePreterit() {
        return reponsePreterit;
    }

    public String getReponseParticipePasse() {
        return reponseParticipePasse;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public LocalDateTime getDateReponse() {
        return dateReponse;
    }
}