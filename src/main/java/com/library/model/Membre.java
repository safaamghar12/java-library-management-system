package main.java.com.library.model;

import main.java.com.library.interfaces.Recherchable;

import java.time.LocalDate;
import java.util.Objects;

public class Membre implements Recherchable {

    private final int numMembre;
    private String nom, prenom;
    private String email;
    private LocalDate dateInscription;

    public Membre(int numMembre, String nom, String prenom, String email, LocalDate dateInscription) {
        this.numMembre = numMembre;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateInscription = dateInscription;
    }

    public int getNumMembre() {
        return numMembre;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    @Override
    public String toString() {
        return "Membre{" +
                "numMembre=" + numMembre +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", dateInscription=" + dateInscription +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Membre membre = (Membre) o;
        return numMembre == membre.numMembre;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numMembre);
    }

    @Override
    public boolean correspondA(String critere) {
        return nom.equalsIgnoreCase(critere)
                || prenom.equalsIgnoreCase(critere)
                || email.equalsIgnoreCase(critere);
    }

    public boolean correspondA(int critere) {
        return numMembre == critere;
    }

}
