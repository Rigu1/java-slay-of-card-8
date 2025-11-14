package slayofcard.domain.condition;

public class VulnerableCondition extends Condition {
    public VulnerableCondition(int stack) {
        super(stack);
    }

    @Override
    public int onHit(int baseDamage) {
        return (int) (baseDamage * 1.5);
    }
}
