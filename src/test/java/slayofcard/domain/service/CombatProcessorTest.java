package slayofcard.domain.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.AttackEffect;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.PoisonEffect;
import slayofcard.domain.effect.ReinforceEffect;
import slayofcard.domain.effect.VulnerableEffect;

class CombatProcessorTest {

    private CombatProcessor processor;
    private Combatant combatant;

    @BeforeEach
    void setUp() {
        processor = new CombatProcessor();
        combatant = Combatant.from(100);
    }

    @DisplayName("공격 효과를 적용하면 대상의 체력이 감소한다.")
    @Test
    void 공격_효과를_적용하면_대상의_체력이_감소한다() {
        Effect attackEffect = new AttackEffect(100);

        processor.applyEffect(combatant, attackEffect);

        assertTrue(combatant.isDead());
    }

    @DisplayName("방어 효과를 적용하면 대상이 피해를 방어한다.")
    @Test
    void 방어_효과를_적용하면_대상이_피해를_방어한다() {
        Effect reinforceEffect = new ReinforceEffect(50);
        processor.applyEffect(combatant, reinforceEffect);

        processor.applyEffect(combatant, new AttackEffect(100));
        assertFalse(combatant.isDead());

        processor.applyEffect(combatant, new AttackEffect(50));
        assertTrue(combatant.isDead());
    }

    @DisplayName("중독 효과를 적용하고 턴을 시작하면 중독 피해를 입는다.")
    @Test
    void 중독_효과를_적용하고_턴을_시작하면_중독_피해를_입는다() {
        Effect poisonEffect = new PoisonEffect(100);
        processor.applyEffect(combatant, poisonEffect);

        processor.processTurnStart(combatant);

        assertTrue(combatant.isDead());
    }

    @DisplayName("취약 효과를 적용하면 다음 공격 피해가 증가한다.")
    @Test
    void 취약_효과를_적용하면_다음_공격_피해가_증가한다() {
        processor.applyEffect(combatant, new VulnerableEffect(1));
        Effect weakAttack = new AttackEffect(70);

        processor.applyEffect(combatant, weakAttack);

        assertTrue(combatant.isDead());
    }
}