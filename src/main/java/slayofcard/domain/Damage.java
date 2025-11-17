package slayofcard.domain;

import slayofcard.domain.combatant.Shield;

public class Damage {
    private final int amount;

    public Damage(int amount) {
        validateNegative(amount);
        this.amount = amount;
    }

    private void validateNegative(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException();
        }
    }

    public int absorbedPartBy(Shield shield) {
        return shield.absorbable(amount);
    }

    public Damage reduceBy(Shield shield) {
        return new Damage(amount - shield.absorbable(amount));
    }

    public int dealTo(int healthPoints) {
        return Math.max(0, healthPoints - amount);
    }
}
