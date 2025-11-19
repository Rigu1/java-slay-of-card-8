package slayofcard.domain.enemyBehavior;

import static org.junit.jupiter.api.Assertions.assertEquals;

import camp.nextstep.edu.missionutils.test.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import slayofcard.domain.effect.EffectType;

public class EnemyBehaviorGeneratorTest {

    @DisplayName("랜덤 값에 따라 행동 타입과 수치를 정확히 결정한다.")
    @ParameterizedTest
    @CsvSource(value = {
            "0,3,ATTACK,3",
            "2,3,POISON,3",
            "0,5,ATTACK,5"
    }, delimiter = ',')
    void 랜덤_값에_따라_행동_타입과_수치를_결정한다(
            int typeIndex,
            int amountValue,
            EffectType expectedType,
            int expectedAmount
    ) {
        EnemyBehaviorGenerator generator = new EnemyBehaviorGenerator();

        Assertions.assertRandomNumberInRangeTest(
                () -> {
                    EnemyBehavior result = generator.generateIntent();

                    assertEquals(expectedType, result.getEffect().type());
                    assertEquals(expectedAmount, result.getEffect().getAmount());
                },
                typeIndex,
                amountValue
        );
    }
}