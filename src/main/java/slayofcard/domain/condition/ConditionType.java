package slayofcard.domain.condition;

import java.util.function.IntFunction;

public enum ConditionType {
    POISON(PoisonCondition::new),
    VULNERABLE(VulnerableCondition::new);

    private final IntFunction<Condition> factory;

    ConditionType(IntFunction<Condition> factory) {
        this.factory = factory;
    }

    public Condition create(int stack) {
        return factory.apply(stack);
    }
}
