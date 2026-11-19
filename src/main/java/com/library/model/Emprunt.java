package main.java.com.library.model;

import main.java.com.library.enums.StatutEmprunt;

import java.time.LocalDate;
import java.time.Period;

public class Emprunt {

    private final int id;
    private Livre livre;
    private Membre membre;
    private final LocalDate dateEmprunt,
            dateRetourPrevue;
    private LocalDate dateRetourReelle=null;
    private StatutEmprunt statut;

    public Emprunt(int id, Livre livre,
                   Membre membre,
                   LocalDate dateEmprunt) {
        this.id = id;
        this.livre = livre;
        this.membre = membre;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue =dateEmprunt.plusDays(14) ;
        this.statut=StatutEmprunt.EN_COURS;
    }

    public int getId() {
        return id;
    }

    public Livre getLivre() {
        return livre;
    }

    public void setLivre(Livre livre) {
        this.livre = livre;
    }

    public Membre getMembre() {
        return membre;
    }

    public void setMembre(Membre membre) {
        this.membre = membre;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public LocalDate getDateRetourReelle() {
        return dateRetourReelle;
    }

    public void setDateRetourReelle(LocalDate dateRetourReelle) {
        this.dateRetourReelle = dateRetourReelle;
    }

    public StatutEmprunt getStatut() {
        return statut;
    }

    public void setStatut(StatutEmprunt statut) {
        this.statut = statut;
    }

//    public int jourRetard(){
//        Period period;
//        int intDay=period.getDays(dateRetourReelle,dateRetourPrevue);
//        return intDay;
//    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "id=" + id +
                ", livre=" + livre +
                ", membre=" + membre +
                ", dateEmprunt=" + dateEmprunt +
                ", dateRetourPrevue=" + dateRetourPrevue +
                ", dateRetourReelle=" + dateRetourReelle +
                ", statut=" + statut +
                '}';
    }


}
