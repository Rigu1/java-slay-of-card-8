package slayofcard.domain.service.effectHandler;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;

public interface EffectHandler {
    void handle(Combatant target, Effect effect);
}
