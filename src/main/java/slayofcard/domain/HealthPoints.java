package slayofcard.domain;

public class HealthPoints {
    private int initialHealthPoints;
    private int currentHealthPoints;

    public HealthPoints(int initialHealthPoints) {
        validateFormat(initialHealthPoints);
        this.initialHealthPoints = initialHealthPoints;
        this.currentHealthPoints = initialHealthPoints;
    }

    private void validateFormat(int maxHealthPoints) {
        if (maxHealthPoints <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public boolean isDead() {
        return currentHealthPoints <= 0;
    }

    public void receive(Damage damage) {
        currentHealthPoints = Math.max(0, damage.applyTo(currentHealthPoints));
    }
}
