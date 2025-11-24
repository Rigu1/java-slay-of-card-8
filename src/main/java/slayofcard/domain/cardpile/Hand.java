package slayofcard.domain.cardpile;

import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;

public class Hand {
    private static final int MAX_HAND_SIZE = 5;
    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public Card useCard(int index) {
        validateIndex(index);
        return cards.remove(index);
    }

    public List<Card> flush() {
        List<Card> flushed = new ArrayList<>(cards);
        cards.clear();
        return flushed;
    }

    public Card at(int index) {
        validateIndex(index);
        return cards.get(index);
    }

    public boolean isFull() {
        return cards.size() == MAX_HAND_SIZE;
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= this.cards.size()) {
            throw new IllegalArgumentException();
        }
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

    private boolean isEmpty() {
        return cards.isEmpty();
    }
}
