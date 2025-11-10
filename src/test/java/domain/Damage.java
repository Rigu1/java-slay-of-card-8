package domain;

public class Damage {
    private int amount;

    public Damage(int amount) {
        validateNegative(amount);
        this.amount = amount;
    }

    private void validateNegative(int amount) {
        if (amount < 0){
            throw new IllegalArgumentException();
        }
    }

    public int applyTo(int healthPoints) {
        return Math.max(0, healthPoints - amount);
    }
}
