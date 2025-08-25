import java.util.Random;

public class Volcano extends Thread {
    public final int maxSize;
    private final Storage storage;
    private final int maxSleepTime;

    public Volcano(int maxSize, int maxSleepTime, Storage storage) {
        this.maxSize = maxSize;
        this.storage = storage;
        this.maxSleepTime = maxSleepTime;
        this.setName("Volcano");
    }

    @Override
    public void run() {
        while (!this.isInterrupted()) {
            doSleep();
            doEruption();
        }
    }

    public void doSleep() {
        try {
            int sleep_time = new Random().nextInt(this.maxSleepTime);
            System.out.println("Volcano " + this.threadId() + " > sleep for " + sleep_time + " ms");
            Thread.sleep(sleep_time);
        } catch (InterruptedException e) {
            System.out.println("Volcano " + this.threadId() + " > finished");
            this.interrupt();
        }
    }

    public void doEruption() {
        int amount = this.getEruptedAmount();
        synchronized (this.storage) {
            System.out.println("Volcano " + this.threadId() + " > eruption: " + amount);
            this.storage.store(amount);
            this.storage.notifyAll();
        }
    }

    private int getEruptedAmount() {
        return new Random().nextInt(this.maxSize + 1);
    }
}
