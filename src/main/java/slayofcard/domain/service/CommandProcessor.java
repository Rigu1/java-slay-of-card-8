package slayofcard.domain.service;

import java.util.EnumMap;
import java.util.Map;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.command.Command;
import slayofcard.domain.command.CommandType;
import slayofcard.domain.service.dto.CommandResult;
import slayofcard.domain.service.handler.commandHandler.*;
import slayofcard.domain.service.handler.commandHandler.UseCommandHandler;

public class CommandProcessor {
    private final Map<CommandType, CommandHandler> HANDLERS = initializeHandlers();

    private Map<CommandType, CommandHandler> initializeHandlers() {
        Map<CommandType, CommandHandler> handlers = new EnumMap<>(CommandType.class);

        handlers.put(CommandType.USE, new UseCommandHandler());
        handlers.put(CommandType.INSPECT, new InspectCommandHandler());
        handlers.put(CommandType.INFO, new InfoCommandHandler());
        handlers.put(CommandType.END, new EndCommandHandler());
        handlers.put(CommandType.HELP, new HelpCommandHandler());

        return handlers;
    }

    public CommandResult handleCommand(
            Command command,
            BattleProcessor battle,
            Combatant player,
            Combatant enemy,
            Deck deck,
            Hand hand,
            Grave grave
    ) {
        CommandHandler handler = HANDLERS.get(command.type());
        return handler.handle(command, battle, player, enemy, deck, hand, grave);
    }
}
