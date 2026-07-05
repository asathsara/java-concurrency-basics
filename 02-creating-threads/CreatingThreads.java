// MODULE 02 — Creating Threads
// Demonstrates 3 ways to create and start threads in Java.

public class CreatingThreads {

    //  Approach 1: Extend the Thread class 
    static class MyThread extends Thread {
        MyThread(String name) {
            super(name); // set custom thread name
        }

        @Override
        public void run() {
            System.out.printf("[Approach 1 - extend Thread]   name=%-20s id=%d%n",
                    Thread.currentThread().getName(),
                    Thread.currentThread().threadId());
            try {
                Thread.sleep(100); // brief pause to show concurrency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore interrupted status
            }
        }
    }

    // Approach 2: Implement the Runnable interface 
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.printf("[Approach 2 - implement Runnable] name=%-20s id=%d%n",
                    Thread.currentThread().getName(),
                    Thread.currentThread().threadId());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Creating Threads — 3 Approaches ===\n");

        // Approach 1: extend Thread
        // The thread IS-A Thread; tightly coupled to Thread class.
        Thread t1 = new MyThread("ExtendThread-Worker");
        t1.start(); // schedules the thread with the OS
        t1.join();  // main waits for t1 to finish before continuing

        // Approach 2: implement Runnable 
        // Separates the task (Runnable) from the thread mechanism.
        // Preferred: Java allows only single inheritance, so using
        // Runnable keeps the class free to extend something else.
        Runnable task = new MyRunnable();
        Thread t2 = new Thread(task, "RunnableImpl-Worker");
        t2.start();
        t2.join();

        // Approach 3: Runnable as a lambda
        // Runnable is a @FunctionalInterface — one abstract method.
        // Lambda is the most concise form; identical to Approach 2
        // under the hood but far less boilerplate.
        Thread t3 = new Thread(() -> {
            System.out.printf("[Approach 3 - lambda Runnable]    name=%-20s id=%d%n",
                    Thread.currentThread().getName(),
                    Thread.currentThread().threadId());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Lambda-Worker");
        t3.start();
        t3.join();

        System.out.println("\n=== All threads finished. Main thread: "
                + Thread.currentThread().getName() + " ===");
    }
}
