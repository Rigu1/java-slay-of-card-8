package slayofcard.domain;

import slayofcard.domain.condition.Condition;
import slayofcard.domain.condition.ConditionSet;

public class Enemy {
    private HealthPoints healthPoints;
    private Shield shield;
    private ConditionSet conditions;

    private Enemy(HealthPoints healthPoints, Shield shield, ConditionSet conditionSet) {
        this.healthPoints = healthPoints;
        this.shield = shield;
        this.conditions = conditionSet;
    }

    public static Enemy from(int initialHealthPoints) {
        return new Enemy(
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
