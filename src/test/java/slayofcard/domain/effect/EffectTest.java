package slayofcard.domain.effect;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class EffectTest {

    @DisplayName("효과의 양이 0 이하라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void amount가_0_이하라면_예외가_발생한다(int amount) {
        assertThatThrownBy(() -> EffectType.ATTACK.create(amount))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
