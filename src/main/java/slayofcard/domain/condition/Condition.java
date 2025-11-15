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

    public Condition marge(Condition added) {
        return type().create(stack + added.stack);
    }

    int onHit(int baseDamage) {
        return baseDamage;
    }

    int onStartOfTurn() {
        return 0;
    }

    boolean isOnHit() {
        return false;
    }

    boolean isOnStartOfTurn() {
        return false;
    }

    abstract ConditionType type();
}
