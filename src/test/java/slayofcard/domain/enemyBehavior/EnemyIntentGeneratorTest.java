package slayofcard.domain.enemyBehavior;

import static org.junit.jupiter.api.Assertions.assertEquals;

import camp.nextstep.edu.missionutils.test.Assertions;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class EnemyIntentGeneratorTest {

    @DisplayName("랜덤 값에 따라 적 행동 타입을 결정한다.")
    @ParameterizedTest
    @CsvSource(value = {
            "0,ATTACK",
            "1,REINFORCE",
            "2,POISON",
            "3,VULNERABLE"
    }, delimiter = ',')
    void 랜덤_값에_따라_적_행동_타입을_결정한다(int index, EnemyBehaviorType expected) {
        EnemyBehaviorGenerator generator = new EnemyBehaviorGenerator();

        List<EnemyBehaviorType> result = new ArrayList<>();

        Assertions.assertRandomNumberInRangeTest(
                () ->
                        result.add(generator.generateIntent()),
                index
        );

        assertEquals(expected, result.getFirst());
    }
}
