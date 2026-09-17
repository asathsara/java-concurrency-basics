// Compare start() with run().
public class StartVsRun extends Thread {

    public void run() {

        System.out.println("Running on: "
                + Thread.currentThread().getName()
    );
    }

    public static void main(String[] args) throws InterruptedException {
        
        StartVsRun t1 = new StartVsRun();

        t1.start(); // new thread
        t1.join();

        StartVsRun t2 = new StartVsRun();
        t2.run(); // normal method call; no new thread
        
    }
}


// Output:
// Running on: Thread-0
// Running on: main
