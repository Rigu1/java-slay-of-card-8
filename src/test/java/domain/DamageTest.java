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

    @DisplayName("감소된 체력은 0보다 내려갈 수 없다.")
    @Test
    void 감소된_체력은_0보다_내려갈_수_없다() {
        int healthPoint = 10;
        int amount = 50;

        Damage damage = new Damage(amount);

        assertThat(damage.applyTo(healthPoint)).isZero();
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
