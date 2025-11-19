package slayofcard.domain.card;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;

public class CardTest {
    private final List<Effect> testEffects = List.of(
            EffectType.ATTACK.create(3),
            EffectType.VULNERABLE.create(1)
    );

    @DisplayName("Card는 이름, 코스트, 효과목록을 받아 생성된다")
    @Test
    void 이름_코스트_효과목록_입력받기() {
        String cardName = "Test Strike";
        int cardCost = 1;

        Card card = new Card(cardName, cardCost, testEffects);

        assertEquals(testEffects, card.getEffects());
        assertThat(card.getEffects()).hasSize(2);
    }
}
