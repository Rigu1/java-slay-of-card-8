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
}
