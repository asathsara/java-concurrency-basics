public class SleepAndJoin {
    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {

                System.out.println(i);

                try {
                    Thread.sleep(500);
                }

                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        worker.start();
        worker.join(); // main waits here

        System.out.println("Worker finished");
    }
}

// Output with join():
// 1
// 2
// 3
// Worker finished

// Without join(), the order is not guaranteed. For example:
// Worker finished
// 1
// 2
// 3
