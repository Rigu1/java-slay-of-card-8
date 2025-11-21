package slayofcard.domain.cardpile;

import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;

public class Grave {
    private final List<Card> cards = new ArrayList<>();

    public void add(Card card) {
        cards.add(card);
    }

    public List<Card> flush() {
        List<Card> flushed = new ArrayList<>(cards);
        cards.clear();
        return flushed;
    }
}
