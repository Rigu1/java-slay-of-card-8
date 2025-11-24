package ui;

import global.message.SlayOfCardMessage;
import java.util.Map;
import java.util.StringJoiner;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.service.dto.CommandResult;
import slayofcard.domain.service.dto.EnemyTurnResult;
import slayofcard.domain.service.dto.PlayerTurnResult;

public class OutputView {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printIntro() {
        System.out.println(SlayOfCardMessage.INTRO.getText());
    }

    public void printTurnHeader(int turn) {
        System.out.printf(SlayOfCardMessage.TURN_HEADER_FORMAT.getText(), turn);
        System.out.println();
    }

    public void printEnemyTurnHeader() {
        System.out.println(SlayOfCardMessage.ENEMY_TURN_HEADER.getText());
    }

    public void printCommandResult(CommandResult result) {
        if (result.hasMessage()) {
            printMessage(result.message());
            return;
        }
        if (result.hasAction()) {
            printMessage(formatPlayerAction(result.action()));
        }
    }

    public void printEnemyTurnResult(EnemyTurnResult result) {
        printMessage(formatEnemyAction(result));
    }

    public void printError(RuntimeException e) {
        if (e instanceof IllegalStateException) {
            printMessage(SlayOfCardMessage.ERROR_NOT_ENOUGH_AP.getText());
            return;
        }
        if (looksLikeIndexError(e)) {
            printMessage(SlayOfCardMessage.ERROR_INVALID_HAND_INDEX.getText());
            return;
        }
        printMessage(SlayOfCardMessage.ERROR_INVALID_COMMAND.getText());
    }

    public void printBlankError() {
        printMessage(SlayOfCardMessage.ERROR_BLANK_INPUT.getText());
    }

    private String formatPlayerAction(PlayerTurnResult result) {
        return "카드 사용 → " + effectsLine(result.effectTargets());
    }

    private String formatEnemyAction(EnemyTurnResult result) {
        return "적 행동: " + effectText(result.effect(), result.target());
    }

    private String effectsLine(Map<Effect, Combatant> effectTargets) {
        if (effectTargets.isEmpty()) {
            return "효과 없음";
        }

        StringJoiner joiner = new StringJoiner(", ");
        for (Effect effect : effectTargets.keySet()) {
            joiner.add(effectText(effect));
        }
        return joiner.toString();
    }

    private String effectText(Effect effect) {
        return effect.type().getText(effect.getAmount());
    }

    private String effectText(Effect effect, Combatant target) {
        return effectText(effect);
    }

    private boolean looksLikeIndexError(RuntimeException e) {
        return e instanceof IndexOutOfBoundsException || e instanceof NumberFormatException;
    }

    public void printHand(Hand hand) {
        printMessage("hand:");
        printMessage(hand.toString());
    }

    public void printActionPoint(int actionPoint) {
        printMessage("행동력: " + actionPoint);
    }

    public void printSeparator() {
        printMessage("------------------------------------");
    }
}
