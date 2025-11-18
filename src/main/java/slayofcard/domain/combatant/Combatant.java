package slayofcard.domain.combatant;

import slayofcard.domain.Damage;
import slayofcard.domain.condition.Condition;
import slayofcard.domain.condition.ConditionSet;

public class Combatant {
    private final ConditionSet conditions;
    private final Survivability survivability;

    private Combatant(Survivability survivability, ConditionSet conditionSet) {
        this.survivability = survivability;
        this.conditions = conditionSet;
    }

    public static Combatant from(int initialHealthPoints) {
        return new Combatant(Survivability.from(initialHealthPoints), new ConditionSet());
    }

    public void addCondition(Condition condition) {
        conditions.add(condition);
    }

    public int applyConditionsOnStartOfTurn() {
        return conditions.applyOnStartOfTurn();
    }

    public int applyConditionsOnHit(int baseDamage) {
        return conditions.applyOnHit(baseDamage);
    }

    public void reinforced(int amount) {
        survivability.reinforce(amount);
    }

    public void receiveDamage(Damage damage) {
        survivability.receiveDamage(damage);
    }

    public boolean isDead() {
        return survivability.isDead();
    }
}
