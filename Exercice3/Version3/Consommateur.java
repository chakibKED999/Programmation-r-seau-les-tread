/**
 * Version 3 (N Files - X Producteurs - Y Consommateurs) :
 * Le consommateur ignore à l'avance combien de messages lui seront destinés ;
 * il lit en boucle jusqu'à recevoir la sentinelle FileMessages.FIN.
 */
public class Consommateur implements Runnable {

    private final FileMessages file;
    private final int delai;

    public Consommateur(FileMessages file, int delai) {
        this.file = file;
        this.delai = delai;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String message = file.retirer();
                if (FileMessages.FIN.equals(message)) {
                    break; // Sentinelle reçue : fin propre du consommateur
                }
                Thread.sleep(delai);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
