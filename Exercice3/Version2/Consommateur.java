/**
 * Version 2 : Consommateur implémente l'interface Runnable.
 * Il est exécuté plus lentement (délai supérieur) que le producteur.
 */
public class Consommateur implements Runnable {

    private final FileMessages file;
    private final int nombreMessages;
    private final int delai;

    public Consommateur(FileMessages file, int nombreMessages, int delai) {
        this.file = file;
        this.nombreMessages = nombreMessages;
        this.delai = delai;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= nombreMessages; i++) {
                file.retirer();
                Thread.sleep(delai);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
