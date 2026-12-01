import java.util.Vector;

/**
 * File de messages partagée pour l'architecture « N Files - X Producteurs - Y Consommateurs ».
 *
 * Différence clé avec V1/V2 : comme plusieurs producteurs ET plusieurs consommateurs
 * peuvent attendre simultanément sur la même file, on utilise notifyAll() au lieu
 * de notify() afin d'éviter qu'un réveil ne touche un thread de la même catégorie
 * (ce qui provoquerait un interblocage / deadlock).
 */
public class FileMessages {

    /** Message sentinelle (« pilule empoisonnée ») signalant aux consommateurs la fin de la production. */
    public static final String FIN = "FIN";

    private final Vector<String> messages = new Vector<String>();
    private final String nom;
    private final int tailleMax;

    public FileMessages(String nom, int tailleMax) {
        this.nom = nom;
        this.tailleMax = tailleMax;
    }

    /** Dépose un message ; attend tant que la file est pleine. */
    public synchronized void deposer(String message) throws InterruptedException {
        String qui = Thread.currentThread().getName();
        while (messages.size() == tailleMax) {
            System.out.println("      " + qui + " : " + nom + " pleine, j'attends...");
            wait();
        }
        messages.add(message);
        System.out.println(qui + " depose : " + message + "   [" + nom + " " + messages.size() + "/" + tailleMax + "]");
        notifyAll(); // Indispensable avec plusieurs producteurs / consommateurs
    }

    /** Retire le plus ancien message ; attend tant que la file est vide. */
    public synchronized String retirer() throws InterruptedException {
        String qui = Thread.currentThread().getName();
        while (messages.isEmpty()) {
            System.out.println("      " + qui + " : " + nom + " vide, j'attends...");
            wait();
        }
        String message = messages.remove(0);
        System.out.println("            " + qui + " lit    : " + message + "   [" + nom + " " + messages.size() + "/" + tailleMax + "]");
        notifyAll(); // Indispensable avec plusieurs producteurs / consommateurs
        return message;
    }
}
