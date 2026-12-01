public class ThreadDemo extends Thread {
    private Thread t;
    private String threadName;
    private PrintDemo PD;

    public ThreadDemo(String name, PrintDemo pd) {
        threadName = name;
        PD = pd;
    }

    // Étape 6 : synchronisation sur l'objet partagé PD pour un affichage séquentiel (non mélangé)
    @Override
    public void run() {
        synchronized (PD) {
            System.out.println("--- " + threadName.trim() + " ---");
            PD.printCount();
            System.out.println("Thread " + threadName + "exiting.");
        }
    }

    @Override
    public void start() {
        System.out.println("Starting " + threadName);
        if (t == null) {
            t = new Thread(this, threadName);
            t.start();
        }
    }
}
