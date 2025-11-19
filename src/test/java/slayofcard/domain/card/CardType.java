package slayofcard.domain.card;

import java.util.List;
import slayofcard.domain.effect.Effect;
import slayofcard.domain.effect.EffectType;

public enum CardType {
    STRIKE("Strike", 1, List.of(
            EffectType.ATTACK.create(3))
    ),
    DEFEND("Defend", 1, List.of(
            EffectType.REINFORCE.create(2))
    ),
    BASH("Bash", 2, List.of(
            EffectType.ATTACK.create(5),
            EffectType.VULNERABLE.create(1))
    ),
    POISON_DAGGER("Poison Dagger", 1, List.of(
            EffectType.POISON.create(2))
    );

    private final String name;
    private final int cost;
    private final List<Effect> effects;

    CardType(String name, int cost, List<Effect> effects) {
        this.name = name;
        this.cost = cost;
        this.effects = effects;
    }

    public Card createCard() {
        return new Card(this.name, this.cost, this.effects);
    }
}