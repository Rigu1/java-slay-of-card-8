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

    @DisplayName("중독 상태는 턴 시작마다 피해를 주고 HP에 적용한다.")
    @Test
    void 중독_상태는_턴_시작마다_피해를_주고_HP에_적용한다() {
        Combatant combatant = Combatant.from(2);

        combatant.addCondition(ConditionType.POISON.create(2));
        int damage = combatant.applyConditionsOnStartOfTurn();
        combatant.receiveDamage(new Damage(damage));

        assertTrue(combatant.isDead());
    }

    @DisplayName("취약 상태는 공격 시 피해를 증가시킨다.")
    @Test
    void 취약_상태는_공격_피해를_증가시킨다() {
        Combatant combatant = Combatant.from(15);

        combatant.addCondition(ConditionType.VULNERABLE.create(1));
        int damage = combatant.applyConditionsOnHit(10);
        combatant.receiveDamage(new Damage(damage));

        assertTrue(combatant.isDead());
    }

    @DisplayName("동일한 상태 이상을 여러 번 추가하면 스택이 합산된다.")
    @Test
    void 동일_상태를_여러번_추가하면_스택이_합산된다() {
        Combatant combatant = Combatant.from(10);

        combatant.addCondition(ConditionType.POISON.create(1));
        combatant.addCondition(ConditionType.POISON.create(2));

        int first = combatant.applyConditionsOnStartOfTurn();
        int second = combatant.applyConditionsOnStartOfTurn();
        int third = combatant.applyConditionsOnStartOfTurn();

        assertEquals(3, first);
        assertEquals(2, second);
        assertEquals(1, third);
    }
}
