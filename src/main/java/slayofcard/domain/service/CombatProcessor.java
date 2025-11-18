package slayofcard.domain.service;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;
import slayofcard.domain.effect.Effect;

public class CombatProcessor {

    public void applyEffect(Combatant target, Effect effect) {
        switch (effect.type()) {
            case ATTACK -> {
                target.receiveAttack(effect.getAmount());
            }
            case REINFORCE -> {
                target.reinforced(effect.getAmount());
            }
            case POISON -> {
                target.addCondition(ConditionType.POISON.create(effect.getAmount()));
            }
            case VULNERABLE -> {
                target.addCondition(ConditionType.VULNERABLE.create(effect.getAmount()));
            }
            default -> {
                throw new IllegalArgumentException();
            }
        }
    }

    public void processTurnStart(Combatant combatant) {
        int damage = combatant.calculateTurnStartDamage();

        if (damage > 0) {
            combatant.receiveAttack(damage);
        }
    }
}