package domain;

public class Enemy {
    private int maxHealthPoints;
    private int currentHealthPoints;
    private final Shield shield;

    public Enemy(int maxHealthPoints, Shield shield) {
        this.maxHealthPoints = maxHealthPoints;
        this.currentHealthPoints = maxHealthPoints;
        this.shield = shield;
    }

    public static Enemy from(int maxHealthPoints) {
        return new Enemy(maxHealthPoints, new Shield(0));
    }

    public boolean isDead() {
        return currentHealthPoints <= 0;
    }

    public void addShield(int amount) {
        shield.add(amount);
    }

    public void takeDamage(Damage damage) {
        Damage remainingDamage = shield.absorb(damage);
        currentHealthPoints = remainingDamage.applyTo(currentHealthPoints);
    }
}
