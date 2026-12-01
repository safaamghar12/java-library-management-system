package main.java.com.library;


import main.java.com.library.enums.Genre;
import main.java.com.library.model.Emprunt;
import main.java.com.library.model.Livre;
import main.java.com.library.model.Membre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // =====  DATA DES LIVRES =====
        Livre livre1 = new Livre(
                "978-0134685991",
                "Effective Java",
                "Joshua Bloch",
                Genre.DOCUMENTAIRE,
                2018
        );

        Livre livre2 = new Livre(
                "978-0596009205",
                "Head First Java",
                "Kathy Sierra",
                Genre.DOCUMENTAIRE,
                2005
        );

        Livre livre3 = new Livre(
                "978-2070360024",
                "L'Etranger",
                "Albert Camus",
                Genre.ROMAN,
                1942
        );

        List<Livre> livres = new ArrayList<>();
        livres.add(livre1);
        livres.add(livre2);
        livres.add(livre3);

        // ===== DATA DES MEMBRES =====

        Membre membre1 = new Membre(
                1,
                "Amrani",
                "Sara",
                "sara@gmail.com",
                LocalDate.now().minusDays(30)
        );

        Membre membre2 = new Membre(
                2,
                "El Fassi",
                "Youssef",
                "youssef@gmail.com",
                LocalDate.now()
        );
        List<Membre> membres = new ArrayList<>();
        membres.add(membre1);
        membres.add(membre2);

        // =====  DATA DES EMPRUNTS =====

        Emprunt emprunt1 = new Emprunt(
                1,
                livre1,
                membre1,
                LocalDate.now()
        );

        Emprunt emprunt2 = new Emprunt(
                2,
                livre2,
                membre2,
                LocalDate.now().minusDays(20)
        );

        Emprunt emprunt3 = new Emprunt(
                3,
                livre3,
                membre1,
                LocalDate.now().minusDays(5)
        );


        // ===== AFFICHAGE DES LIVRES =====

        System.out.println("===== LISTE DES LIVRES =====");

        for(Livre livre: livres){
            System.out.println(livre);
        }

        // ===== AFFICHAGE DES MEMBRES =====

        System.out.println("===== LISTE DES MEMBRES =====");

        for(Membre membre: membres){
            System.out.println(membre);
        }

        // ===== AFFICHAGE DES EMPRUNTS =====

        System.out.println("===== LISTE DES EMPRUNTS =====");

        System.out.println(emprunt1);
        System.out.println(emprunt2);
        System.out.println(emprunt3);

        System.out.println("jour retard emprunt 2 : " +emprunt2.jourRetard());
        emprunt2.retour();
        System.out.println(emprunt2);
        emprunt3.retour();
        System.out.println(emprunt3);
        System.out.println("jour retard emprunt 3 : " + emprunt3.jourRetard());
        try {
            emprunt3.retour();
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }

        System.out.println("jour retard emprunt 3 : " + emprunt3.jourRetard());

        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(livre3);

    }
}