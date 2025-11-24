package controller;

import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;
import slayofcard.domain.card.StarterDeck;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.enemyBehavior.EnemyBehaviorEngine;
import slayofcard.domain.service.BattleProcessor;
import slayofcard.domain.service.CardPileProcessor;
import slayofcard.domain.service.CombatProcessor;
import slayofcard.domain.service.EnemyTurnProcessor;
import slayofcard.domain.service.PlayerTurnProcessor;
import slayofcard.domain.strategy.CardShuffleStrategy;
import slayofcard.domain.strategy.RandomCardShuffleStrategy;
import slayofcard.domain.strategy.RandomValueStrategy;
import slayofcard.domain.strategy.ValueGenerationStrategy;

public class GameFactory {

    public static GameState initialState() {
        Combatant player = Combatant.from(70);
        Combatant enemy = Combatant.from(60);

        Deck deck = new Deck(shuffledDefaultCards());
        Hand hand = new Hand();
        Grave grave = new Grave();

        return new GameState(player, enemy, deck, hand, grave);
    }

    public static BattleProcessor newBattleProcessor() {
        CardShuffleStrategy shuffle = new RandomCardShuffleStrategy();
        CardPileProcessor pile = new CardPileProcessor(shuffle);
        PlayerTurnProcessor playerTurn = new PlayerTurnProcessor(pile);

        ValueGenerationStrategy valueStrategy = new RandomValueStrategy();
        EnemyBehaviorEngine engine = new EnemyBehaviorEngine(valueStrategy);
        EnemyTurnProcessor enemyTurn = new EnemyTurnProcessor(engine);

        CombatProcessor combat = new CombatProcessor();

        return new BattleProcessor(playerTurn, enemyTurn, combat);
    }

    private static List<Card> shuffledDefaultCards() {
        List<Card> cards = new ArrayList<>(StarterDeck.DEFAULT.cards());
        CardShuffleStrategy shuffle = new RandomCardShuffleStrategy();
        return shuffle.shuffle(cards);
    }
}
