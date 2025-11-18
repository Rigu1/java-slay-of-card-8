package slayofcard.domain.effect;

public class PoisonEffect extends Effect {
    public PoisonEffect(int amount) {
        super(amount);
    }

    @Override
    public EffectType type() {
        return EffectType.POISON;
    }
}
