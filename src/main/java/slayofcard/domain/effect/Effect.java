package slayofcard.domain.effect;

public final class Effect {
    private final EffectType type;
    private final int amount;

    public Effect(EffectType type, int amount) {
        validate(amount);
        this.type = type;
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("효과 수치는 0보다 커야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public EffectType type() {
        return type;
    }

    @Override
    public String toString() {
        return type.name() + " " + amount;
    }
}