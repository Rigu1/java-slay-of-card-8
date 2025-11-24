package slayofcard.domain.card;

import java.util.ArrayList;
import java.util.List;

public enum StarterDeck {
    DEFAULT(List.of(
            CardType.STRIKE,
            CardType.STRIKE,
            CardType.STRIKE,
            CardType.DEFEND,
            CardType.DEFEND,
            CardType.BASH,
            CardType.POISON_DAGGER
    ));

    private final List<CardType> types;

    StarterDeck(List<CardType> types) {
        this.types = types;
    }

    public List<Card> cards() {
        List<Card> cards = new ArrayList<>();
        for (CardType type : types) {
            cards.add(type.create());
        }
        return cards;
    }
}
