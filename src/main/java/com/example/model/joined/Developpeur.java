package com.example.model.joined;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "developpeurs")
public class Developpeur extends Employe {

    private String technologiePrincipale;
    private String domaineExpertise;
    private Integer experienceEnAnnees;

    // Obligatoire pour JPA
    public Developpeur() {
        super();
    }

    public Developpeur(String nom, String prenom, String email, LocalDate dateEmbauche,
                       String technologiePrincipale, String domaineExpertise, Integer experienceEnAnnees) {
        super(nom, prenom, email, dateEmbauche);
        this.technologiePrincipale = technologiePrincipale;
        this.domaineExpertise = domaineExpertise;
        this.experienceEnAnnees = experienceEnAnnees;
    }

    // Accesseurs

    public String getTechnologiePrincipale() {
        return technologiePrincipale;
    }

    public void setTechnologiePrincipale(String technologiePrincipale) {
        this.technologiePrincipale = technologiePrincipale;
    }

    public String getDomaineExpertise() {
        return domaineExpertise;
    }

    public void setDomaineExpertise(String domaineExpertise) {
        this.domaineExpertise = domaineExpertise;
    }

    public Integer getExperienceEnAnnees() {
        return experienceEnAnnees;
    }

    public void setExperienceEnAnnees(Integer experienceEnAnnees) {
        this.experienceEnAnnees = experienceEnAnnees;
    }

    @Override
    public String toString() {
        return String.format(
                "Developpeur [ID=%d, Nom=%s, Prenom=%s, Email=%s, DateEmbauche=%s, Technologie=%s, Expertise=%s, Experience=%d ans]",
                getId(),
                getNom(),
                getPrenom(),
                getEmail(),
                getDateEmbauche(),
                technologiePrincipale,
                domaineExpertise,
                experienceEnAnnees
        );
    }
}