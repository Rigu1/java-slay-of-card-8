package slayofcard.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import slayofcard.domain.card.Card;

public class RandomCardShuffleStrategy implements CardShuffleStrategy {

    @Override
    public List<Card> shuffle(List<Card> cards) {
        List<Card> copy = new ArrayList<>(cards);
        return Randoms.shuffle(copy);
    }
}
