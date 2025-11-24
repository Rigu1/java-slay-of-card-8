package slayofcard.domain.combatant;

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

    public int calculateTurnStartDamage() {
        return conditions.calculateTurnStartDamage();
    }

    public void reinforced(int amount) {
        survivability.reinforce(amount);
    }

    public void receiveAttack(int amount) {
        int finalAmount = conditions.calculateIncomingDamage(amount);
        Damage damage = new Damage(finalAmount);
        survivability.receiveDamage(damage);
    }

    public boolean isDead() {
        return survivability.isDead();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(hp());
        sb.append(blockText());
        sb.append(conditionsText());
        return sb.toString();
    }

    private String hp() {
        return survivability.currentHp() + "/" + survivability.maxHp();
    }

    private String blockText() {
        if (survivability.block() <= 0) {
            return "";
        }
        return ", Block " + survivability.block();
    }

    private String conditionsText() {
        String summary = conditions.toString();
        if (summary == null || summary.isBlank()) {
            return "";
        }
        return " (" + summary + ")";
    }
}
