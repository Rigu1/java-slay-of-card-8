package slayofcard.domain.strategy;

import java.util.List;
import slayofcard.domain.card.Card;

public interface CardShuffleStrategy {
    List<Card> shuffle(List<Card> cards);
}
