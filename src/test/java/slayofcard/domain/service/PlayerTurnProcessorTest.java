package slayofcard.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import slayofcard.domain.actionPoint.ActionPoint;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.condition.ConditionType;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.service.dto.PlayerTurnResult;
import slayofcard.domain.strategy.CardShuffleStrategy;

class PlayerTurnProcessorTest {
    PlayerTurnProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PlayerTurnProcessor((new CardPileProcessor(dummyShuffle())));
    }

    @DisplayName("턴 시작 시 플레이어의 상태 이상 피해를 먼저 적용한다.")
    @Test
    void 턴_시작에_상태이상_피해를_먼저_적용한다() {
        Deck deck = new Deck(List.of(
                newCard("First"),
                newCard("Second"),
                newCard("Third")
        ));
        Hand hand = new Hand();
        Grave grave = new Grave();

        Combatant player = Combatant.from(3);
        player.addCondition(ConditionType.POISON.create(3));

        processor.startTurn(player, deck, hand, grave);

        assertTrue(player.isDead());
    }

    @DisplayName("턴 시작 시 3장의 카드를 드로우한다.")
    @Test
    void 턴_시작시_3장_드로우한다() {
        Card first = newCard("First");
        Card second = newCard("Second");
        Card third = newCard("Third");

        Deck deck = new Deck(List.of(first, second, third));
        Hand hand = new Hand();
        Grave grave = new Grave();
        Combatant player = Combatant.from(10);

        processor.startTurn(player, deck, hand, grave);

        assertEquals(third, hand.useCard(0));
        assertEquals(second, hand.useCard(0));
        assertEquals(first, hand.useCard(0));
    }

    @DisplayName("행동력이 부족하면 카드를 사용할 수 없다.")
    @Test
    void 행동력이_부족하면_예외가_발생한다() {
        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        ActionPoint actionPoint = new ActionPoint();
        Card heavyCard = new Card("Heavy", 4, List.of());

        Hand hand = new Hand();
        Grave grave = new Grave();
        hand.addCard(heavyCard);

        assertThatThrownBy(() -> processor.useCard(player, enemy, hand, grave, actionPoint, 0))
                .isInstanceOf(IllegalStateException.class);
    }

    @DisplayName("카드를 사용하면 해당 카드의 효과와 타겟을 반환한다.")
    @Test
    void 카드를_사용하면_해당_카드의_효과와_타겟을_반환한다() {
        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);
        ActionPoint actionPoint = new ActionPoint();

        Card attackCard = newCard("Strike", new Effect(EffectType.ATTACK, 5));

        Hand hand = new Hand();
        Grave grave = new Grave();
        hand.addCard(attackCard);

        PlayerTurnResult result = processor
                .useCard(player, enemy, hand, grave, actionPoint, 0);

        Effect effect = attackCard.getEffects().getFirst();

        assertThat(result.effectTargets())
                .hasSize(1)
                .containsEntry(effect, enemy);
    }

    @DisplayName("강화 효과는 플레이어를 타겟으로 한다.")
    @Test
    void 강화효과는_플레이어를_대상으로_한다() {
        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);
        ActionPoint actionPoint = new ActionPoint();

        Card reinforceCard = newCard("Defend",
                new Effect(EffectType.REINFORCE, 3)
        );

        Hand hand = new Hand();
        Grave grave = new Grave();
        hand.addCard(reinforceCard);

        PlayerTurnResult result = processor.useCard(player, enemy, hand, grave, actionPoint, 0);

        Effect effect = reinforceCard.getEffects().getFirst();

        assertThat(result.effectTargets().get(effect))
                .isSameAs(player);
    }

    @DisplayName("공격/중독/취약 효과는 적을 대상으로 한다.")
    @ParameterizedTest
    @EnumSource(
            value = EffectType.class,
            names = {"ATTACK", "POISON", "VULNERABLE"}
    )
    void 공격_및_디버프_효과는_적을_대상으로_한다(EffectType type) {
        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);
        ActionPoint actionPoint = new ActionPoint();

        Card card = newCard("Skill", new Effect(type, 5));

        Hand hand = new Hand();
        Grave grave = new Grave();
        hand.addCard(card);

        PlayerTurnResult result = processor.useCard(player, enemy, hand, grave, actionPoint, 0);

        Effect effect = card.getEffects().getFirst();

        assertThat(result.effectTargets())
                .containsEntry(effect, enemy);
    }

    private Card newCard(String name, Effect... effects) {
        return new Card(name, 1, List.of(effects));
    }

    private CardShuffleStrategy dummyShuffle() {
        return cards -> cards;
    }
}
