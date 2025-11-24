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
        return cards.removeLast();
    }

    public void addCard(Card newCard) {
        cards.add(newCard);
    }

    public void addCards(List<Card> newCards) {
        cards.addAll(newCards);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "(없음)";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cards.size(); i++) {
            sb.append(i + 1)
                    .append(". ")
                    .append(cards.get(i))
                    .append("\n");
        }
        return sb.toString().trim();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
