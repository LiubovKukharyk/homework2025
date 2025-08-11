import java.util.concurrent.*;
import java.util.logging.Logger;

public class Connections {
    static final int POOL_SIZE = 10;
    private final BlockingQueue<Object> pool = new ArrayBlockingQueue<>(POOL_SIZE);
    private static final Logger LOGGER = Logger.getLogger(Connections.class.getName());

    private Connections() {
        for (int i = 0; i < POOL_SIZE; i++) pool.offer(new Object());
    }

    private static class Holder {
        private static final Connections INSTANCE = new Connections();
    }

    public static Connections getInstance() {
        return Holder.INSTANCE;
    }

    public Object getConnection() throws InterruptedException {
        if (pool.isEmpty()) LOGGER.info("Waiting for a free connection...");
        return pool.take();
    }

    public void releaseConnection(Object connection) {}
}
