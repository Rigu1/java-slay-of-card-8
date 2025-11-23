package slayofcard.domain.service.handler.effectHandler;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;
import slayofcard.domain.effect.Effect;

public class VulnerableHandler implements EffectHandler {
    @Override
    public void handle(Combatant target, Effect effect) {
        target.addCondition(ConditionType.VULNERABLE.create(effect.getAmount()));
    }
}
