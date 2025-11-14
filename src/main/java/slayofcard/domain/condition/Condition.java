package slayofcard.domain.condition;

public abstract class Condition {
    protected final int stack;

    protected Condition(int stack) {
        validate(stack);
        this.stack = stack;
    }

    private void validate(int stack) {
        if (stack <= 0) {
            throw new IllegalArgumentException();
        }
    }

    int onHit(int baseDamage) {
        return 0;
    }

    int onStartOfTurn() {
        return 0;
    }
}
