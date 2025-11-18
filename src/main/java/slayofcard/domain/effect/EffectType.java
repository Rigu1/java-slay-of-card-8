package slayofcard.domain.effect;

import java.util.function.Function;

public enum EffectType {
    ATTACK(AttackEffect::new),
    REINFORCE(ReinforceEffect::new),
    POISON(PoisonEffect::new),
    VULNERABLE(VulnerableEffect::new);

    private final Function<Integer, Effect> factory;

    EffectType(Function<Integer, Effect> factory) {
        this.factory = factory;
    }

    public Effect create(int amount) {
        return factory.apply(amount);
    }
}
