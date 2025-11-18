package slayofcard.domain.enemyBehavior;

public class EnemyBehavior {
    private final EnemyBehaviorType type;
    private final int amount;

    private EnemyBehavior(EnemyBehaviorType type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    public static EnemyBehavior from(EnemyBehaviorType type) {
        return new EnemyBehavior(type, type.defaultAmount());
    }
}
