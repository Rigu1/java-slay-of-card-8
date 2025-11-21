package slayofcard.domain.cardpile;

import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;

public class Hand {
    private static final int MAX_HAND_SIZE = 5;
    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        validateSize();
        this.cards.add(card);
    }

    public Card useCard(int index) {
        validateIndex(index);
        return cards.remove(index);
    }

    private void validateSize() {
        if ((cards.size() >= MAX_HAND_SIZE)) {
            throw new IllegalStateException();
        }
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= this.cards.size()) {
            throw new IllegalArgumentException();
        }
    }
}
