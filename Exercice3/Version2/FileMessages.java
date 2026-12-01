import java.util.Vector;

/**
 * File de messages partagée (Version 2 : Producteur et Consommateur implémentent Runnable).
 * Synchronisée via synchronized, wait() et notify() sur un Vector borné.
 */
public class FileMessages {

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
        notify();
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
        notify();
        return message;
    }
}
