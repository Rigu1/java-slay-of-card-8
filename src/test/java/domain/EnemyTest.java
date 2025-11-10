package domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EnemyTest {

    @DisplayName("HP 정보를 받아 살아있는 적을 생성한다.")
    @Test
    void HP_정보를_받아_적_객체를_생성한다() {
        int HealthPoints = 100;

        Enemy enemy = new Enemy(HealthPoints);

        assertFalse(enemy.isDead());
    }

    @DisplayName("적은 체력이 0 이하라면 사망한다.")
    @Test
    void 체력이_0_이라면_사망한다() {
        int HealthPoints = 0;

        Enemy enemy = new Enemy(HealthPoints);

        assertTrue(enemy.isDead());
    }

    @DisplayName("피해가 음수라면 예외가 발생한다.")
    @Test
    void 피해가_음수라면_예외가_발생한다() {
        int HealthPoints = 100;
        int damage = -50;

        Enemy enemy = new Enemy(HealthPoints);

        assertThatThrownBy(() -> enemy.takeDamage(damage))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("피해를 받아 체력이 감소되고 0 이하가 되면 사망한다.")
    @Test
    void 피해를_받아_체력이_감소되고_0_이하가_되면_사망한다() {
        int HealthPoints = 100;
        int damage = 50;

        Enemy enemy = new Enemy(HealthPoints);

        enemy.takeDamage(damage);
        assertFalse(enemy.isDead());

        enemy.takeDamage(damage);
        assertTrue(enemy.isDead());
    }
}
