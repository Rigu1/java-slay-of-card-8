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
}
