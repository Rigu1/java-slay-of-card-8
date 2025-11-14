package slayofcard.domain.condition;

public class PoisonCondition extends Condition {
    public PoisonCondition(int stack) {
        super(stack);
    }

    @Override
    public int onStartOfTurn() {
        return stack;
    }

    @Override
    public ConditionType type() {
        return ConditionType.POISON;
    }
}
