import java.util.Vector;

/**
 * Représente la file de messages partagée entre le Producteur et le Consommateur.
 * Utilise un Vector borné par une capacité maximale (tailleMax) et synchronise
 * les accès concurrents avec synchronized, wait() et notify().
 */
public class FileMessages {

    /** Structure de stockage thread-safe imposée par l'énoncé (java.util.Vector). */
    private final Vector<String> messages = new Vector<String>();

    /** Nom de la file pour l'affichage. */
    private final String nom;

    /** Capacité maximale de la file avant blocage du producteur. */
    private final int tailleMax;

    /**
     * Construit une file de messages bornée.
     *
     * @param nom       nom affiché dans les traces
     * @param tailleMax nombre maximal de messages en attente
     */
    public FileMessages(String nom, int tailleMax) {
        this.nom = nom;
        this.tailleMax = tailleMax;
    }

    /**
     * Dépose un message dans la file.
     * Si la file est pleine, le producteur s'endort avec wait() en libérant le verrou
     * jusqu'à ce que le consommateur libère une place et appelle notify().
     *
     * @param message message à ajouter
     * @throws InterruptedException si le thread est interrompu pendant l'attente
     */
    public synchronized void deposer(String message) throws InterruptedException {
        String qui = Thread.currentThread().getName();

        // Toujours tester la condition dans un while (et non un if) pour re-vérifier au réveil
        while (messages.size() == tailleMax) {
            System.out.println("      " + qui + " : " + nom + " pleine, j'attends...");
            wait(); // Libère le moniteur de FileMessages et met le thread en attente
        }

        messages.add(message);
        System.out.println(qui + " depose : " + message + "   [" + nom + " " + messages.size() + "/" + tailleMax + "]");

        // Réveille le consommateur s'il attendait sur une file vide
        notify();
    }

    /**
     * Retire et retourne le message le plus ancien de la file (FIFO).
     * Si la file est vide, le consommateur s'endort avec wait() jusqu'au prochain dépôt.
     *
     * @return le message retiré
     * @throws InterruptedException si le thread est interrompu pendant l'attente
     */
    public synchronized String retirer() throws InterruptedException {
        String qui = Thread.currentThread().getName();

        while (messages.isEmpty()) {
            System.out.println("      " + qui + " : " + nom + " vide, j'attends...");
            wait(); // Libère le moniteur de FileMessages et attend qu'un message soit déposé
        }

        String message = messages.remove(0);
        System.out.println("            " + qui + " lit    : " + message + "   [" + nom + " " + messages.size() + "/" + tailleMax + "]");

        // Réveille le producteur s'il attendait que la file se libère
        notify();
        return message;
    }
}
