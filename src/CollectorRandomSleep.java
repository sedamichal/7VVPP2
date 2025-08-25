import java.util.Random;
import static java.lang.Math.round;

public class CollectorRandomSleep extends Collector {
    public CollectorRandomSleep(Storage storage, int maxPower) {
        super(storage, maxPower, CollectorType.RANDOM_SLEEP);
        this.setName("Collector_RandomSleep");
    }

    @Override
    protected int getSleepTime() {
        return new Random().nextInt(round((float) (this.maxPower - this.power) / k));
    }
}
