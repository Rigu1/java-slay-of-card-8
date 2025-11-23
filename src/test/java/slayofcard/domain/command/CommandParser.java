package slayofcard.domain.command;

public class CommandParser {

    public Command parse(String input) {
        validateNotBlank(input);

        String[] tokens = input.trim().split("\\s+");
        String keyword = tokens[0];
        CommandType type = CommandType.fromKeyword(keyword);
        validateExists(type);

        String value = tokens[1];

        return new Command(type, value);
    }

    private String extractArg(String[] tokens) {
        if (tokens.length > 1) {
            return tokens[1];
        }
        return null;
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
