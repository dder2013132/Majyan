package org.hexha.majyan.player;

public class Player {
    private final int id;
    private final String name;
    private int score;

    public Player (int id, String name, int score) {
        if (id < 0) {
            throw new IllegalArgumentException("Invalid player ID.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be null or blank.");
        }

        if (score < 0) {
            throw new IllegalArgumentException("Invalid player score.");
        }

        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}
