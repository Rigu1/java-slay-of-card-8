package slayofcard.domain.combat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.Enemy;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CombatServiceTest {

    private final CombatService combatService = new CombatService();

    @DisplayName("지정된 대상에게 피해량만큼 피해를 준다.")
    @Test
    void 대상에게_피해량만큼_피해를_준다() {
        Enemy target = Enemy.from(3);

        combatService.attack(target, 3);

        assertTrue(target.isDead());
    }

    @DisplayName("지정된 대상의 살드를 증가시킨다.")
    @Test
    void 대상의_실드를_증가시킨다() {
        Enemy target = Enemy.from(1);

        combatService.reinforced(target, 3);
        combatService.attack(target, 3);

        assertFalse(target.isDead());
    }

    @DisplayName("지정된 대상에게 중독 상태를 부여한다.")
    @Test
    void 지정된_대상에게_중독_상태를_부여한다() {
        Enemy target = Enemy.from(3);

        combatService.applyPoison(target, 2);

        combatService.applyStartOfTurnEffects(target);
        assertFalse(target.isDead());

        combatService.applyStartOfTurnEffects(target);
        assertTrue(target.isDead());
    }

    @DisplayName("지정된 대상에게 취약 상태를 부여한다.")
    @Test
    void 지정된_대상에게_취약_상태를_부여한다() {
        Enemy normal = Enemy.from(3);
        Enemy vulnerable = Enemy.from(3);

        combatService.attack(normal, 2);

        combatService.applyVulnerable(vulnerable, 1);
        combatService.attack(vulnerable, 2);

        assertFalse(normal.isDead());
        assertTrue(vulnerable.isDead());
    }
}
