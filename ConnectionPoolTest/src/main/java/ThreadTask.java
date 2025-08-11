public class ThreadTask extends Thread {
    public void run() {
        try {
            Connections.getInstance().getConnection();
            Thread.sleep(100);
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
