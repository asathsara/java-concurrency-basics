// Two common ways to create a thread.
public class CreatingThreads {

    static class MyThread extends Thread {
        public void run() {
            System.out.println("Thread class is running");
        }
    }

    static class MyTask implements Runnable {
        public void run() {
            System.out.println("Runnable is running");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new MyThread();
        Thread t2 = new Thread(new MyTask());

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}

// Output:
// Thread class is running
// Runnable is running

