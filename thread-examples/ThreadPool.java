import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPool {

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(2);
        
        for (int i = 1; i <= 4; i++) {

            int task = i;
            pool.execute(() -> System.out.println("Task " + task + " by "
                    + Thread.currentThread().getName()));
        }
        pool.shutdown();
    }
}



// Output: order is not guaranteed because threads may execute in any order. For example:

// Task 1 by pool-1-thread-1
// Task 2 by pool-1-thread-2
// Task 3 by pool-1-thread-1
// Task 4 by pool-1-thread-2

// or 

// Task 2 by pool-1-thread-2    
// Task 1 by pool-1-thread-1
// Task 3 by pool-1-thread-1
// Task 4 by pool-1-thread-2