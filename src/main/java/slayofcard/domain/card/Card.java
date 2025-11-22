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
}
