package slayofcard.domain.turn;

public enum TurnType {
    PLAYER,
    ENEMY;

    public TurnType swapTurn() {
        if (this.equals(ENEMY)) {
            return PLAYER;
        }
        return ENEMY;
    }
}
