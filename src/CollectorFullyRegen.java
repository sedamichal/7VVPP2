import static java.lang.Math.round;

public class CollectorFullyRegen extends Collector {
    public CollectorFullyRegen(Storage storage, int maxPower) {
        super(storage, maxPower, CollectorType.FULLY_REGENERATE);
        this.setName("Collector_FullyRegen");
    }

    @Override
    protected int getSleepTime() {
        return round((float) (this.maxPower - this.power) / k);
    }
}
