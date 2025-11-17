package slayofcard.domain.combat;

import slayofcard.domain.Damage;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;

public class CombatService {
    public void attack(Combatant target, int amount) {
        int modified = target.applyConditionsOnHit(amount);

        Damage damage = new Damage(modified);
        target.receiveDamage(damage);
    }

    public void reinforced(Combatant target, int amount) {
        target.reinforced(amount);
    }

    public void applyPoison(Combatant target, int stacks) {
        target.addCondition(ConditionType.POISON.create(stacks));
    }

    public void applyVulnerable(Combatant target, int stacks) {
        target.addCondition(ConditionType.VULNERABLE.create(stacks));
    }

    public void applyStartOfTurnEffects(Combatant target) {
        int dotDamage = target.applyConditionsOnStartOfTurn();

        if (dotDamage <= 0) {
            return;
        }

        Damage damage = new Damage(dotDamage);
        target.receiveDamage(damage);
    }
}
