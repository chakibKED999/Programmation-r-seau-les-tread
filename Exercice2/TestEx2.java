public class TestEx2 {
    public static void main(String[] args) throws InterruptedException {
        Thread tA = new Thread(new ThreadA());
        ThreadB tB = new ThreadB();

        tA.start();
        tB.start();

        tA.join();
        tB.join();
    }
}
