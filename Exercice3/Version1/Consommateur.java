/**
 * Version 1 : la classe Consommateur dérive de la classe Thread.
 * Il est volontairement plus lent ("feignant") que le producteur :
 * son délai de traitement étant plus élevé, la file finit par se remplir
 * et oblige le producteur à patienter.
 */
public class Consommateur extends Thread {

    /** Référence vers la file de messages unique partagée avec le producteur. */
    private final FileMessages file;

    /** Nombre total de messages à lire et afficher. */
    private final int nombreMessages;

    /** Temps de traitement (en ms) entre deux lectures (plus long que le producteur). */
    private final int delai;

    /**
     * Initialise un consommateur.
     *
     * @param nom            nom du thread consommateur
     * @param file           file partagée d'où extraire les messages
     * @param nombreMessages nombre de messages à consommer
     * @param delai          temps de pause en millisecondes après chaque lecture
     */
    public Consommateur(String nom, FileMessages file, int nombreMessages, int delai) {
        super(nom); // Nomme le thread via Thread(String name)
        this.file = file;
        this.nombreMessages = nombreMessages;
        this.delai = delai;
    }

    /**
     * Corps d'exécution du thread consommateur :
     * retire les messages un par un (en attendant s'il n'y en a pas) et les affiche,
     * puis marque une pause plus longue simulant un traitement lent.
     */
    @Override
    public void run() {
        try {
            for (int i = 1; i <= nombreMessages; i++) {
                // Lecture (bloquante si la file est vide) et affichage du message
                String message = file.retirer();
                if (message != null) {
                    // Pause simulant le consommateur "feignant"
                    Thread.sleep(delai);
                }
            }
        } catch (InterruptedException e) {
            // Rétablit le drapeau d'interruption en cas d'arrêt forcé
            Thread.currentThread().interrupt();
        }
    }
}
