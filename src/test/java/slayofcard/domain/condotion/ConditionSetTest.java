package slayofcard.domain.condotion;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @DisplayName("취약 상태는 공격 시 피해를 1.5배로 만들고, 적용할 때마다 스택을 1씩 소모한다.")
    @Test
    void applyOnHit_vulnerable_피해증가_및_스택소모() {
        ConditionSet set = new ConditionSet();
        set.add(ConditionType.VULNERABLE.create(1));

        int first = set.applyOnHit(10);
        int second = set.applyOnHit(10);

        assertEquals(15, first);
        assertEquals(10, second);
    }

    @DisplayName("중독 상태는 공격 시 피해에 영향을 주지 않고, 공격으로 스택도 소모되지 않는다.")
    @Test
    void applyOnHit_poison_피해영향없고_소모되지_않음() {
        ConditionSet set = new ConditionSet();
        set.add(ConditionType.POISON.create(3));

        int first = set.applyOnHit(10);
        int second = set.applyOnHit(10);

        assertEquals(10, first);
        assertEquals(10, second);
    }

    @DisplayName("중독 상태는 턴 시작마다 스택만큼 피해를 주고, 호출할 때마다 스택을 1씩 소모한다.")
    @Test
    void applyOnStartOfTurn_poison_도트피해_및_스택소모() {
        ConditionSet set = new ConditionSet();
        set.add(ConditionType.POISON.create(2));

        int first = set.applyOnStartOfTurn();
        int second = set.applyOnStartOfTurn();
        int third = set.applyOnStartOfTurn();

        assertEquals(2, first);
        assertEquals(1, second);
        assertEquals(0, third);
    }

    @DisplayName("취약 상태는 턴 시작 시 아무 피해도 주지 않고, 턴 시작으로는 소모되지 않는다.")
    @Test
    void applyOnStartOfTurn_vulnerable_영향없음_및_소모되지_않음() {
        ConditionSet set = new ConditionSet();
        set.add(ConditionType.VULNERABLE.create(1));

        int first = set.applyOnStartOfTurn();
        int second = set.applyOnStartOfTurn();

        assertThat(first).isZero();
        assertThat(second).isZero();
    }
}
