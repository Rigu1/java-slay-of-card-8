package slayofcard.domain.cardpile;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import slayofcard.domain.card.Card;

public class HandTest {
    Hand hand;

    private Card newCard(String name) {
        return new Card(name, 1, List.of());
    }

    @BeforeEach
    public void setUp() {
        hand = new Hand();
    }

    @DisplayName("손패 범위를 벗어난 인덱스로 카드를 사용하면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 2, 6})
    void 잘못된_인덱스로_카드를_사용하면_예외가_발생한다(int index) {
        hand.addCard(newCard("First"));

        assertThatThrownBy(() -> hand.useCard(index))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("손패가 가득 찬 상태에서 카드를 추가하면 예외가 발생한다.")
    @Test
    void 손패_최대_크기를_넘어서면_예외가_발생한다() {
        hand.addCard(newCard("First"));
        hand.addCard(newCard("Second"));
        hand.addCard(newCard("Third"));
        hand.addCard(newCard("Fourth"));
        hand.addCard(newCard("Fifth"));

        assertThatThrownBy(() -> hand.addCard(newCard("Sixth")))
                .isInstanceOf(IllegalStateException.class);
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
