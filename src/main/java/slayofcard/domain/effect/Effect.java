package slayofcard.domain.effect;

public abstract class Effect {
    protected final int amount;

    protected Effect(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public abstract EffectType type();
}
