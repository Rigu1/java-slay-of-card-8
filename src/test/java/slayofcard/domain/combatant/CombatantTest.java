package slayofcard.domain.combatant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import slayofcard.domain.Damage;
import slayofcard.domain.condition.ConditionType;

public class CombatantTest {

    @DisplayName("HP 정보를 받아 살아있는 적을 생성한다.")
    @Test
    void HP_정보를_받아_적_객체를_생성한다() {
        int healthPoint = 100;

        Combatant combatant = Combatant.from(healthPoint);

        assertFalse(combatant.isDead());
    }

    @DisplayName("적은 피해를 받아 체력이 0 이하가 되면 사망한다.")
    @Test
    void 적은_피해를_받아_체력이_0_이하가_되면_사망한다() {
        int healthPoint = 5;
        int amountOfDamage = 5;

        Combatant combatant = Combatant.from(healthPoint);
        Damage damage = new Damage(amountOfDamage);

        combatant.receiveDamage(damage);

        assertTrue(combatant.isDead());
    }

    @DisplayName("피해 적용 전 실드를 소모해 피해를 흡수한다.")
    @ParameterizedTest
    @CsvSource(value = {
            "4,false",
            "3,false",
            "2,true",
            "1,true",
            "0,true"
    }, delimiter = ',')
    void 피해_적용_전_실드로_피해를_흡수한다(int amountOfShield, boolean expected) {
        int healthPoint = 1;
        int amountOfDamage = 3;

        Combatant combatant = Combatant.from(healthPoint);
        Damage damage = new Damage(amountOfDamage);

        combatant.reinforced(amountOfShield);
        combatant.receiveDamage(damage);

        assertEquals(expected, combatant.isDead());
    }
}
