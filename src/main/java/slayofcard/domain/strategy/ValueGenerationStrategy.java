package slayofcard.domain.strategy;

public interface ValueGenerationStrategy {
    int generate(int min, int max);
}
