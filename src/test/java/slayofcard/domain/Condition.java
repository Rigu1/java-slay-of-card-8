package slayofcard.domain;

public class Condition {
    private final ConditionType type;
    private final int stack;

    private Condition(ConditionType type, int stack) {
        validate(stack);
        this.type = type;
        this.stack = stack;
    }

    public static Condition of(ConditionType type, int stacks) {
        return new Condition(type, stacks);
    }

    private void validate(int stacks) {
        if (stacks <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public int tickDamage() {
        return stack;
    }
}
