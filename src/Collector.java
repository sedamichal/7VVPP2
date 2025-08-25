import java.util.Random;

public abstract class Collector extends Thread {
    protected static final int k = 100;
    protected int power;
    protected final int maxPower;
    protected final Storage storage;
    protected int amount;
    protected final int collector_type;

    public Collector(Storage storage, int maxPower, int collector_type) {
        this.storage = storage;
        this.maxPower = maxPower;
        this.power = new Random().nextInt(this.maxPower + 1);
        this.amount = 0;
        this.collector_type = collector_type;
    }

    @Override
    public void run() {
        while (!this.isInterrupted()) {
            doSleep();
            doCollect();
        }
    }

    public void winnerMessage() {
        System.out.println("Winner is " + this.collector_type);
        System.out.println("Collected amount " + this.amount);
    }

    public void doWait() {
        synchronized (this.storage) {
            try {
                this.storage.wait();
            } catch (InterruptedException e) {
                this.interrupt();
            }
        }
    }

    public void doSleep() {
        try {
            int sleep_time = this.getSleepTime();
            if (sleep_time > 0) {
                System.out.println("Collector " + this.getName() + " " + this.threadId() + " > sleep time: " + sleep_time + " ms");

                Thread.sleep(sleep_time);
                this.regenerate(sleep_time);
            }
        } catch (InterruptedException e) {
            System.out.println("Collector " + this.getName() + " " + this.threadId() + " > finished");
            this.interrupt();
        }
    }

    public void doCollect() {
        int collected_amount;
        synchronized (this.storage) {
            collected_amount = this.storage.withdraw(this.power);
            if (collected_amount == 0) {
                return;
            }
            System.out.println("Collector " + this.getName() + " " + this.threadId() + " > rest power: " + this.power);
            this.power -= collected_amount;
            this.amount += collected_amount;
            this.storage.notifyAll();
            System.out.println("Collector " + this.getName() + " " + this.threadId() + " > collected: " + collected_amount);
            System.out.println("Collector " + this.getName() + " " + this.threadId() + " > rest power: " + this.power);
        }
    }

    public int getCollectedAmount() {
        return this.amount;
    }

    protected abstract int getSleepTime();

    private void regenerate(int sleep_time) {
        this.power += sleep_time * k;
    }
}
