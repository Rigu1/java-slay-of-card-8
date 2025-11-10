package domain;

public class Enemy {
    private int maxHealthPoints;
    private int currentHealthPoints;

    public Enemy(int maxHealthPoints) {
        this.maxHealthPoints = maxHealthPoints;
        this.currentHealthPoints = maxHealthPoints;
    }

    public boolean isDead() {
        return currentHealthPoints <= 0;
    }

    public void takeDamage(int damage) {
        validateDamageFormat(damage);
        currentHealthPoints -= damage;
    }

    private void validateDamageFormat(int damage) {
        if (damage < 0){
            throw new IllegalArgumentException();
        }
    }
}
