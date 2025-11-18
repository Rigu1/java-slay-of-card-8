package slayofcard.domain.enemyBehavior;

import camp.nextstep.edu.missionutils.Randoms;

public class EnemyBehaviorGenerator {
    public EnemyBehaviorType generateIntent() {
        int index = getRandom();
        return EnemyBehaviorType.values()[index];
    }

    private int getRandom() {
        return Randoms.pickNumberInRange(0, 3);
    }
}
