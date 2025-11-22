package slayofcard.domain.actionPoint;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ActionPointTest {

    @DisplayName("소모할 행동력이 음수이면 예외가 발생한다.")
    @Test
    void 소모할_행동력이_음수면_예외가_발생한다() {
        ActionPoint actionPoint = new ActionPoint();

        assertThatThrownBy(() -> actionPoint.use(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("행동력보다 큰 cost를 사용하려 하면 예외가 발생한다.")
    @Test
    void 행동력_부족시_예외발생() {
        ActionPoint actionPoint = new ActionPoint();

        assertThatThrownBy(() -> actionPoint.use(4))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("AP");
    }

    @DisplayName("턴 시작 시 행동력이 기본값으로 초기화 된다.")
    @Test
    void 턴_시작_시_행동력을_최대치로_초기화한다() {
        ActionPoint actionPoint = new ActionPoint();

        actionPoint.use(2);
        actionPoint.refill();

        assertThat(actionPoint.isUsable(3)).isTrue();
    }

    @DisplayName("행동력을 사용하면 감소한다.")
    @Test
    void 행동력을_사용하면_감소한다() {
        ActionPoint actionPoint = new ActionPoint();

        actionPoint.use(1);

        assertTrue(actionPoint.isUsable(2));
    }
}
