package slayofcard.domain.service;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.enemyBehavior.EnemyBehavior;
import slayofcard.domain.enemyBehavior.EnemyBehaviorEngine;
import slayofcard.domain.service.dto.EnemyTurnResult;

public class EnemyTurnProcessor {

    private final EnemyBehaviorEngine behaviorEngine;

    public EnemyTurnProcessor(EnemyBehaviorEngine behaviorEngine) {
        this.behaviorEngine = behaviorEngine;
    }

    public EnemyTurnResult process(Combatant enemy, Combatant player) {
        applyTurnStartEffects(enemy);

        EnemyBehavior behavior = behaviorEngine.generateIntent();
        Effect effect = behavior.getEffect();

        Combatant target = pickTarget(effect, enemy, player);

        return new EnemyTurnResult(effect, target);
    }

    private void applyTurnStartEffects(Combatant enemy) {
        int damage = enemy.calculateTurnStartDamage();

        if (damage > 0) {
            enemy.receiveAttack(damage);
        }
    }

    private Combatant pickTarget(Effect effect, Combatant enemy, Combatant player) {
        if (effect.type() == EffectType.REINFORCE) {
            return enemy;
        }

        return player;
    }
}
