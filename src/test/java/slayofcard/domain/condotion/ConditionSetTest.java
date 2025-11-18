package slayofcard.domain.condotion;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import slayofcard.domain.condition.ConditionSet;
import slayofcard.domain.condition.ConditionType;

public class ConditionSetTest {

    @DisplayName("동일한 상태 이상을 여러 번 추가하면 스택이 합산된다.")
    @Test
    void 동일한_상태_이상을_여러_번_추가하면_스택이_합산된다() {
        ConditionSet conditions = new ConditionSet();

        conditions.add(ConditionType.POISON.create(2));
        conditions.add(ConditionType.POISON.create(3));

        assertEquals(5, conditions.calculateTurnStartDamage());
    }

    @DisplayName("상태이상이 적용되면 스택이 감소한다.")
    @Test
    void 상태이상이_적용되면_스택이_감소한다() {
        ConditionSet conditions = new ConditionSet();

        conditions.add(ConditionType.POISON.create(2));

        int first = conditions.calculateTurnStartDamage();
        int second = conditions.calculateTurnStartDamage();

        assertEquals(2, first);
        assertEquals(1, second);
    }

    @DisplayName("취약 상태는 공격 시 피해를 1.5배로 만들고, 적용할 때마다 스택을 1씩 소모한다.")
    @Test
    void 취약_상태는_공격_시_피해를_증가시키고_스택을_소모한다() {
        ConditionSet conditions = new ConditionSet();
        conditions.add(ConditionType.VULNERABLE.create(1));

        int first = conditions.calculateIncomingDamage(10);
        int second = conditions.calculateIncomingDamage(10);

        assertEquals(15, first);
        assertEquals(10, second);
    }

    @DisplayName("중독 상태는 공격 시 피해에 영향을 주지 않고, 공격으로 스택이 소모되지 않는다.")
    @Test
    void 중독_상태는_공격_시_피해에_영향을_주지_않고_공격으로_스택이_소모되지_않는다() {
        ConditionSet conditions = new ConditionSet();
        conditions.add(ConditionType.POISON.create(3));

        int first = conditions.calculateIncomingDamage(10);
        int second = conditions.calculateIncomingDamage(10);

        assertEquals(10, first);
        assertEquals(10, second);
    }

    @DisplayName("중독 상태는 턴 시작마다 스택만큼 피해를 주고, 호출할 때마다 스택을 1씩 소모한다.")
    @Test
    void 중독_상태는_턴_시작마다_스택만큼_피해를_주고_호출할_때마다_스택을_소모한다() {
        ConditionSet conditions = new ConditionSet();
        conditions.add(ConditionType.POISON.create(2));

        int first = conditions.calculateTurnStartDamage();
        int second = conditions.calculateTurnStartDamage();
        int third = conditions.calculateTurnStartDamage();

        assertEquals(2, first);
        assertEquals(1, second);
        assertEquals(0, third);
    }

    @DisplayName("취약 상태는 턴 시작 시 아무 피해도 주지 않고, 턴 시작으로는 소모되지 않는다.")
    @Test
    void 취약_상태는_턴_시작_시_아무_피래도_주지_않고_턴_시작으로는_소모되지_않는다() {
        ConditionSet conditions = new ConditionSet();
        conditions.add(ConditionType.VULNERABLE.create(1));

        int first = conditions.calculateTurnStartDamage();
        int second = conditions.calculateTurnStartDamage();

        assertThat(first).isZero();
        assertThat(second).isZero();
    }
}
