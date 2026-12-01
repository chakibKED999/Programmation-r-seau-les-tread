public class ThreadA implements Runnable {
    @Override
    public void run() {
        synchronized (System.out) {
            try {
                System.out.println("Affichage du thread A :");
                Thread.sleep(100);
                for (int i = 2; i <= 6; i++) {
                    System.out.println(i + "ème ligne du thread A");
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                System.out.println("Thread A interrompu.");
                Thread.currentThread().interrupt();
            }
        }
    }
}
