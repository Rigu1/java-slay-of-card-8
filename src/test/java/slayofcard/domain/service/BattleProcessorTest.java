package slayofcard.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.enemyBehavior.EnemyBehavior;
import slayofcard.domain.enemyBehavior.EnemyBehaviorEngine;
import slayofcard.domain.service.dto.EnemyTurnResult;
import slayofcard.domain.service.dto.PlayerTurnResult;
import slayofcard.domain.strategy.CardShuffleStrategy;
import slayofcard.domain.strategy.ValueGenerationStrategy;
import slayofcard.domain.turn.TurnType;

class BattleProcessorTest {

    @DisplayName("초기 턴은 플레이어 턴이다.")
    @Test
    void 초기_턴은_플레이어이다() {
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        assertEquals(TurnType.PLAYER, battle.currentTurn());
    }

    @DisplayName("플레이어 턴 종료 시 턴이 적으로 넘어간다.")
    @Test
    void 플레이어_턴_종료시_적_턴으로_넘어간다() {
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        battle.endPlayerTurn();

        assertEquals(TurnType.ENEMY, battle.currentTurn());
    }

    @DisplayName("적 턴 처리 후 턴이 다시 플레이어에게 넘어간다.")
    @Test
    void 적_턴_처리후_플레이어_턴으로_돌아온다() {
        BattleProcessor battle = newBattleProcessor(attackBehavior());

        Combatant enemy = Combatant.from(10);
        Combatant player = Combatant.from(10);

        battle.endPlayerTurn();
        battle.processEnemyTurn(enemy, player);

        assertEquals(TurnType.PLAYER, battle.currentTurn());
    }

    @DisplayName("플레이어가 공격 카드를 사용하면 해당 효과가 적에게 적용된다.")
    @Test
    void 플레이어_공격_카드_사용시_적에게_피해가_적용된다() {
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(5);

        Card attackCard = newCard(
                new Effect(EffectType.ATTACK, 5)
        );

        Hand hand = new Hand();
        hand.addCard(attackCard);

        Grave grave = new Grave();

        PlayerTurnResult result = battle.playPlayerCard(
                player,
                enemy,
                hand,
                grave,
                0
        );

        assertTrue(enemy.isDead());
        assertThat(result.effectTargets())
                .containsEntry(attackCard.getEffects().getFirst(), enemy);
    }

    @DisplayName("적 공격 시 플레이어가 공격을 받는다.")
    @Test
    void 적_턴에서는_정의된_행동대로_플레이어가_피해를_받는다() {
        BattleProcessor battle = newBattleProcessor(attackBehavior());

        Combatant enemy = Combatant.from(10);
        Combatant player = Combatant.from(5);

        EnemyTurnResult result = battle.processEnemyTurn(enemy, player);

        assertTrue(player.isDead());
        assertEquals(EffectType.ATTACK, result.effect().type());
        assertThat(result.target()).isSameAs(player);
    }

    private BattleProcessor newBattleProcessor(EnemyBehavior behavior) {
        CardShuffleStrategy shuffle = cards -> cards;
        CardPileProcessor cardPileProcessor = new CardPileProcessor(shuffle);
        PlayerTurnProcessor playerTurnProcessor = new PlayerTurnProcessor(cardPileProcessor);

        EnemyBehaviorEngine engine = fixedEngine(behavior);
        EnemyTurnProcessor enemyTurnProcessor = new EnemyTurnProcessor(engine);

        CombatProcessor combatProcessor = new CombatProcessor();

        return new BattleProcessor(playerTurnProcessor, enemyTurnProcessor, combatProcessor);
    }

    private EnemyBehavior anyEnemyBehavior() {
        return new EnemyBehavior(new Effect(EffectType.REINFORCE, 1));
    }

    private EnemyBehavior attackBehavior() {
        return new EnemyBehavior(new Effect(EffectType.ATTACK, 5));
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

    private Card newCard(Effect... effects) {
        return new Card("Strike", 1, List.of(effects));
    }
}
