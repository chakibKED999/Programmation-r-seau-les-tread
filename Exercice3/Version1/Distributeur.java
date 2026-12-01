/**
 * Classe principale simulant l'interaction Producteur / Consommateur (Version 1 : héritage de Thread).
 * Le producteur est plus rapide (100 ms) que le consommateur (300 ms) et la file a une capacité de 3 :
 * le producteur doit donc s'arrêter par moments en attendant que le consommateur vide la file.
 */
public class Distributeur {

    public static void main(String[] args) throws InterruptedException {
        int nombreMessages = 8;
        FileMessages file = new FileMessages("File", 3); // File partagée de capacité maximale 3

        Producteur producteur = new Producteur("Producteur", file, nombreMessages, 100);
        Consommateur consommateur = new Consommateur("Consommateur", file, nombreMessages, 300);

        producteur.start();
        consommateur.start();

        // On attend la fin des deux threads avant d'afficher la fin de la simulation
        producteur.join();
        consommateur.join();

        System.out.println("Simulation terminee.");
    }
}
