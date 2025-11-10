package slayofcard.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class HealthPointsTest {

    @DisplayName("초기 체력이 양수가 아니라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void 초기_체력이_양수가_아니라면_예외가_발생한다(int initialHealthPoint) {
        assertThatThrownBy(() -> new HealthPoints(initialHealthPoint))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
