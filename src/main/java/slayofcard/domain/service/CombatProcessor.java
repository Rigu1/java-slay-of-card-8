package slayofcard.domain.service;

import java.util.EnumMap;
import java.util.Map;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.service.handler.*;

public class CombatProcessor {

    private static final Map<EffectType, EffectHandler> HANDLERS = initializeHandlers();

    private static Map<EffectType, EffectHandler> initializeHandlers() {
        Map<EffectType, EffectHandler> handlers = new EnumMap<>(EffectType.class);

        handlers.put(EffectType.ATTACK, new AttackHandler());
        handlers.put(EffectType.REINFORCE, new ReinforceHandler());
        handlers.put(EffectType.POISON, new PoisonHandler());
        handlers.put(EffectType.VULNERABLE, new VulnerableHandler());

        return handlers;
    }

    public void applyEffect(Combatant target, Effect effect) {
        EffectHandler handler = HANDLERS.get(effect.type());

        handler.handle(target, effect);
    }

    public void processTurnStart(Combatant combatant) {
        int damage = combatant.calculateTurnStartDamage();

        if (damage > 0) {
            combatant.receiveAttack(damage);
        }
    }
}