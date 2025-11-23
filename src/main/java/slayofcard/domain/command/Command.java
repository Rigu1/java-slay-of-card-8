package slayofcard.domain.command;

public class Command {

    private final CommandType type;
    private final String arg;

    public Command(CommandType type, String arg) {
        this.type = type;
        this.arg = arg;
    }

    public CommandType type() {
        return type;
    }

    public String arg() {
        return arg;
    }

    public boolean hasArg() {
        return arg != null;
    }

    public int requiredIntArg() {
        if (arg == null) {
            throw new IllegalArgumentException();
        }
        return parseInt(arg);
    }

    public Integer optionalIntArg() {
        if (arg == null) {
            return null;
        }
        return parseInt(arg);
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
