package slayofcard.domain.enemyBehavior;

public class EnemyBehavior {
    private final EnemyBehaviorType type;
    private final int amount;

    public EnemyBehavior(EnemyBehaviorType type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    public EnemyBehaviorType type() {
        return type;
    }

    public int amount() {
        return amount;
    }
}