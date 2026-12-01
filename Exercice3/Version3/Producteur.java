/**
 * Version 3 (N Files - X Producteurs - Y Consommateurs) :
 * Chaque producteur implémente Runnable et dépose ses messages dans la file qui lui est attribuée.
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
        String nom = Thread.currentThread().getName();
        try {
            for (int i = 1; i <= nombreMessages; i++) {
                file.deposer("Msg " + i + " de " + nom);
                Thread.sleep(delai);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
