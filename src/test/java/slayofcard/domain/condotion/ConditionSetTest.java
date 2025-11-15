package slayofcard.domain.condotion;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.condition.ConditionSet;
import slayofcard.domain.condition.ConditionType;

public class ConditionSetTest {

    @DisplayName("상태이상을 추가한다")
    @Test
    void 상태이상을_추가한다() {
        ConditionSet conditionSet = new ConditionSet();

        conditionSet.add(ConditionType.POISON.create(2));

        assertThat(conditionSet)
                .extracting("conditions")
                .extracting(c -> ((Map<?, ?>) c).isEmpty())
                .isEqualTo(false);
    }

    @DisplayName("상태이상을 적용한 다음 스택은 줄어든다.")
    @Test
    void 상태이상을_적용한_다음_스택은_줄어든다() {
        ConditionSet conditionSet = new ConditionSet();

        conditionSet.add(ConditionType.POISON.create(2));
        conditionSet.consume(ConditionType.POISON);

        assertThat(conditionSet)
                .extracting("conditions")
                .extracting(c -> ((Map<?, ?>) c).isEmpty())
                .isEqualTo(false);
    }

    @DisplayName("스택이 0이 되면 상태이상을 삭제한다.")
    @Test
    void 스택이_0_이_되면_상태이상을_삭제한다() {
        ConditionSet conditionSet = new ConditionSet();

        conditionSet.add(ConditionType.POISON.create(1));
        conditionSet.consume(ConditionType.POISON);

        assertThat(conditionSet)
                .extracting("conditions")
                .extracting(c -> ((Map<?, ?>) c).isEmpty())
                .isEqualTo(true);
    }
}
