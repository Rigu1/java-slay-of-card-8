package slayofcard.domain.service;

import java.util.Map;
import slayofcard.domain.actionPoint.ActionPoint;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.service.dto.EnemyTurnResult;
import slayofcard.domain.service.dto.PlayerTurnResult;
import slayofcard.domain.turn.TurnType;

public class BattleProcessor {
    private final PlayerTurnProcessor playerTurnProcessor;
    private final EnemyTurnProcessor enemyTurnProcessor;
    private final CombatProcessor combatProcessor;
    private final ActionPoint actionPoint = new ActionPoint();

    private TurnType currentTurn = TurnType.PLAYER;

    public BattleProcessor(
            PlayerTurnProcessor playerTurnProcessor,
            EnemyTurnProcessor enemyTurnProcessor,
            CombatProcessor combatProcessor
    ) {
        this.playerTurnProcessor = playerTurnProcessor;
        this.enemyTurnProcessor = enemyTurnProcessor;
        this.combatProcessor = combatProcessor;
    }

    public TurnType currentTurn() {
        return currentTurn;
    }

    public void startPlayerTurn(Combatant player, Deck deck, Hand hand, Grave grave) {
        actionPoint.refill();
        playerTurnProcessor.startTurn(player, deck, hand, grave);
    }

    public void endPlayerTurn(Hand hand, Grave grave) {
        playerTurnProcessor.endTurn(hand, grave);
        currentTurn = currentTurn.swapTurn();
    }

    public PlayerTurnResult usePlayerCard(
            Combatant player,
            Combatant enemy,
            Hand hand,
            Grave grave,
            int handIndex
    ) {
        PlayerTurnResult result = playerTurnProcessor.useCard(
                player,
                enemy,
                hand,
                grave,
                actionPoint,
                handIndex
        );

        applyAllEffects(result.effectTargets());

        return result;
    }

    public EnemyTurnResult processEnemyTurn(Combatant enemy, Combatant player) {
        EnemyTurnResult result = enemyTurnProcessor.process(enemy, player);
        combatProcessor.applyEffect(result.target(), result.effect());

        currentTurn = currentTurn.swapTurn();

        return result;
    }

    private void applyAllEffects(Map<Effect, Combatant> effectTargets) {
        for (Map.Entry<Effect, Combatant> entry : effectTargets.entrySet()) {
            Effect effect = entry.getKey();
            Combatant target = entry.getValue();

            combatProcessor.applyEffect(target, effect);
        }
    }

    public int remainingActionPoint() {
        return actionPoint.current();
    }
}
