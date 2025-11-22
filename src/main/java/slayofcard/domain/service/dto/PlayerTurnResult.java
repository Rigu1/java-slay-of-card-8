package slayofcard.domain.service.dto;

import java.util.Map;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;

public record PlayerTurnResult(Map<Effect, Combatant> effectTargets) {
}