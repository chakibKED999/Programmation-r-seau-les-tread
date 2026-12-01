/**
 * Version 3 : « N Files - X Producteurs - Y Consommateurs ».
 *
 * Usage : java Distributeur [N X Y]   (valeurs par défaut : N=2, X=3, Y=2)
 * Règle de répartition :
 *   - Le producteur p écrit dans la file (p % N).
 *   - Le consommateur c lit dans la file (c % N).
 */
public class Distributeur {

    public static void main(String[] args) throws InterruptedException {
        int n = 2, x = 3, y = 2; // N files, X producteurs, Y consommateurs
        if (args.length == 3) {
            n = Integer.parseInt(args[0]);
            x = Integer.parseInt(args[1]);
            y = Integer.parseInt(args[2]);
        } else if (args.length != 0) {
            System.out.println("Usage : java Distributeur [N X Y]");
            return;
        }

        // Chaque file doit posséder au moins un consommateur pour éviter qu'un producteur ne reste bloqué indéfiniment
        if (n < 1 || x < 1 || y < n) {
            System.out.println("Paramètres invalides : il faut N >= 1, X >= 1 et Y >= N.");
            return;
        }

        int messagesParProducteur = 5;
        int capaciteFile = 3;

        System.out.println("=== Simulation : " + n + " File(s), " + x + " Producteur(s), " + y + " Consommateur(s) ===");

        FileMessages[] files = new FileMessages[n];
        for (int i = 0; i < n; i++) {
            files[i] = new FileMessages("File" + i, capaciteFile);
        }

        Thread[] producteurs = new Thread[x];
        for (int p = 0; p < x; p++) {
            producteurs[p] = new Thread(new Producteur(files[p % n], messagesParProducteur, 100), "P" + p);
        }

        Thread[] consommateurs = new Thread[y];
        for (int c = 0; c < y; c++) {
            consommateurs[c] = new Thread(new Consommateur(files[c % n], 250), "C" + c);
        }

        for (Thread t : producteurs) {
            t.start();
        }
        for (Thread t : consommateurs) {
            t.start();
        }

        // 1) Attendre la fin de tous les producteurs
        for (Thread t : producteurs) {
            t.join();
        }

        // 2) Déposer une sentinelle FIN par consommateur dans sa file respective
        for (int c = 0; c < y; c++) {
            files[c % n].deposer(FileMessages.FIN);
        }

        // 3) Attendre la fin de tous les consommateurs
        for (Thread t : consommateurs) {
            t.join();
        }

        System.out.println("Simulation terminee.");
    }
}
