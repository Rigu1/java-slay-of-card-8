package slayofcard.domain.cardpile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.card.Card;

public class DeckTest {

    private Card newCard(String name) {
        return new Card(name, 1, List.of());
    }

    @DisplayName("카드를 드로우한다.")
    @Test
    void 카드를_드로우한다() {
        Card firstCard = newCard("First");
        Card secondCard = newCard("second");

        Deck deck = new Deck(List.of(firstCard, secondCard));

        assertEquals(secondCard, deck.drawCard());
        assertEquals(firstCard, deck.drawCard());
    }

    @DisplayName("카드를 덱에 추가한다.")
    @Test
    void 카드를_덱에_추가한다() {
        Card addedCard = newCard("Added");
        Deck deck = new Deck(new ArrayList<>());

        deck.addCard(addedCard);

        assertEquals(addedCard, deck.drawCard());
    }

    @DisplayName("카드들을 덱에 추가한다.")
    @Test
    void 카드들을_덱에_추가한다() {
        List<Card> addedCards = List.of(
                newCard("First"),
                newCard("Second")
        );

        Deck deck = new Deck(new ArrayList<>());
        deck.addCards(addedCards);

        assertEquals(addedCards.getLast(), deck.drawCard());
        assertEquals(addedCards.getFirst(), deck.drawCard());
    }
}
