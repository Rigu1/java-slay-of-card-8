package slayofcard.domain.effect;

public enum EffectType {

    ATTACK("대상에게 %d 피해"),
    REINFORCE("자신에게 방어 +%d"),
    POISON("대상에게 중독 %d"),
    VULNERABLE("대상에게 취약 +%d");

    private final String text;

    EffectType(String text) {
        this.text = text;
    }

    public Effect create(int amount) {
        return new Effect(this, amount);
    }

    public String getText(int amount) {
        return String.format(text, amount);
    }
}