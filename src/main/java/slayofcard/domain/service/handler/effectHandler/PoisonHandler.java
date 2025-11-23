package slayofcard.domain.service.handler.effectHandler;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;
import slayofcard.domain.effect.Effect;

public class PoisonHandler implements EffectHandler{
    @Override
    public void handle(Combatant target, Effect effect) {
        target.addCondition(ConditionType.POISON.create(effect.getAmount()));
    }
}
