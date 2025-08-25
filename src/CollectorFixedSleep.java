public class CollectorFixedSleep extends Collector {
    protected int fixedSleepTime;

    public CollectorFixedSleep(Storage storage, int maxPower, int fixedSleepTime )
    {
        super(storage, maxPower, CollectorType.FIXED_SLEEP);
        this.fixedSleepTime = fixedSleepTime;
        this.setName("Collector_FixedSleep");
    }

    @Override
    protected int getSleepTime() {
        return this.fixedSleepTime;
    }
}
