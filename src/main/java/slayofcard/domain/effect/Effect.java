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

    public int getAmount() {
        return amount;
    }

    public abstract EffectType type();
}
