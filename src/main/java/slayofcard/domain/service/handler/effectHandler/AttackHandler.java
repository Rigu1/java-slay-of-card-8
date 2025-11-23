package slayofcard.domain.service.handler.effectHandler;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;

public class AttackHandler implements EffectHandler {
    @Override
    public void handle(Combatant target, Effect effect) {
        target.receiveAttack(effect.getAmount());
    }
}