public class DeadlockDemo {

    static final Object lockA = new Object();
    static final Object lockB = new Object();
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread 1: Locked A");
                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("Thread 1: Waiting for B...");
                synchronized (lockB) {
                    System.out.println("Thread 1: Locked B");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Thread 2: Locked B");
                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("Thread 2: Waiting for A...");
                synchronized (lockA) {
                    System.out.println("Thread 2: Locked A");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
