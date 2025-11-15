package slayofcard.domain.condition;

public class VulnerableCondition extends Condition {
    public VulnerableCondition(int stack) {
        super(stack);
    }

    @Override
    public int onHit(int baseDamage) {
        return (int) (baseDamage * 1.5);
    }

    @Override
    public boolean isOnHit() {
        return true;
    }

    @Override
    public ConditionType type() {
        return ConditionType.VULNERABLE;
    }
}
