import java.util.concurrent.Callable;

public class CallableTask implements Callable<Void> {
    public Void call() {
        try {
            Connections.getInstance().getConnection();
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return null;
    }
}
