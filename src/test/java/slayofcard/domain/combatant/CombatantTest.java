package slayofcard.domain.combatant;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CombatantTest {

    @DisplayName("HP 정보를 받아 살아있는 적을 생성한다.")
    @Test
    void HP_정보를_받아_적_객체를_생성한다() {
        int healthPoint = 100;

        Combatant combatant = Combatant.from(healthPoint);

        assertFalse(combatant.isDead());
    }

    @DisplayName("피해를 받아 체력이 0 이하가 되면 사망한다.")
    @Test
    void 피해를_받아_체력이_0_이하가_되면_사망한다() {
        int healthPoint = 5;
        int amountOfDamage = 5;

        Combatant combatant = Combatant.from(healthPoint);

        combatant.receiveAttack(amountOfDamage);

        assertTrue(combatant.isDead());
    }
}
