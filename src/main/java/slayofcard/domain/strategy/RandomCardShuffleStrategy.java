package slayofcard.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import slayofcard.domain.card.Card;

public class RandomCardShuffleStrategy implements CardShuffleStrategy {

    @Override
    public List<Card> shuffle(List<Card> cards) {
        return Randoms.shuffle(cards);
    }
}
