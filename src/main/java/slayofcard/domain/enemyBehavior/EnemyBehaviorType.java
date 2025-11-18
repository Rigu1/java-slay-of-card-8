package slayofcard.domain.enemyBehavior;

public enum EnemyBehaviorType {
    ATTACK(3),
    REINFORCE(2),
    POISON(1),
    VULNERABLE(1);

    private final int defaultAmount;

    EnemyBehaviorType(int defaultAmount) {
        this.defaultAmount = defaultAmount;
    }

    public int defaultAmount() {
        return defaultAmount;
    }
}
