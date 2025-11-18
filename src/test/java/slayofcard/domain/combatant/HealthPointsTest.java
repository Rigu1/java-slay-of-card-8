package slayofcard.domain.combatant;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class HealthPointsTest {
    private static final int DEFAULT_INITIAL_HP = 10;

    @DisplayName("초기 체력이 양수가 아니라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void 초기_체력이_양수가_아니라면_예외가_발생한다(int initialHealthPoint) {
        assertThatThrownBy(() -> new HealthPoints(initialHealthPoint))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("현재 체력이 음수라면 예외가 발생한다.")
    @Test
    void 현재_체력이_음수라면_예외가_발생한다() {
        assertThatThrownBy(() -> new HealthPoints(DEFAULT_INITIAL_HP, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("현재 체력이 0 이라면 사망한다.")
    @Test
    void 현재_체력이_0_이라면_사망한다() {
        HealthPoints healthPoints = new HealthPoints(DEFAULT_INITIAL_HP, 0);

        assertTrue(healthPoints.isDead());
    }

    @DisplayName("현재 체력이 0보다 많다면 살아있다.")
    @Test
    void 현재_체력이_0보다_많다면_살아있다() {
        HealthPoints healthPoints = new HealthPoints(DEFAULT_INITIAL_HP, 1);

        assertFalse(healthPoints.isDead());
    }
}
