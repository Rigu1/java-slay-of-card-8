package slayofcard.domain.combat;

import slayofcard.domain.Damage;
import slayofcard.domain.Enemy;
import slayofcard.domain.condition.ConditionType;

public class CombatService {
    public void attack(Enemy target, int amount) {
        int modified = target.applyConditionsOnHit(amount);

        Damage damage = new Damage(modified);
        target.receiveDamage(damage);
    }

    public void reinforced(Enemy target, int amount) {
        target.reinforced(amount);
    }

    public void applyPoison(Enemy target, int stacks) {
        target.addCondition(ConditionType.POISON.create(stacks));
    }

    public void applyVulnerable(Enemy target, int stacks) {
        target.addCondition(ConditionType.VULNERABLE.create(stacks));
    }

    public void applyStartOfTurnEffects(Enemy target) {
        int dotDamage = target.applyConditionsOnStartOfTurn();

        if (dotDamage <= 0) {
            return;
        }

        Damage damage = new Damage(dotDamage);
        target.receiveDamage(damage);
    }
}
