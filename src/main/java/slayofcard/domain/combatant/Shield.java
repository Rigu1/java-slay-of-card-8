package slayofcard.domain.combatant;

public class Shield {
    private int amount;

    public Shield(int amount) {
        validateFormat(amount);
        this.amount = amount;
    }

    private void validateFormat(int amount) {
        if (amount < 0 || amount > 5) {
            throw new IllegalArgumentException();
        }
    }

    public Shield reinforced(int amountOfAddShield) {
        return new Shield(Math.min(5, amount + amountOfAddShield));
    }

    public Shield reduce(int amountOfRemovedShield) {
        return new Shield(Math.max(0, amount - amountOfRemovedShield));
    }

    public int absorbable(int amountOfDamage) {
        return Math.min(amount, amountOfDamage);
    }

    public int block() {
        return amount;
    }
}
