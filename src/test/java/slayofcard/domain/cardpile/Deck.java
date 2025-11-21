package slayofcard.domain.cardpile;

import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;

public class Deck {
    private final List<Card> cards;

    public Deck(List<Card> cards) {
        this.cards = new ArrayList<>(cards);
    }

    public Card drawCard() {
        return this.cards.removeLast();
    }

    public void addCard(Card newCard) {
        this.cards.add(newCard);
    }

    public void addCards(List<Card> newCards) {
        this.cards.addAll(newCards);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
