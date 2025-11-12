package slayofcard.domain;

public class Enemy {
    private HealthPoints healthPoints;
    private Shield shield;

    private Enemy(HealthPoints healthPoints, Shield shield) {
        this.healthPoints = healthPoints;
        this.shield = shield;
    }

    public static Enemy from(int initialHealthPoints) {
        return new Enemy(new HealthPoints(initialHealthPoints), new Shield(0));
    }

    public void reinforced(int amount) {
        shield = shield.reinforced(amount);
    }

    public void receiveDamage(Damage damage) {
        healthPoints = healthPoints.receive(damage.reduceBy(shield));
        shield = shield.reduce(damage.absorbedPartBy(shield));
    }

    public boolean isDead() {
        return healthPoints.isDead();
    }
}
