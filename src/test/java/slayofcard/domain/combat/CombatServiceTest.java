package slayofcard.domain.combat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import slayofcard.domain.combatant.Combatant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CombatServiceTest {

    private final CombatService combatService = new CombatService();

    @DisplayName("지정된 대상에게 피해량만큼 피해를 준다.")
    @Test
    void 대상에게_피해량만큼_피해를_준다() {
        Combatant target = Combatant.from(3);

        combatService.attack(target, 3);

        assertTrue(target.isDead());
    }

    @DisplayName("지정된 대상의 살드를 증가시킨다.")
    @Test
    void 대상의_실드를_증가시킨다() {
        Combatant target = Combatant.from(1);

        combatService.reinforced(target, 3);
        combatService.attack(target, 3);

        assertFalse(target.isDead());
    }

    @DisplayName("지정된 대상에게 중독 상태를 부여한다.")
    @Test
    void 지정된_대상에게_중독_상태를_부여한다() {
        Combatant target = Combatant.from(3);

        combatService.applyPoison(target, 2);

        combatService.applyStartOfTurnEffects(target);
        assertFalse(target.isDead());

        combatService.applyStartOfTurnEffects(target);
        assertTrue(target.isDead());
    }

    @DisplayName("지정된 대상에게 취약 상태를 부여한다.")
    @ParameterizedTest
    @CsvSource({
            "false, false",
            "true,  true"
    })
    void 지정된_대상에게_취약_상태를_부여한다(boolean vulnerableApplied, boolean expectedDead) {
        Combatant target = Combatant.from(3);

        if (vulnerableApplied) {
            combatService.applyVulnerable(target, 1);
        }

        combatService.attack(target, 2);

        assertEquals(expectedDead, target.isDead());
    }
}
