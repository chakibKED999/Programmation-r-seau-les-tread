/**
 * Classe principale (Version 2 : interface Runnable).
 * Les objets Thread sont créés explicitement en leur passant les tâches Runnable.
 */
public class Distributeur {

    public static void main(String[] args) throws InterruptedException {
        int nombreMessages = 8;
        FileMessages file = new FileMessages("File", 3);

        // Création des threads à partir des implémentations de Runnable
        Thread tp = new Thread(new Producteur(file, nombreMessages, 100), "Producteur");
        Thread tc = new Thread(new Consommateur(file, nombreMessages, 300), "Consommateur");

        tp.start();
        tc.start();

        tp.join();
        tc.join();

        System.out.println("Simulation terminee.");
    }
}
