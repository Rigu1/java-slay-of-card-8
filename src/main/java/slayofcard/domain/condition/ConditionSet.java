package slayofcard.domain.condition;

import java.util.EnumMap;
import java.util.Map;

public class ConditionSet {
    private final Map<ConditionType, Condition> conditions = new EnumMap<>(ConditionType.class);

    public void add(Condition condition) {
        ConditionType type = condition.type();
        Condition base = conditions.get(type);

        if (base == null) {
            conditions.put(type, condition);
            return;
        }

        Condition merge = base.marge(condition);
        conditions.put(type, merge);
    }

    public void consume(ConditionType type) {
        int nextStack = conditions.get(type).stack - 1;

        if (nextStack <= 0) {
            conditions.remove(type);
            return;
        }

        conditions.put(type, type.create(nextStack));
    }
}
