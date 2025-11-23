package slayofcard.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.command.Command;
import slayofcard.domain.command.CommandType;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;
import slayofcard.domain.enemyBehavior.EnemyBehavior;
import slayofcard.domain.enemyBehavior.EnemyBehaviorEngine;
import slayofcard.domain.service.dto.CommandResult;
import slayofcard.domain.service.dto.PlayerTurnResult;
import slayofcard.domain.strategy.CardShuffleStrategy;
import slayofcard.domain.strategy.ValueGenerationStrategy;
import slayofcard.domain.turn.TurnType;

class CommandProcessorTest {

    @DisplayName("명령의 인덱스가 손패 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @EnumSource(
            value = CommandType.class,
            names = {"USE", "INSPECT"})
    void 명령의_인덱스가_손패_범위를_벗어나면_예외가_발생한다(CommandType type) {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Deck deck = new Deck(List.of());
        Hand hand = new Hand();
        Grave grave = new Grave();

        Command command = new Command(type, "0");

        assertThatThrownBy(() ->
                processor.handleCommand(command, battle, player, enemy, deck, hand, grave)
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("use 명령을 처리하면 카드가 사용되고 action 결과를 반환한다.")
    @Test
    void use_명령을_입력받아_손패의_카드_사용하기() {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Hand hand = new Hand();
        Grave grave = new Grave();
        Deck deck = new Deck(List.of());

        Effect attack = new Effect(EffectType.ATTACK, 3);
        Card strike = new Card("Strike", 1, List.of(attack));
        hand.addCard(strike);

        Command command = new Command(CommandType.USE, "0");

        CommandResult result = processor.handleCommand(
                command, battle, player, enemy, deck, hand, grave
        );

        assertTrue(result.hasAction());

        PlayerTurnResult actionResult = result.action();
        assertThat(actionResult.effectTargets())
                .containsEntry(attack, enemy);
    }

    @DisplayName("inspect 인자가 있으면 해당 카드 정보를 반환한다.")
    @Test
    void inspect_명령을_입력받아_손패의_카드_정보_조회하기() {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Deck deck = new Deck(List.of());
        Hand hand = new Hand();
        Grave grave = new Grave();

        Card bash = new Card("Bash", 2, List.of());
        hand.addCard(bash);

        Command command = new Command(CommandType.INSPECT, "0");

        CommandResult result = processor.handleCommand(
                command, battle, player, enemy, deck, hand, grave
        );

        assertTrue(result.hasMessage());
        assertEquals(bash.toString(), result.message());
    }

    @DisplayName("info 명령을 처리하면 덱에 남아있는 카드 목록을 반환한다.")
    @Test
    void info_명령은_덱을_반환한다() {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Deck deck = new Deck(List.of(
                new Card("First", 1, List.of()),
                new Card("Second", 1, List.of())
        ));
        Hand hand = new Hand();
        Grave grave = new Grave();

        Command command = new Command(CommandType.INFO, null);

        CommandResult result = processor.handleCommand(
                command, battle, player, enemy, deck, hand, grave
        );

        assertTrue(result.hasMessage());
        assertEquals(deck.toString(), result.message());
    }

    @DisplayName("end 명령을 처리하면 턴이 적에게 넘어가고 turnEnded 결과를 반환한다.")
    @Test
    void end_명령은_턴을_종료시킨다() {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Deck deck = new Deck(List.of());
        Hand hand = new Hand();
        Grave grave = new Grave();

        assertEquals(TurnType.PLAYER, battle.currentTurn());

        Command command = new Command(CommandType.END, null);

        CommandResult result = processor.handleCommand(
                command, battle, player, enemy, deck, hand, grave
        );

        assertTrue(result.turnEnded());
        assertEquals(TurnType.ENEMY, battle.currentTurn());
    }

    @DisplayName("help 명령을 처리하면 도움말 메시지를 반환한다.")
    @Test
    void help_명령은_도움말을_반환한다() {
        CommandProcessor processor = new CommandProcessor();
        BattleProcessor battle = newBattleProcessor(anyEnemyBehavior());

        Combatant player = Combatant.from(10);
        Combatant enemy = Combatant.from(10);

        Deck deck = new Deck(List.of());
        Hand hand = new Hand();
        Grave grave = new Grave();

        Command command = new Command(CommandType.HELP, null);

        CommandResult result = processor.handleCommand(
                command, battle, player, enemy, deck, hand, grave
        );

        assertTrue(result.hasMessage());
        assertEquals(CommandType.helpMessage(), result.message());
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
