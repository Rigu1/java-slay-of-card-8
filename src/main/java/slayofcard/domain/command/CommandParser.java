package slayofcard.domain.command;

public class CommandParser {
    private static final String DELIMITER = " ";

    public Command parse(String input) {
        String[] tokens = tokenize(input);
        CommandType type = parseCommandType(tokens[0]);
        String arg = parseArg(tokens);
        return new Command(type, arg);
    }
    private String[] tokenize(String input) {
        validateNotBlank(input);
        String[] tokens = input.trim().split(DELIMITER);
        validateTokenCount(tokens.length);
        return tokens;
    }

    private CommandType parseCommandType(String keyword) {
        CommandType type = CommandType.fromKeyword(keyword);
        validateExists(type);
        return type;
    }

    private String parseArg(String[] tokens) {
        if (tokens.length == 2) {
            return tokens[1];
        }
        return null;
    }

    private void validateTokenCount(int length) {
        if (length == 0 || length > 2) {
            throw new IllegalArgumentException();
        }
 }

    private void validateNotBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private void validateExists(CommandType type) {
        if (type == null) {
            throw new IllegalArgumentException();
        }
    }
}
