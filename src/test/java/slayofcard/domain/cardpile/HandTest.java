package slayofcard.domain.cardpile;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import slayofcard.domain.card.Card;

public class HandTest {
    Hand hand;

    @BeforeEach
    public void setUp() {
        hand = new Hand();
    }

    private Card newCard(String name) {
        return new Card(name, 1, List.of());
    }

    @DisplayName("손패 범위를 벗어난 인덱스로 카드를 사용하면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 2, 6})
    void 잘못된_인덱스로_카드를_사용하면_예외가_발생한다(int index) {
        hand.addCard(newCard("First"));

        assertThatThrownBy(() -> hand.useCard(index))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("손패가 가득 찬 상태인지 확인한다.")
    @Test
    void 손패가_가득_찬_상태인지_확인한다() {
        hand.addCard(newCard("First"));
        hand.addCard(newCard("Second"));
        hand.addCard(newCard("Third"));
        hand.addCard(newCard("Fourth"));
        hand.addCard(newCard("Fifth"));

        assertTrue(hand.isFull());
    }

    @DisplayName("드로우한 카드를 손패에 추가한다.")
    @Test
    void 드로우한_카드를_손패에_추가한다() {
        Card first = newCard("First");
        Card second = newCard("Second");

        hand.addCard(first);
        hand.addCard(second);

        assertEquals(first, hand.useCard(0));
        assertEquals(second, hand.useCard(0));
    }

    @DisplayName("사용한 카드를 버린다.")
    @Test
    void 사용한_카드를_버린다() {
        Card first = newCard("First");
        Card second = newCard("Second");
        Card third = newCard("Third");

        hand.addCard(first);
        hand.addCard(second);
        hand.addCard(third);

        assertEquals(second, hand.useCard(1));
        assertEquals(first, hand.useCard(0));
        assertEquals(third, hand.useCard(0));
    }
}
