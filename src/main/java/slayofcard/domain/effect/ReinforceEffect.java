package slayofcard.domain.effect;

public class ReinforceEffect extends Effect {
    public ReinforceEffect(int amount) {
        super(amount);
    }

    @Override
    public EffectType type() {
        return EffectType.REINFORCE;
    }
}
