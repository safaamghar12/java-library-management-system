package main.java.com.library.model;

import main.java.com.library.enums.StatutEmprunt;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {

    private final int id;
    private Livre livre;
    private Membre membre;
    private final LocalDate dateEmprunt,
            dateRetourPrevue;
    private LocalDate dateRetourReelle;
    private StatutEmprunt statut;

    public Emprunt(int id, Livre livre,
                   Membre membre,
                   LocalDate dateEmprunt) {

        this.id = id;
        this.livre = livre;
        this.membre = membre;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue =dateEmprunt.plusDays(14) ;
        this.dateRetourReelle=null;
        this.statut=StatutEmprunt.EN_COURS;
        this.livre.emprunter();
    }
    public Emprunt(int id,
                   Livre livre,
                   Membre membre
                   )
    {
        this.id = id;
        this.livre = livre;
        this.membre = membre;
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue =dateEmprunt.plusDays(14) ;
        this.dateRetourReelle=null;
        this.statut=StatutEmprunt.EN_COURS;
        this.livre.emprunter();
    }

    public int getId() {
        return id;
    }

    public Livre getLivre() {
        return livre;
    }

    public Membre getMembre() {
        return membre;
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
        this.livre.setdisponibe(true);
    }

    public StatutEmprunt getStatut() {
        actualiserStatut();
        return statut;
    }

    public long jourRetard(){
        LocalDate dateReference;

        if (dateRetourReelle != null) {
            dateReference = dateRetourReelle;
        } else {
            dateReference = LocalDate.now();
        }

        if (!dateReference.isAfter(dateRetourPrevue)) {
            return 0;
        }

        return ChronoUnit.DAYS.between(
                dateRetourPrevue,
                dateReference
        );
    }

    private void actualiserStatut() {

        if (dateRetourReelle != null) {
            this.statut = StatutEmprunt.RETOURNE;
        }
        else if (LocalDate.now().isAfter(dateRetourPrevue)) {
            this.statut = StatutEmprunt.RETARDE;
        }
        else {
            this.statut = StatutEmprunt.EN_COURS;
        }
    }

    public void retour() {
        if (dateRetourReelle != null) {
            throw new IllegalStateException(
                    "Ce livre a déjà été retourné."
            );
        }

        this.dateRetourReelle = LocalDate.now();
        this.statut = StatutEmprunt.RETOURNE;
        this.livre.retourner();
    }


    @Override
    public String toString() {
        return "Emprunt{" +
                "id=" + id +
                ", livre=" + livre.getTitre() +
                ", membre=" + membre.getNom() +" "+membre.getPrenom() +
                ", dateEmprunt=" + dateEmprunt +
                ", dateRetourPrevue=" + dateRetourPrevue +
                ", dateRetourReelle=" + dateRetourReelle +
                ", statut=" + getStatut() +
                '}';
    }


}
