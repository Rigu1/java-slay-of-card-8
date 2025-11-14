package slayofcard.domain.condotion;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import slayofcard.domain.condition.PoisonCondition;
import slayofcard.domain.condition.VulnerableCondition;

public class VulnerableConditionTest {

    @DisplayName("상태이상의 스택이 0 이하라면 예외가 발생한다.")
    @Test
    void 상태이상의_스택이_0_이하라면_예외가_발생한다() {
        assertThatThrownBy(() -> new PoisonCondition(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("취약 상태이상은 피격 시 스택을 소모하여 절반(소수점 내림)의 데미지를 추가로 준다.")
    @ParameterizedTest
    @ValueSource(ints = {1, 2})
    void 취약_상태이상은_피격_시_스택을_소모하여_절반의_데미지를_추가로_준다(int stack) {
        int amountOfDamage = 10;

        VulnerableCondition vulnerableCondition = new VulnerableCondition(stack);

        assertEquals(15, vulnerableCondition.onHit(amountOfDamage));
    }
}
