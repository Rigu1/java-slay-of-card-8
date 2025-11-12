package slayofcard.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ConditionTest {

    @DisplayName("중독 스택이 0 이하라면 예외가 발생한다.")
    @Test
    void 중독_스택이_0_이하라면_예외가_발생한다() {
        assertThatThrownBy(() -> Condition.of(ConditionType.POISON, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("poison 상태 이상은 스택만큼 피해를 준다.")
    @ParameterizedTest
    @ValueSource(ints = {1, 2})
    void poison_상태는_스택만큼_피해를_준다(int stack) {
        Condition condition = Condition.of(ConditionType.POISON, stack);

        assertEquals(stack, condition.tickDamage());
    }
}
