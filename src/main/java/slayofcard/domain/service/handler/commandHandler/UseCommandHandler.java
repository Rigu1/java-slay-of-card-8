package slayofcard.domain.service.handler.commandHandler;

import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.command.Command;
import slayofcard.domain.service.BattleProcessor;
import slayofcard.domain.service.dto.CommandResult;

public class UseCommandHandler implements CommandHandler {

    @Override
    public CommandResult handle(
            Command command,
            BattleProcessor battle,
            Combatant player,
            Combatant enemy,
            Deck deck,
            Hand hand,
            Grave grave
    ) {
        int index = command.requiredIntArg() - 1;

        return CommandResult.action(
                battle.usePlayerCard(player, enemy, hand, grave, index)
        );
    }
}
