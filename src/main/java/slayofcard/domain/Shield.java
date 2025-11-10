package slayofcard.domain;

public class Shield {
    private int amount;

    public Shield(int amount) {
        validateFormat(amount);
        this.amount = amount;
    }

    private void validateFormat(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException();
        }
    }

    public void add(int addAmount) {
        amount += addAmount;
    }

    public Damage absorb(Damage damage) {
        int usedShield = damage.absorbedPart(amount);
        amount -= usedShield;
        return damage.afterAbsorbed(usedShield);
    }
}
