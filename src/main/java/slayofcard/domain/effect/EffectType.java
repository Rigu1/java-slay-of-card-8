package slayofcard.domain.effect;

// IntFunction import는 더 이상 필요 없어요!

public enum EffectType {
    ATTACK,
    REINFORCE,
    POISON,
    VULNERABLE;

    public Effect create(int amount) {
        return new Effect(this, amount);
    }
}