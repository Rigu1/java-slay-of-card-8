package slayofcard.domain.enemyBehavior;

import slayofcard.domain.effect.EffectType;

public enum EnemyBehaviorType {
    ATTACK(EffectType.ATTACK, 3, 5),
    REINFORCE(EffectType.REINFORCE, 2, 4),
    POISON(EffectType.POISON, 1, 3),
    VULNERABLE(EffectType.VULNERABLE, 1, 2);

    private final EffectType effectType;
    private final int minAmount;
    private final int maxAmount;

    EnemyBehaviorType(EffectType effectType, int minAmount, int maxAmount) {
        this.effectType = effectType;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
    }

    public EffectType effectType() {
        return effectType;
    }

    public int minAmount() {
        return minAmount;
    }

    public int maxAmount() {
        return maxAmount;
    }
}