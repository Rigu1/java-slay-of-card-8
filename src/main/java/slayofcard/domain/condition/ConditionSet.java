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

    public int applyOnHit(int baseDamage) {
        return applyHitEffects(baseDamage);
    }

    public int applyOnStartOfTurn() {
        return applyStartOfTurnEffects();
    }

    private int applyStartOfTurnEffects() {
        return conditions.values().stream()
                .reduce(0, this::applyStartOfTurnEffect, (a, b) -> b);
    }

    private int applyHitEffects(int damage) {
        return conditions.values().stream()
                .reduce(damage, this::applyHitEffect, (a, b) -> b);
    }

    private int applyStartOfTurnEffect(int damage, Condition condition) {
        if (!condition.isOnStartOfTurn()) {
            return damage;
        }

        int result = condition.onStartOfTurn();
        consume(condition.type());
        return result;
    }

    private int applyHitEffect(int damage, Condition condition) {
        if (!condition.isOnHit()) {
            return damage;
        }

        int result = condition.onHit(damage);
        consume(condition.type());
        return result;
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
