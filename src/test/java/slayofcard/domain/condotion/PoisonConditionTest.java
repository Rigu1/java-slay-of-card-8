package slayofcard.domain.condotion;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import slayofcard.domain.condition.PoisonCondition;

public class PoisonConditionTest {

    @DisplayName("상태이상의 스택이 0 이하라면 예외가 발생한다.")
    @Test
    void 상태이상의_스택이_0_이하라면_예외가_발생한다() {
        assertThatThrownBy(() -> new PoisonCondition(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("중독 상태이상은 스택만큼 피해를 준다.")
    @ParameterizedTest
    @ValueSource(ints = {1, 2})
    void 중독_상태이상은_스택만큼_피해를_준다(int stack) {
        PoisonCondition poisonCondition = new PoisonCondition(stack);

        assertEquals(stack, poisonCondition.onStartOfTurn());
    }
}
