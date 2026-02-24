package com.example.model.joined;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "managers")
public class Manager extends Employe {

    private String departement;
    private Integer effectifEquipe;
    private Double primeAnnuelle;

    // Constructeur vide exigé par JPA
    public Manager() {
        super();
    }

    public Manager(String nom, String prenom, String email, LocalDate dateEmbauche,
                   String departement, Integer effectifEquipe, Double primeAnnuelle) {
        super(nom, prenom, email, dateEmbauche);
        this.departement = departement;
        this.effectifEquipe = effectifEquipe;
        this.primeAnnuelle = primeAnnuelle;
    }

    // Méthodes d'accès

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public Integer getEffectifEquipe() {
        return effectifEquipe;
    }

    public void setEffectifEquipe(Integer effectifEquipe) {
        this.effectifEquipe = effectifEquipe;
    }

    public Double getPrimeAnnuelle() {
        return primeAnnuelle;
    }

    public void setPrimeAnnuelle(Double primeAnnuelle) {
        this.primeAnnuelle = primeAnnuelle;
    }

    @Override
    public String toString() {
        return String.format(
                "Manager [ID=%d, Nom=%s, Prenom=%s, Email=%s, DateEmbauche=%s, Departement=%s, Equipe=%d personnes, Prime=%.2f]",
                getId(),
                getNom(),
                getPrenom(),
                getEmail(),
                getDateEmbauche(),
                departement,
                effectifEquipe,
                primeAnnuelle
        );
    }
}