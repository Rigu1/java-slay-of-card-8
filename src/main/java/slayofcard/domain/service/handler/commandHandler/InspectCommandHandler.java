package slayofcard.domain.service.handler.commandHandler;

import slayofcard.domain.card.Card;
import slayofcard.domain.cardpile.Deck;
import slayofcard.domain.cardpile.Grave;
import slayofcard.domain.cardpile.Hand;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.command.Command;
import slayofcard.domain.service.BattleProcessor;
import slayofcard.domain.service.dto.CommandResult;

public class InspectCommandHandler implements CommandHandler {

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
        int index = Integer.parseInt(command.arg()) - 1;
        Card card = hand.at(index);

        return CommandResult.message(card.toInspect());
    }
}

