import main.java.com.library.enums.Genre;
import main.java.com.library.exceptions.LivreIndisponibleException;
import main.java.com.library.exceptions.LivreNonTrouveException;
import main.java.com.library.exceptions.MembreNonTrouveException;
import main.java.com.library.model.Emprunt;
import main.java.com.library.model.Livre;
import main.java.com.library.model.Membre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestRecherchable {

    private List<Livre> livres = new ArrayList<>();
    private List<Membre> membres = new ArrayList<>();

    // =====  DATA DES LIVRES =====
    public void initialiserLivres() {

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

        livres.add(livre1);
        livres.add(livre2);
        livres.add(livre3);
    }

    // =====  DATA DES MEMBRES =====
    public void initialiserMembres() {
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
        membres.add(membre1);
        membres.add(membre2);
    }

    public Livre chercherLivre(String critere)
            throws LivreNonTrouveException {

        for (Livre livre : livres) {

            if (livre.correspondA(critere)) {
                return livre;
            }
        }

        throw new LivreNonTrouveException(
                "Le livre " + critere + " est introuvable."
        );
    }
    public Membre chercherMembre(String critere)
            throws MembreNonTrouveException {

        for (Membre membre:membres) {

            if (membre.correspondA(critere)) {
                return membre;
            }
        }

        throw new MembreNonTrouveException(
                "Le membre " + critere + " est introuvable."
        );
    }


    public static void main(String[] args) {

        TestRecherchable test = new TestRecherchable();

        // Initialiser la liste des livres
        test.initialiserLivres();

        // Initialiser la liste des members
        test.initialiserMembres();

        // test LivreNonTrouveException
        try {

            Livre livre = test.chercherLivre("Alber Camus");

            System.out.println(livre);

        } catch (LivreNonTrouveException e) {

            System.out.println("Erreur : " + e.getMessage());

        }

        // test MembreNonTrouveException
        try {

            Membre membre=test.chercherMembre("El Fassi");

            System.out.println(membre);

        } catch (MembreNonTrouveException e) {

            System.out.println("Erreur : " + e.getMessage());

        }

        try {

            Membre membre=test.chercherMembre("E Fassi");

            System.out.println(membre);

        } catch (MembreNonTrouveException e) {

            System.out.println("Erreur : " + e.getMessage());

        }



    }
}
