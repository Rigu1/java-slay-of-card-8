package slayofcard.domain.condition;

import java.util.function.Function;

public enum ConditionType {
    POISON(PoisonCondition::new),
    VULNERABLE(VulnerableCondition::new);

    private final Function<Integer, Condition> factory;

    ConditionType(Function<Integer, Condition> factory) {
        this.factory = factory;
    }

    public Condition create(int stack) {
        return factory.apply(stack);
    }
}
