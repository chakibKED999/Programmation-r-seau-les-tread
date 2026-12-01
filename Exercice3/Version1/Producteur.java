/**
 * Version 1 : la classe Producteur dérive de la classe Thread.
 * Son rôle est de créer un ensemble de messages et de les déposer
 * dans la file partagée à un rythme régulier.
 */
public class Producteur extends Thread {

    /** Référence vers la file de messages unique partagée avec le consommateur. */
    private final FileMessages file;

    /** Nombre total de messages à produire durant la simulation. */
    private final int nombreMessages;

    /** Temps d'attente (en ms) entre deux productions (plus court que celui du consommateur). */
    private final int delai;

    /**
     * Initialise un producteur.
     *
     * @param nom            nom du thread producteur
     * @param file           file partagée où déposer les messages
     * @param nombreMessages nombre de messages à générer
     * @param delai          pause en millisecondes entre deux dépôts
     */
    public Producteur(String nom, FileMessages file, int nombreMessages, int delai) {
        super(nom); // Donne un nom lisible au Thread via le constructeur de la super-classe
        this.file = file;
        this.nombreMessages = nombreMessages;
        this.delai = delai;
    }

    /**
     * Corps d'exécution du thread producteur :
     * génère les messages numérotés de 1 à nombreMessages et les dépose dans la file.
     * Si la file atteint tailleMax, file.deposer() bloque ce thread jusqu'à libération.
     */
    @Override
    public void run() {
        try {
            for (int i = 1; i <= nombreMessages; i++) {
                // Création et dépôt du message dans la file partagée
                file.deposer("Message " + i);
                // Pause simulée entre deux productions
                Thread.sleep(delai);
            }
        } catch (InterruptedException e) {
            // Restaure le statut d'interruption si le thread est interrompu pendant sleep() ou wait()
            Thread.currentThread().interrupt();
        }
    }
}
