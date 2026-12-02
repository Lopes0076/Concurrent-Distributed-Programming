package iscot.server;

public class ModifiedCountdownLatch {

    private int count;

    public ModifiedCountdownLatch(int count) {
        this.count = count;
    }

    public synchronized void countdown() {
        if (count > 0) {
            count--;

            if (count == 0) {
                notifyAll();
            }
        }
    }

    public synchronized void await(int waitPeriod)
            throws InterruptedException {

        long end = System.currentTimeMillis() + waitPeriod;

        while (count > 0) {

            long remaining = end - System.currentTimeMillis();

            if (remaining <= 0) {
                return;
            }

            wait(remaining);
        }
    }
}