package slayofcard.domain.actionPoint;

public class ActionPoint {
    private static final int MAX_POINT = 3;
    private int current = MAX_POINT;

    public void refill() {
        this.current = MAX_POINT;
    }

    public boolean isUsable(int cost) {
        return current >= cost;
    }

    public void use(int cost) {
        if (!isUsable(cost)) {
            throw new IllegalStateException();
        }
        current -= cost;
    }

    public int current() {
        return current;
    }
}
