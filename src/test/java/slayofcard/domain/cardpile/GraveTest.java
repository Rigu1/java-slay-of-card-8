package slayofcard.domain.cardpile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.card.Card;

public class GraveTest {
    Grave grave = new Grave();

    @BeforeEach
    void setUp() {
        grave = new Grave();
    }

    private Card newCard(String name) {
        return new Card(name, 1, List.of());
    }

    @DisplayName("카드를 무덤에 추가한다.")
    @Test
    void 카드를_무덤에_추가한다() {
        Card card = newCard("Added");

        grave.add(card);

        assertEquals(card, grave.flush().getFirst());
    }

    @DisplayName("무덤의 카드들을 배출한다.")
    @Test
    void 무덤의_카드들을_배출한다() {
        Card firstCard = newCard("First");
        Card secondCard = newCard("Second");

        grave.add(firstCard);
        grave.add(secondCard);

        List<Card> result = grave.flush();

        assertThat(result).extracting("name")
                .containsExactly("First", "Second");
    }
}
