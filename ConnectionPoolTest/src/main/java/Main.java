import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
public static void main(String[] args) {
	ExecutorService exec = Executors.newFixedThreadPool(Connections.POOL_SIZE);

    Stream.concat(
        Stream.generate(() -> Executors.callable(new RunnableTask())).limit(5),
        Stream.generate(() -> (Callable<?>) new CallableTask()).limit(3)
    ).forEach(exec::submit);

    IntStream.range(0, 3).forEach(i -> new ThreadTask().start());

    exec.shutdown();
 }
}