package slayofcard.domain.card;

import java.util.List;
import slayofcard.domain.effect.Effect;

public class Card {
    private final String name;
    private final int cost;
    private final List<Effect> effects;

    public Card(String name, int cost, List<Effect> effects) {
        this.name = name;
        this.cost = cost;
        this.effects = effects;
    }

    public int cost() {
        return cost;
    }

    public List<Effect> getEffects() {
        return effects;
    }

    @Override
    public String toString() {
        return name + " (" + cost + ")";
    }

    public String toInspect() {
        return String.format(
                "[%s]%n- 코스트: %d%n- 효과: %s",
                name, cost, effectsText()
        );
    }

    private String effectsText() {
        Effect first = effects.getFirst();
        if (effects.size() == 1) {
            return effectText(first);
        }
        return effectText(first) + "를 주고 " + effectText(effects.get(1));
    }

    private String effectText(Effect effect) {
        return effect.type().getText(effect.getAmount());
    }
}
