package slayofcard.domain;

public class Enemy {
    private final HealthPoints healthPoints;
    private final Shield shield;

    public Enemy(HealthPoints healthPoints, Shield shield) {
        this.healthPoints = healthPoints;
        this.shield = shield;
    }

    public static Enemy from(int initialHealthPoints) {
        return new Enemy(new HealthPoints(initialHealthPoints), new Shield(0));
    }

    public boolean isDead() {
        return healthPoints.isDead();
    }

    public void addShield(int amount) {
        shield.add(amount);
    }

    public void receiveDamage(Damage damage) {
        healthPoints.receive(shield.absorb(damage));
    }
}
