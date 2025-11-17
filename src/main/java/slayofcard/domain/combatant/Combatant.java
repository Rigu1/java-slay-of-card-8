package slayofcard.domain.combatant;

import slayofcard.domain.Damage;
import slayofcard.domain.condition.Condition;
import slayofcard.domain.condition.ConditionSet;

public class Combatant {
    private final ConditionSet conditions;
    private HealthPoints healthPoints;
    private Shield shield;

    private Combatant(HealthPoints healthPoints, Shield shield, ConditionSet conditionSet) {
        this.healthPoints = healthPoints;
        this.shield = shield;
        this.conditions = conditionSet;
    }

    public static Combatant from(int initialHealthPoints) {
        return new Combatant(
                new HealthPoints(initialHealthPoints),
                new Shield(0),
                new ConditionSet()
        );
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
        shield = shield.reinforced(amount);
    }

    public void receiveDamage(Damage damage) {
        healthPoints = healthPoints.receive(damage.reduceBy(shield));
        shield = shield.reduce(damage.absorbedPartBy(shield));
    }

    public boolean isDead() {
        return healthPoints.isDead();
    }
}
