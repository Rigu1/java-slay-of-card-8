package domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DamageTest {
    @DisplayName("피해가 음수라면 예외가 발생한다.")
    @Test
    void 피해가_음수라면_예외가_발생한다() {
        int amount = -50;

        assertThatThrownBy(() -> new Damage(amount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("피해만큼 체력을 감소시킨다.")
    @Test
    void 피해만큼_체력을_감소시킨다() {
        int healthPoint = 100;
        int amount = 50;

        Damage damage = new Damage(amount);

        assertEquals(healthPoint - amount, damage.applyTo(healthPoint));
    }
}
