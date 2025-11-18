package slayofcard.domain.effect;

public class VulnerableEffect extends Effect {
    public VulnerableEffect(int amount) {
        super(amount);
    }

    @Override
    public EffectType type() {
        return EffectType.VULNERABLE;
    }
}
