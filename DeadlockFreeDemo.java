public class DeadlockFreeDemo {
    static final Object lockA = new Object();
    static final Object lockB = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread 1: Locked A");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (lockB) {
                    System.out.println("Thread 1: Locked B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread 2: Locked A");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (lockB) {
                    System.out.println("Thread 2: Locked B");
                }
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {}

        System.out.println("Program finished successfully");
    }
}
