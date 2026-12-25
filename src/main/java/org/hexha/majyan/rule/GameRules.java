package org.hexha.majyan.rule;

public class GameRules {
    private final int redManCount;
    private final int redPinCount;
    private final int redSouCount;

    public GameRules() {
        this.redManCount = 1;
        this.redPinCount = 1;
        this.redSouCount = 1;
    }

    public int getRedManCount() {
        return redManCount;
    }

    public int getRedPinCount() {
        return redPinCount;
    }

    public int getRedSouCount() {
        return redSouCount;
    }
}
