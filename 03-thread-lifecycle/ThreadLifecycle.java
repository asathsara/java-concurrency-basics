// MODULE 03 — Thread Lifecycle
// Demonstrates all 6 Thread.State values with real transitions.

public class ThreadLifecycle {

    // Shared lock object used to trigger BLOCKED state
    private static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Thread Lifecycle — All 6 States ===\n");

        // 1. NEW
        // A thread exists but start() has NOT been called yet.
        Thread t = new Thread(() -> { /* body defined below */ }, "LifecycleThread");
        System.out.println("After new Thread():   state = " + t.getState()); // NEW

        // Redefine the thread with a full lifecycle body 
        // (We create a fresh thread so we can observe all states.)

        // Thread that will demonstrate TIMED_WAITING and WAITING
        Thread observed = new Thread(() -> {

            // TIMED_WAITING via sleep() 
            System.out.println("  [observed] entering TIMED_WAITING (sleep 400ms)…");
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("  [observed] woke up from sleep");

        }, "ObservedThread");

        // Show NEW before start 
        System.out.println("Before start():       state = " + observed.getState()); // NEW

        observed.start();

        // 2. RUNNABLE
        // After start(); may be running or ready-to-run.
        Thread.sleep(10); // give OS a moment to schedule the thread
        System.out.println("Shortly after start(): state = " + observed.getState()); // RUNNABLE

        // 3. TIMED_WAITING 
        // Thread is in Thread.sleep(); not consuming CPU.
        Thread.sleep(50); // let observed reach its sleep()
        System.out.println("While sleeping:        state = " + observed.getState()); // TIMED_WAITING

        // 4. WAITING via join()
        // We spin up a third thread that calls join() on 'observed'.
        // join() puts the caller into WAITING until 'observed' finishes.
        Thread joiner = new Thread(() -> {
            try {
                observed.join(); // joiner WAITS until observed terminates
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "JoinerThread");

        joiner.start();
        Thread.sleep(50); // give joiner time to call join()
        System.out.println("Joiner after join():   state = " + joiner.getState()); // WAITING

        // 5. BLOCKED 
        // Thread A holds the lock; Thread B tries to enter the same
        // synchronized block → Thread B is BLOCKED.
        Thread lockHolder = new Thread(() -> {
            synchronized (LOCK) {
                System.out.println("  [lockHolder] holds LOCK, sleeping 500ms…");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("  [lockHolder] releasing LOCK");
            }
        }, "LockHolder");

        Thread blocker = new Thread(() -> {
            synchronized (LOCK) { // will block until lockHolder releases
                System.out.println("  [blocker] acquired LOCK");
            }
        }, "Blocker");

        lockHolder.start();
        Thread.sleep(50);  // ensure lockHolder grabs the lock first
        blocker.start();
        Thread.sleep(50);  // give blocker time to attempt synchronized block

        System.out.println("Blocker waiting for lock: state = " + blocker.getState()); // BLOCKED

        // Wait for lock-related threads to finish
        lockHolder.join();
        blocker.join();

        // Wait for observed + joiner to finish
        observed.join();
        joiner.join();

        // 6. TERMINATED
        // Thread has completed its run() method.
        System.out.println("After observed.join(): state = " + observed.getState()); // TERMINATED
        System.out.println("After joiner.join():   state = " + joiner.getState());   // TERMINATED

        System.out.println("\n=== Lifecycle demo complete. Main: "
                + Thread.currentThread().getName() + " ===");
    }
}
