package slayofcard.domain.card;

import java.util.List;

public enum CardType {
    STRIKE(
            "Strike",
            1,
            5
    ),

    DEFEND(
            "Defend",
            1,
            List.of(
                    CardEffectSpec.block(2)
            )
    ),

    BASH(
            "Bash",
            2,
            List.of(
                    CardEffectSpec.attack(5),
                    CardEffectSpec.vulnerable(1)
            )
    ),

    POISON_DAGGER(
            "Poison Dagger",
            1,
            List.of(
                    CardEffectSpec.poison(2)
            )
    );

    private final String displayName;
    private final int cost;
    private final List<CardEffectSpec> effects;

    CardType(String displayName, int cost, List<CardEffectSpec> effects) {
        this.displayName = displayName;
        this.cost = cost;
        this.effects = List.copyOf(effects);
    }

    public String displayName() {
        return displayName;
    }

    public int cost() {
        return cost;
    }

    public List<CardEffectSpec> effects() {
        return effects;
    }
}
