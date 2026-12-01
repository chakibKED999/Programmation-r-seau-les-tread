public class ThreadB extends Thread {
    @Override
    public void run() {
        synchronized (System.out) {
            try {
                System.out.println("Affichage du thread B :");
                Thread.sleep(100);
                for (int i = 2; i <= 6; i++) {
                    System.out.println(i + "ème ligne du thread B");
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                System.out.println("Thread B interrompu.");
                Thread.currentThread().interrupt();
            }
        }
    }
}
