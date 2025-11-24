package slayofcard.domain.condition;

import java.util.EnumMap;
import java.util.Map;
import java.util.StringJoiner;

public class ConditionSet {
    private final Map<ConditionType, Condition> conditions = new EnumMap<>(ConditionType.class);

    public void add(Condition condition) {
        conditions.merge(condition.type(), condition, Condition::marge);
    }

    public int calculateIncomingDamage(int baseDamage) {
        return conditions.values().stream()
                .reduce(baseDamage, this::applyHitEffect, (a, b) -> b);
    }

    public int calculateTurnStartDamage() {
        return conditions.values().stream()
                .mapToInt(this::processStartOfTurnFor)
                .sum();
    }

    private int processStartOfTurnFor(Condition condition) {
        if (condition.isOnStartOfTurn()) {
            consume(condition.type());
        }
        return condition.onStartOfTurn();
    }

    private int applyHitEffect(int damage, Condition condition) {
        if (condition.isOnHit()) {
            consume(condition.type());
        }
        return condition.onHit(damage);
    }

    public void consume(ConditionType type) {
        int nextStack = conditions.get(type).stack - 1;

        if (nextStack <= 0) {
            conditions.remove(type);
            return;
        }

        conditions.put(type, type.create(nextStack));
    }

    @Override
    public String toString() {
        if (conditions.isEmpty()) {
            return "";
        }

        StringJoiner joiner = new StringJoiner(", ");
        for (Condition condition : conditions.values()) {
            joiner.add(format(condition));
        }
        return joiner.toString();
    }

    private String format(Condition condition) {
        return condition.type() + " " + condition.stack;
    }
}