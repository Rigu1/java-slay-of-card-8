package slayofcard.domain.enemyBehavior;

import camp.nextstep.edu.missionutils.Randoms;

public class EnemyBehaviorGenerator {
    public EnemyBehavior generateIntent() {
        EnemyBehaviorType randomType = pickRandomType();
        int randomAmount = Randoms.pickNumberInRange(randomType.minAmount(), randomType.maxAmount());
        return new EnemyBehavior(randomType, randomAmount);
    }

    private EnemyBehaviorType pickRandomType() {
        EnemyBehaviorType[] behaviorTypes = EnemyBehaviorType.values();
        int index = Randoms.pickNumberInRange(0, behaviorTypes.length - 1);
        return behaviorTypes[index];
    }
}
