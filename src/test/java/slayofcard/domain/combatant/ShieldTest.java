package slayofcard.domain.combatant;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ShieldTest {

    @DisplayName("실드가 범위(0 ~ 5)를 넘어가면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 6})
    void 실드가_범위를_넘어가면_예외가_발생한다(int amountOfShield) {
        assertThatThrownBy(() -> new Shield(amountOfShield))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("피해량이 실드보다 작으면 피해량만큼 흡수한다.")
    @Test
    void 피해량이_실드보다_작으면_피해량만큼_흡수한다() {
        Shield shield = new Shield(5);
        int amountOfDamage = 3;

        int absorbed = shield.absorbable(amountOfDamage);

        assertEquals(3,  absorbed);
    }

    @DisplayName("피해량이 실드와 같으면 전체를 흡수한다.")
    @Test
    void 피해량이_실드와_같으면_전체흡수() {
        Shield shield = new Shield(5);
        int amountOfDamage = 5;

        int absorbed = shield.absorbable(amountOfDamage);

        assertEquals(5,  absorbed);
    }

    @DisplayName("피해량이 실드보다 크면 실드 한도까지 흡수한다.")
    @Test
    void 피해량이_실드보다_크면_한도까지만_흡수한다() {
        Shield shield = new Shield(2);
        int amountOfDamage = 5;

        int absorbed = shield.absorbable(amountOfDamage);

        assertEquals(2,  absorbed);
    }
}
