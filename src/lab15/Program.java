package lab15;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Program {
    public static void main(String[] args) throws InterruptedException {
        Counter sharedCounter = new Counter();
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Submit 5 Worker tasks to the thread pool
        for (int i = 0; i < 5; i++) {
            executor.submit(new Worker(sharedCounter));
        }

        // Stop accepting new tasks and wait for all running tasks to finish
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Expected: 50000");
        System.out.println("Actual:   " + sharedCounter.getValue());
    }
}