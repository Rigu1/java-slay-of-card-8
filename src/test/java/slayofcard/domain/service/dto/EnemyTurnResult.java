package slayofcard.domain.service.dto;

import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;

public record EnemyTurnResult(Effect effect, Combatant target) {
}
