package slayofcard.domain.enemyBehavior;

import slayofcard.domain.strategy.ValueGenerationStrategy;

public class EnemyBehaviorEngine {
    private final ValueGenerationStrategy strategy;

    public EnemyBehaviorEngine(ValueGenerationStrategy strategy) {
        this.strategy = strategy;
    }

    public EnemyBehavior generateIntent() {
        EnemyBehaviorType randomType = pickRandomType();
        int randomAmount = strategy.generate(randomType.minAmount(), randomType.maxAmount());
        return randomType.create(randomAmount);
    }

    private EnemyBehaviorType pickRandomType() {
        EnemyBehaviorType[] behaviorTypes = EnemyBehaviorType.values();
        int index = strategy.generate(0, behaviorTypes.length - 1);
        return behaviorTypes[index];
    }
}
