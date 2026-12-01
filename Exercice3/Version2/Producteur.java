/**
 * Version 2 : Producteur implémente l'interface Runnable.
 * Il définit la tâche de production sans hériter de la classe Thread,
 * ce qui laisse la classe libre d'hériter d'une autre classe si nécessaire.
 */
public class Producteur implements Runnable {

    private final FileMessages file;
    private final int nombreMessages;
    private final int delai;

    public Producteur(FileMessages file, int nombreMessages, int delai) {
        this.file = file;
        this.nombreMessages = nombreMessages;
        this.delai = delai;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= nombreMessages; i++) {
                file.deposer("Message " + i);
                Thread.sleep(delai);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
