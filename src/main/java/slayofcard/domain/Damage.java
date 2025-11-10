package slayofcard.domain;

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
        return healthPoints - amount;
    }

    public int absorbedPart(int amountOfShield) {
        return Math.min(amountOfShield, amount);
    }

    public Damage afterAbsorbed(int absorbed) {
        return new Damage(amount - absorbed);
    }
}
