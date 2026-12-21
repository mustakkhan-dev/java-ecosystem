import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadsDemo {
    public static void main(String[] args) throws Exception {
        int tasks = 1_000;
        long start = System.nanoTime();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Integer>> futures = new ArrayList<>(tasks);
            for (int i = 1; i <= tasks; i++) {
                final int id = i;
                futures.add(executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(10));
                    return id;
                }));
            }
            long sum = 0;
            for (Future<Integer> f : futures) sum += f.get();
            long elapsedMs = Duration.ofNanos(System.nanoTime() - start).toMillis();
            System.out.printf("Ran %d virtual threads in %d ms (sum=%d)%n", tasks, elapsedMs, sum);
        }
    }
}
