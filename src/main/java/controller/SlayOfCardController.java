package controller;

import slayofcard.domain.command.Command;
import slayofcard.domain.command.CommandParser;
import slayofcard.domain.service.BattleProcessor;
import slayofcard.domain.service.CommandProcessor;
import slayofcard.domain.service.dto.CommandResult;
import slayofcard.domain.service.dto.EnemyTurnResult;
import slayofcard.domain.turn.TurnType;
import ui.InputView;
import ui.OutputView;

public class SlayOfCardController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    private final CommandParser parser = new CommandParser();
    private final CommandProcessor commandProcessor = new CommandProcessor();

    private final BattleProcessor battle = GameFactory.newBattleProcessor();
    private final GameState state = GameFactory.initialState();

    public void run() {
        outputView.printIntro();

        int turn = 1;
        while (isBattleContinuing()) {
            if (startPlayerTurn(turn)) {
                break;
            }

            runPlayerTurn();
            if (state.enemy().isDead()) {
                break;
            }

            runEnemyTurn();
            turn++;
        }

        inputView.close();
    }

    private boolean isBattleContinuing() {
        return !state.player().isDead() && !state.enemy().isDead();
    }

    private boolean startPlayerTurn(int turn) {
        battle.startPlayerTurn(state.player(), state.deck(), state.hand(), state.grave());

        if (state.player().isDead()) {
            return true;
        }

        outputView.printMessage("플레이어 HP: " + state.player());
        outputView.printMessage("적 HP: " + state.enemy());
        outputView.printTurnHeader(turn);

        outputView.printActionPoint(battle.remainingActionPoint());
        outputView.printHand(state.hand());

        return false;
    }

    private void runPlayerTurn() {
        while (battle.currentTurn() == TurnType.PLAYER) {
            String line = readCommandLineOrRetry();
            if (line == null) {
                continue;
            }
            handlePlayerCommand(line);
        }
    }

    private String readCommandLineOrRetry() {
        String line = inputView.readCommandLine();
        if (line == null || line.isBlank()) {
            outputView.printBlankError();
            return null;
        }
        return line;
    }

    private void handlePlayerCommand(String line) {
        try {
            Command command = parser.parse(line);
            CommandResult result = commandProcessor.handleCommand(
                    command,
                    battle,
                    state.player(),
                    state.enemy(),
                    state.deck(),
                    state.hand(),
                    state.grave()
            );

            outputView.printCommandResult(result);
            printHandAndApAfterAction(result);

            if (result.turnEnded()) {
                return;
            }

            outputView.printSeparator();

        } catch (RuntimeException e) {
            outputView.printError(e);
        }
    }

    private void printHandAndApAfterAction(CommandResult result) {
        if (!result.hasAction()) {
            return;
        }
        outputView.printActionPoint(battle.remainingActionPoint());
        outputView.printHand(state.hand());
    }

    private void runEnemyTurn() {
        outputView.printEnemyTurnHeader();

        EnemyTurnResult enemyResult =
                battle.processEnemyTurn(state.enemy(), state.player());

        outputView.printEnemyTurnResult(enemyResult);

        outputView.printMessage("플레이어 HP: " + state.player());
        outputView.printMessage("적 HP: " + state.enemy());

        outputView.printSeparator();
    }
}
