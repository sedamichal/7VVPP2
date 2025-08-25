import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final Storage storage = new Storage();
    private static final int maxPower = 2000;
    private static final int fixedSleepTime = 200;
    private static final int runningTime = 500;

    public static void main(String[] args) {
        List<Thread> threads = new ArrayList<>();

        List<Collector> collectors = new ArrayList<>();
        collectors.add(getRandomSleepCollector());
        collectors.add(getFixedSleepCollector());
        collectors.add(getFullyRegenCollector());

        threads.add(getVolcano());
        threads.addAll(collectors);
//        threads.add(getRandomSleepCollector());
//        threads.add(getFixedSleepCollector());
//        threads.add(getFullyRegenCollector());

        long endTime = getFinishTime();

        System.out.println("=== Main " + "===");
        System.out.println("Finish time: " + endTime);

        while (System.currentTimeMillis() < endTime) {
            try {
                synchronized (storage) {
                    storage.wait();
                }
            } catch (InterruptedException e) {
                // nothing
            }
        }

        for (Thread thread : threads) {
            thread.interrupt();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                // nothing
            }
        }

        int best = 0;
        Collector bestCollector = null;

        for (Collector collector : collectors) {
            if (collector.getCollectedAmount() > best) {
                bestCollector = collector;
                best = collector.getCollectedAmount();
            }
        }
        if (bestCollector != null) {
            bestCollector.winnerMessage();
        } else {
            System.out.println("No collectors available.");
        }
    }

    public static long getFinishTime() {
        return System.currentTimeMillis() + runningTime;
    }

    public static Volcano getVolcano() {
        Volcano volcano = new Volcano(5000, 50, storage);
        volcano.start();
        return volcano;
    }

    public static Collector getFixedSleepCollector() {
        Collector collector = new CollectorFixedSleep(storage, maxPower, fixedSleepTime);
        collector.start();
        return collector;
    }

    public static Collector getRandomSleepCollector() {
        Collector collector = new CollectorRandomSleep(storage, maxPower);
        collector.start();
        return collector;
    }

    public static Collector getFullyRegenCollector() {
        Collector collector = new CollectorFullyRegen(storage, maxPower);
        collector.start();
        return collector;
    }
}