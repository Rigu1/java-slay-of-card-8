package slayofcard.domain.service;

import java.util.LinkedHashMap;
import java.util.Map;
import slayofcard.domain.actionPoint.ActionPoint;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.service.dto.PlayerTurnResult;

public class PlayerTurnProcessor {
    private static final int DRAW_PER_TURN = 3;

    private final CardPileProcessor cardPileProcessor;

    public PlayerTurnProcessor(CardPileProcessor cardPileProcessor) {
        this.cardPileProcessor = cardPileProcessor;
    }

    public void startTurn(Combatant player, Deck deck, Hand hand, Grave grave) {
        applyTurnStartEffects(player);
        drawCards(deck, hand, grave);
    }

    public void endTurn(Hand hand, Grave grave) {
        cardPileProcessor.discardHand(hand, grave);
    }

    private void applyTurnStartEffects(Combatant player) {
        int damage = player.calculateTurnStartDamage();
        if (damage > 0) {
            player.receiveAttack(damage);
        }
    }

    private void drawCards(Deck deck, Hand hand, Grave grave) {
        for (int i = 0; i < DRAW_PER_TURN; i++) {
            cardPileProcessor.drawIntoHand(deck, hand, grave);
        }
    }

    public PlayerTurnResult useCard(
            Combatant player,
            Combatant enemy,
            Hand hand,
            Grave grave,
            ActionPoint actionPoint,
            int handIndex
    ) {
        Card used = cardPileProcessor.useCard(handIndex, hand, grave);

        actionPoint.use(used.cost());

        Map<Effect, Combatant> effectTargets = new LinkedHashMap<>();
        for (Effect effect : used.getEffects()) {
            Combatant target = pickTarget(effect, player, enemy);
            effectTargets.put(effect, target);
        }

        return new PlayerTurnResult(effectTargets);
    }

    private Combatant pickTarget(Effect effect, Combatant player, Combatant enemy) {
        if (effect.type() == EffectType.REINFORCE) {
            return player;
        }
        return enemy;
    }
}
