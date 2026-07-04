public class WhatIsAThread {

    public static void main(String[] args) throws InterruptedException {

        // STEP 1: Every Java program starts with the "main" thread
        Thread mainThread = Thread.currentThread();
        System.out.println("=== STEP 1: The Main Thread ===");
        System.out.println("Name     : " + mainThread.getName());
        System.out.println("ID       : " + mainThread.threadId());
        System.out.println("Is alive : " + mainThread.isAlive());
        System.out.println();

        // STEP 2: Create and start a second thread
        // start() schedules the thread — main does NOT wait for it
        Thread secondThread = new Thread(() -> {
            System.out.println("=== STEP 2: Inside the Second Thread ===");
            System.out.println("Name : " + Thread.currentThread().getName());
            System.out.println("ID   : " + Thread.currentThread().threadId());
        });
        secondThread.start();

        // STEP 3: Main continues immediately — this may print BEFORE Step 2!
        System.out.println("=== STEP 3: Main Thread Continues ===");
        System.out.println("Main did NOT wait for secondThread.");
        System.out.println("Step 3 may appear BEFORE Step 2 — that is non-determinism.");
        System.out.println();

        // STEP 4: join() blocks main until secondThread is done
        secondThread.join();
        System.out.println("=== STEP 4: After join() ===");
        System.out.println("secondThread is alive: " + secondThread.isAlive());
        System.out.println();

        // STEP 5: See all threads the JVM created internally
        System.out.println("=== STEP 5: All JVM Threads ===");
        Thread.getAllStackTraces().keySet().forEach(t ->
            System.out.printf("  [%-22s] priority=%-2d daemon=%s%n",
                t.getName(), t.getPriority(), t.isDaemon())
        );
    }
}
