package slayofcard.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import slayofcard.domain.condition.ConditionType;

public class EnemyTest {

    @DisplayName("HP 정보를 받아 살아있는 적을 생성한다.")
    @Test
    void HP_정보를_받아_적_객체를_생성한다() {
        int healthPoint = 100;

        Enemy enemy = Enemy.from(healthPoint);

        assertFalse(enemy.isDead());
    }

    @DisplayName("적은 피해를 받아 체력이 0 이하가 되면 사망한다.")
    @Test
    void 적은_피해를_받아_체력이_0_이하가_되면_사망한다() {
        int healthPoint = 5;
        int amountOfDamage = 5;

        Enemy enemy = Enemy.from(healthPoint);
        Damage damage = new Damage(amountOfDamage);

        enemy.receiveDamage(damage);

        assertTrue(enemy.isDead());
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

        Enemy enemy = Enemy.from(healthPoint);
        Damage damage = new Damage(amountOfDamage);

        enemy.reinforced(amountOfShield);
        enemy.receiveDamage(damage);

        assertEquals(expected, enemy.isDead());
    }

    @DisplayName("중독 상태는 턴 시작마다 피해를 주고 HP에 적용한다.")
    @Test
    void 중독_상태는_턴_시작마다_피해를_주고_HP에_적용한다() {
        Enemy enemy = Enemy.from(2);

        enemy.addCondition(ConditionType.POISON.create(2));
        int damage = enemy.applyConditionsOnStartOfTurn();
        enemy.receiveDamage(new Damage(damage));

        assertTrue(enemy.isDead());
    }

    @DisplayName("취약 상태는 공격 시 피해를 증가시킨다.")
    @Test
    void 취약_상태는_공격_피해를_증가시킨다() {
        Enemy enemy = Enemy.from(15);

        enemy.addCondition(ConditionType.VULNERABLE.create(1));
        int damage = enemy.applyConditionsOnHit(10);
        enemy.receiveDamage(new Damage(damage));

        assertTrue(enemy.isDead());
    }

    @DisplayName("동일한 상태 이상을 여러 번 추가하면 스택이 합산된다.")
    @Test
    void 동일_상태를_여러번_추가하면_스택이_합산된다() {
        Enemy enemy = Enemy.from(10);

        enemy.addCondition(ConditionType.POISON.create(1));
        enemy.addCondition(ConditionType.POISON.create(2));

        int first = enemy.applyConditionsOnStartOfTurn();
        int second = enemy.applyConditionsOnStartOfTurn();
        int third = enemy.applyConditionsOnStartOfTurn();

        assertEquals(3, first);
        assertEquals(2, second);
        assertEquals(1, third);
    }
}
