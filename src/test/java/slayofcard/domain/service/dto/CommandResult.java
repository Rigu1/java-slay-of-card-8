package slayofcard.domain.service.dto;

public final class CommandResult {

    private final String message;
    private final PlayerTurnResult playerTurnResult;
    private final boolean turnEnded;

    private CommandResult(String message, PlayerTurnResult playerTurnResult, boolean turnEnded) {
        this.message = message;
        this.playerTurnResult = playerTurnResult;
        this.turnEnded = turnEnded;
    }

    public static CommandResult message(String message) {
        return new CommandResult(message, null, false);
    }

    public static CommandResult action(PlayerTurnResult result) {
        return new CommandResult(null, result, false);
    }

    public static CommandResult endTurn() {
        return new CommandResult("턴 종료", null, true);
    }

    public boolean hasMessage() {
        return message != null;
    }

    public String message() {
        return message;
    }

    public boolean hasAction() {
        return playerTurnResult != null;
    }

    public PlayerTurnResult action() {
        return playerTurnResult;
    }

    public boolean turnEnded() {
        return turnEnded;
    }
}
