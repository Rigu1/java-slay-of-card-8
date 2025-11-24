package slayofcard.domain.service;

import java.util.List;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.strategy.CardShuffleStrategy;

public class CardPileProcessor {
    CardShuffleStrategy cardShuffleStrategy;

    public CardPileProcessor(CardShuffleStrategy cardShuffleStrategy) {
        this.cardShuffleStrategy = cardShuffleStrategy;
    }

    public void drawIntoHand(Deck deck, Hand hand, Grave grave) {
        if (deck.isEmpty()) {
            refillDeckFromGrave(deck, grave);
        }

        Card drawn = deck.drawCard();

        if (hand.isFull()) {
            grave.add(drawn);
            return;
        }

        hand.addCard(drawn);
    }

    public Card useCard(int index, Hand hand, Grave grave) {
        Card used = hand.useCard(index);
        grave.add(used);
        return used;
    }

    public void discardHand(Hand hand, Grave grave) {
        List<Card> flushed = hand.flush();
        for (Card card : flushed) {
            grave.add(card);
        }
    }

    public void refillDeckFromGrave(Deck deck, Grave grave) {
        List<Card> flushed = grave.flush();
        List<Card> shuffled = cardShuffleStrategy.shuffle(flushed);
        deck.addCards(shuffled);
    }
}
