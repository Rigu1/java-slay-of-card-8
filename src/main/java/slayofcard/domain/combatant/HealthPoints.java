package slayofcard.domain.combatant;

public class HealthPoints {
    private final int initialHealthPoints;
    private final int currentHealthPoints;

    public HealthPoints(int initialHealthPoints) {
        this(initialHealthPoints, initialHealthPoints);
    }

    public HealthPoints(int initialHealthPoints, int currentHealthPoints) {
        validateInitial(initialHealthPoints);
        validateCurrent(currentHealthPoints);
        this.initialHealthPoints = initialHealthPoints;
        this.currentHealthPoints = currentHealthPoints;
    }

    private void validateInitial(int healthPoints) {
        if (healthPoints <= 0) {
            throw new IllegalArgumentException();
        }
    }

    private void validateCurrent(int healthPoints) {
        if (healthPoints < 0) {
            throw new IllegalArgumentException();
        }
    }

    public boolean isDead() {
        return currentHealthPoints <= 0;
    }

    public HealthPoints receive(Damage damage) {
        int remaining = Math.max(0, damage.dealTo(currentHealthPoints));
        return new HealthPoints(initialHealthPoints, remaining);
    }

    public int currentHp() {
        return currentHealthPoints;
    }

    public int maxHp() {
        return initialHealthPoints;
    }
}
