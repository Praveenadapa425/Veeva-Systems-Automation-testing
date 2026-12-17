package java_concepts.programs.q8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Part (a): Thread-safe Singleton Logger class
class Logger {

    // volatile ensures visibility across all threads during double-checked locking
    private static volatile Logger instance;

    // Thread-safe list so concurrent threads don't lose logs when calling log()
    private final List<String> logs;

    // 1. Private constructor prevents external instantiation
    private Logger() {
        logs = Collections.synchronizedList(new ArrayList<>());
    }

    // 2. Lazily created instance using Double-Checked Locking
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    // 3. Stores log messages in the list
    public void log(String message) {
        logs.add(message);
    }

    // 4. Returns total number of stored logs
    public int getLogCount() {
        return logs.size();
    }
}

// Part (b): Testing with 5 parallel threads
public class LoggerDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[5];

        // Thread-safe set to store the Logger instance received by each thread
        Set<Logger> instances = ConcurrentHashMap.newKeySet();

        // Start 5 threads using lambda expressions
        for (int i = 0; i < 5; i++) {
            final int threadNum = i + 1;
            threads[i] = new Thread(() -> {
                Logger logger = Logger.getInstance();
                instances.add(logger);
                logger.log("Log message from Thread-" + threadNum);
            });
            threads[i].start();
        }

        // Wait for all 5 threads to finish using join()
        for (Thread t : threads) {
            t.join();
        }

        // Verify all threads got the exact same instance (Set size must be 1)
        boolean sameInstance = (instances.size() == 1);
        System.out.println("All threads got the same instance: " + sameInstance);
        System.out.println("Total log count: " + Logger.getInstance().getLogCount());
    }
}
