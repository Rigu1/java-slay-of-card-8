package slayofcard.domain.enemyBehavior;

import slayofcard.domain.effect.Effect;

public final class EnemyBehavior {
    private final Effect effect;

    public EnemyBehavior(Effect effect) {
        this.effect = effect;
    }

    public Effect getEffect() {
        return effect;
    }
}