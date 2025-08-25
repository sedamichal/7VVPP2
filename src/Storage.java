import java.lang.Math;

public class Storage {
    private int amount;

    public Storage() {
        this.amount = 0;
    }

    public void store(int amount) {
        this.amount += amount;
        System.out.println("Storage > store: " + amount);
    }

    public int withdraw(int maxAmount) {
        int withdraw = Math.min(maxAmount, this.amount);
        if (withdraw > 0) {
            System.out.println("Storage > withdraw: " + withdraw);
        }
        this.amount -= withdraw;
        return withdraw;
    }

    public int get_available_amount() {
        return this.amount;
    }
}
