package main.java.com.library.model;

import main.java.com.library.enums.Genre;
import main.java.com.library.exceptions.LivreIndisponibleException;
import main.java.com.library.interfaces.Empruntable;
import main.java.com.library.interfaces.Recherchable;

import java.util.Objects;

public class Livre implements Empruntable, Recherchable {

    private final String ISBN;
    private String titre;
    private String auteur;
    private Genre genre;
    private int anneePublication;
    private boolean disponibe;

    public Livre(String ISBN,
                 String titre,
                 String auteur,
                 Genre genre,
                 int anneePublication) {
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
        this.genre = genre;
        this.anneePublication = anneePublication;
        this.disponibe =true;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public boolean isdisponibe() {
        return disponibe;
    }

    public void setdisponibe(boolean disponibe) {
        this.disponibe = disponibe;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "ISBN='" + ISBN + '\'' +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", genre=" + genre +
                ", anneePublication=" + anneePublication +
                ", disponibe=" + disponibe +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return ISBN.equals(livre.ISBN);
    }

    @Override
    public int hashCode() {
        return ISBN.hashCode();
    }

    @Override
    public boolean estDisponible() {
        return isdisponibe();
    }

    @Override
    public void emprunter() throws LivreIndisponibleException {

        if(isdisponibe()){
            setdisponibe(false);
        } else {
            throw new LivreIndisponibleException(  "Le livre " + getTitre() + " n'est pas disponible.");
        }
    }

    @Override
    public void retourner() {
        if(!isdisponibe()){
            setdisponibe(true);
        }else {
            System.out.println("Ce livre est déjà disponible !");
        }

    }

    @Override
    public boolean correspondA(String critere) {
        return titre.equalsIgnoreCase(critere)
                || auteur.equalsIgnoreCase(critere);
    }
}
