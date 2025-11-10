package domain;

public class Enemy {
    private int maxHealthPoints;
    private int currentHealthPoints;
    private int shield = 0;

    public Enemy(int maxHealthPoints) {
        this.maxHealthPoints = maxHealthPoints;
        this.currentHealthPoints = maxHealthPoints;
    }

    public boolean isDead() {
        return currentHealthPoints <= 0;
    }

    public void addShield(int amount) {
        shield += amount;
    }

    public void takeDamage(Damage damage) {
        if (shield < 0) {
            throw new IllegalArgumentException();
        }
        int remainingDamage = damage.getAmount() - shield;

        if (remainingDamage > 0) {
            shield = 0;
            currentHealthPoints -= remainingDamage;
        } else if (currentHealthPoints <= 0) {
            shield -= damage.getAmount();
        }
    }
}
