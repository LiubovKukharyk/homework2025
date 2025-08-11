public class RunnableTask implements Runnable {
    @Override
    public void run() {
        try {
            Connections.getInstance().getConnection();
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}