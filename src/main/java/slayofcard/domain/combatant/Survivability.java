package slayofcard.domain.combatant;

public class Survivability {
    private HealthPoints healthPoints;
    private Shield shield;

    private Survivability(HealthPoints hp, Shield shield) {
        this.healthPoints = hp;
        this.shield = shield;
    }

    public static Survivability from(int healthPoints) {
        return new Survivability(new HealthPoints(healthPoints), new Shield(0));
    }

    public void receiveDamage(Damage damage) {
        Damage reduced = damage.reduceBy(shield);
        healthPoints = healthPoints.receive(reduced);
        shield = shield.reduce(damage.absorbedPartBy(shield));
    }

    public void reinforce(int block) {
        shield = shield.reinforced(block);
    }

    public boolean isDead() {
        return healthPoints.isDead();
    }

    public int currentHp() {
        return healthPoints.currentHp();
    }

    public int maxHp() {
        return healthPoints.maxHp();
    }

    public int block() {
        return shield.block();
    }
}
