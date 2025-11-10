package slayofcard.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ShieldTest {

    @DisplayName("실드가 음수라면 예외가 발생한다.")
    @Test
    void 실드가_음수라면_예외가_발생한다() {
        int amountOfShield = -1;

        assertThatThrownBy(() -> new Shield(amountOfShield))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실드로 피해를 흡수한다.")
    @Test
    void 실드로_피해를_흡수한다() {
        Shield shield = new Shield(1);
        Damage damage = new Damage(2);

        Damage remainingDamage = shield.absorb(damage);

        assertEquals(99, remainingDamage.applyTo(100));
    }

    @DisplayName("흡수 후에는 실드가 소모된다")
    @Test
    void 흡수_후에는_실드가_소모된다() {
        Shield shield = new Shield(1);
        Damage damage = new Damage(1);

        Damage firstRemainingDamage = shield.absorb(damage);
        assertEquals(100, firstRemainingDamage.applyTo(100));

        Damage secondRemainingDamage = shield.absorb(damage);
        assertEquals(99, secondRemainingDamage.applyTo(100));
    }
}
