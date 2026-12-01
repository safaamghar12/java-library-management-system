import main.java.com.library.enums.Genre;
import main.java.com.library.exceptions.LivreIndisponibleException;
import main.java.com.library.exceptions.LivreNonTrouveException;
import main.java.com.library.model.Livre;

public class TestEmpruntable {

    public static void main(String[] args) {

        Livre livre =  new Livre(
                "978-0134685991",
                "Effective Java",
                "Joshua Bloch",
                Genre.DOCUMENTAIRE,
                2018
        );

        // Test 1 : Création du livre
        System.out.println("Test 1 : Création Livre");
        System.out.println("Disponible : " + livre.estDisponible());

        // Test 2 : Premier emprunt
        System.out.println("\nTest 2 : Premier emprunt");
        try {
            livre.emprunter();
        }catch (LivreIndisponibleException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Disponible : " + livre.estDisponible());

        // Test 3 : Deuxième emprunt
        System.out.println("\nTest 3 : Deuxième emprunt");
        try {
            livre.emprunter();
        }catch (LivreIndisponibleException e){
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Disponible : " + livre.estDisponible());

        // Test 4 : Retour du livre
        System.out.println("\nTest 4 : Retour du livre");
        livre.retourner();
        System.out.println("Disponible : " + livre.estDisponible());

        // Test 5 : Deuxième retour
        System.out.println("\nTest 5 : Deuxième retour");
        livre.retourner();
        System.out.println("Disponible : " + livre.estDisponible());
    }
}
