package slayofcard.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.enemyBehavior.EnemyBehavior;
import slayofcard.domain.enemyBehavior.EnemyBehaviorEngine;
import slayofcard.domain.service.dto.EnemyTurnResult;
import slayofcard.domain.strategy.ValueGenerationStrategy;

public class EnemyTurnProcessorTest {

    @DisplayName("턴 시작 시 적의 상태 이상 피해를 먼저 적용한다.")
    @Test
    void 턴_시작에_상태_피해를_먼저_적용한다() {
        Combatant enemy = Combatant.from(3);
        enemy.addCondition(ConditionType.POISON.create(3));

        Combatant player = Combatant.from(10);
        EnemyBehavior behavior = new EnemyBehavior(new Effect(EffectType.REINFORCE, 1));
        EnemyBehaviorEngine engine = fixedEngine(behavior);
        EnemyTurnProcessor processor = new EnemyTurnProcessor(engine);

        processor.process(enemy, player);

        assertTrue(enemy.isDead());
    }

    @DisplayName("강화 효과는 적 자신을 대상으로 한다.")
    @Test
    void 강화_효과는_적_자신을_대상으로_한다() {
        Combatant enemy = Combatant.from(10);
        Combatant player = Combatant.from(10);

        EnemyBehavior behavior = new EnemyBehavior(new Effect(EffectType.REINFORCE, 3));
        EnemyBehaviorEngine engine = fixedEngine(behavior);
        EnemyTurnProcessor processor = new EnemyTurnProcessor(engine);

        EnemyTurnResult result = processor.process(enemy, player);

        assertThat(result.target()).isSameAs(enemy);
        assertEquals(EffectType.REINFORCE, result.effect().type());
    }

    @DisplayName("공격 및 디버프 효과는 플레이어를 대상으로 한다.")
    @ParameterizedTest
    @EnumSource(
            value = EffectType.class,
            names = {"ATTACK", "POISON", "VULNERABLE"}
    )
    void 공격_및_디버프_효과는_플레이어를_대상으로_한다(EffectType type) {
        Combatant enemy = Combatant.from(100);
        Combatant player = Combatant.from(100);

        EnemyBehavior behavior = new EnemyBehavior(new Effect(type, 5));
        EnemyTurnProcessor processor = new EnemyTurnProcessor(fixedEngine(behavior));

        EnemyTurnResult result = processor.process(enemy, player);

        assertThat(result.target()).isSameAs(player);
        assertEquals(type, result.effect().type());
    }

    private EnemyBehaviorEngine fixedEngine(EnemyBehavior behavior) {
        return new EnemyBehaviorEngine(dummyStrategy()) {
            @Override
            public EnemyBehavior generateIntent() {
                return behavior;
            }
        };
    }

    private ValueGenerationStrategy dummyStrategy() {
        return (min, max) -> min;
    }
}
