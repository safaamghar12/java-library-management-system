package main.java.com.library.service;

import main.java.com.library.exceptions.LivreNonTrouveException;
import main.java.com.library.exceptions.MembreNonTrouveException;
import main.java.com.library.model.Emprunt;
import main.java.com.library.model.Livre;
import main.java.com.library.model.Membre;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {

    List<Livre> livres= new ArrayList<>();
    List<Membre> membres =new ArrayList<>();
    List<Emprunt> emprunts =new ArrayList<>();

    public List<Livre> getLivres() {
        return livres;
    }

    public List<Membre> getMembres() {
        return membres;
    }

    public List<Emprunt> getEmprunts() {
        return emprunts;
    }

    public void ajouterLivre(Livre livre){
        livres.add(livre);
    }

    public void ajouterMembre(Membre membre){
        membres.add(membre);
    }

    public Livre rechercherLivreParISBN(String ISBN) throws LivreNonTrouveException {
        for(Livre livre: livres){
            if(livre.correspondA(ISBN)){
                return livre;
            }
        }

        throw new LivreNonTrouveException("Livre avec " + ISBN +" est introuvable.");
    }

    public Livre rechercherLivresParTitre(String titre) throws LivreNonTrouveException{

        for(Livre livre: livres){
            if(livre.correspondA(titre)){
                return livre;
            }
        }
        throw new LivreNonTrouveException("Le livre " + titre +" est introuvable.");
    }

    public Livre rechercherLivresParAuteur(String auteur) throws LivreNonTrouveException {
        for(Livre livre: livres){
            if(livre.correspondA(auteur)){
                return livre;
            }
        }
        throw new LivreNonTrouveException("Le livre  du " + auteur +" est introuvable.");
    }

    public Livre rechercherLivresParGenre(String genre) throws LivreNonTrouveException {
        for(Livre livre: livres){
            if(livre.correspondA(genre)){
                return livre;
            }
        }
        throw new LivreNonTrouveException("Le livre  du " + genre +" est introuvable.");
    }

    public void supprimerLivre(String ISBN){
        try {
            Livre livre=rechercherLivreParISBN(ISBN);
            livres.remove(livre);
        }catch (LivreNonTrouveException e){
            System.out.println("Erreur : " +e.getMessage());
        }
    }

    public Membre rechercherMembreParNumero(int numeroMembre) throws MembreNonTrouveException {
        for(Membre membre: membres){
            if (membre.correspondA(numeroMembre)){
                return membre;
            }
        }

        throw new MembreNonTrouveException("Membre est est introuvable.");
    }

    public void emprunterLivre(String ISBN,int numeroMembre){
        try {
            Livre livre = rechercherLivreParISBN(ISBN);
            Membre membre = rechercherMembreParNumero(numeroMembre);

        }catch (LivreNonTrouveException | MembreNonTrouveException e){
            System.out.println("Erreur : " + e.getMessage());
        }

    }
}
