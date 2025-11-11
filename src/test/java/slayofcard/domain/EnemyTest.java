package slayofcard.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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
}
