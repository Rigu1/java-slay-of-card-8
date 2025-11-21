package slayofcard.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomValueStrategy implements ValueGenerationStrategy {

    @Override
    public int generate(int min, int max) {
        return Randoms.pickNumberInRange(min, max);
    }
}
