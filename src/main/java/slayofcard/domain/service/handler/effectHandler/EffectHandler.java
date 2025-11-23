package slayofcard.domain.service.handler.effectHandler;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;

public interface EffectHandler {
    void handle(Combatant target, Effect effect);
}
