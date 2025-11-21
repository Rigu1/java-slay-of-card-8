package slayofcard.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;

public class CardPileProcessorTest {

    private Card newCard(String name) {
        return new Card(name, 1, List.of());
    }

    @DisplayName("덱에서 카드를 드로우해 손패에 추가한다.")
    @Test
    void 덱에서_카드를_드로우해_손패에_추가한다() {
        Card first = newCard("First");
        Card second = newCard("Second");

        Deck deck = new Deck(List.of(first, second));
        Hand hand = new Hand();
        Grave grave = new Grave();

        CardPileProcessor processor = new CardPileProcessor();
        processor.drawIntoHand(deck, hand, grave);

        assertEquals(second, hand.useCard(0));

        assertEquals(first, deck.drawCard());
    }

    @DisplayName("덱이 비어있으면 무덤을 덱으로 옮긴 뒤 드로우한다.")
    @Test
    void 덱이_비어있으면_무덤을_덱으로_옮긴_뒤_드로우한다() {
        Deck deck = new Deck(new ArrayList<>());
        Hand hand = new Hand();
        Grave grave = new Grave();

        Card first = newCard("GraveFirst");
        Card second = newCard("GraveSecond");

        grave.add(first);
        grave.add(second);

        CardPileProcessor processor = new CardPileProcessor();
        processor.drawIntoHand(deck, hand, grave);

        assertEquals(second, hand.useCard(0));

        assertEquals(first, deck.drawCard());

        assertThat(grave.flush()).isEmpty();
    }

    @DisplayName("손패가 가득 차 있으면 드로우한 카드는 무덤으로 간다.")
    @Test
    void 손패가_가득_차있으면_드로우한_카드는_무덤으로_간다() {
        Hand hand = new Hand();
        Grave grave = new Grave();

        for (int i = 1; i <= 5; i++) {
            hand.addCard(newCard("Card" + i));
        }

        Card overflow = newCard("Overflow");
        Deck deck = new Deck(new ArrayList<>(List.of(overflow)));

        CardPileProcessor processor = new CardPileProcessor();
        processor.drawIntoHand(deck, hand, grave);

        List<Card> flushed = grave.flush();
        assertEquals(overflow, flushed.getFirst());
    }

    @DisplayName("손패에서 카드를 사용하면 무덤으로 이동한다.")
    @Test
    void 손패에서_카드를_사용하면_무덤으로_이동한다() {
        Hand hand = new Hand();
        Grave grave = new Grave();
        CardPileProcessor processor = new CardPileProcessor();

        Card first = newCard("First");
        Card second = newCard("Second");

        hand.addCard(first);
        hand.addCard(second);

        processor.useCard(0, hand, grave);

        List<Card> flushed = grave.flush();
        assertEquals(first, flushed.getFirst());

        assertEquals(second, hand.useCard(0));
    }

    @DisplayName("무덤의 카드들을 덱으로 옮긴다.")
    @Test
    void 무덤의_카드들을_덱으로_옮긴다() {
        Grave grave = new Grave();
        Deck deck = new Deck(new ArrayList<>());
        CardPileProcessor processor = new CardPileProcessor();

        Card first = newCard("First");
        Card second = newCard("Second");
        grave.add(first);
        grave.add(second);

        processor.refillDeckFromGrave(deck, grave);

        assertEquals(second, deck.drawCard());
        assertEquals(first, deck.drawCard());

        assertThat(grave.flush()).isEmpty();
    }
}
