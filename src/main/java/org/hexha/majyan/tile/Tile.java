package org.hexha.majyan.tile;

public class Tile {
    private final TileType type;
    private final int id;
    private final boolean redDora;

    public Tile(TileType type, int id, boolean redDora) {
        if (id < 0) {
            throw new IllegalArgumentException("Invalid tile ID.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Tile type cannot be null.");
        }
        if (redDora && type != TileType.MAN_5
                && type != TileType.PIN_5
                && type != TileType.SOU_5) {
            throw new IllegalArgumentException(
                    "Red dora can only be applied to 5-man, 5-pin, or 5-sou tiles.");
        }
        this.type = type;
        this.id = id;
        this.redDora = redDora;
    }

    public TileType getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    public boolean isRedDora() {
        return redDora;
    }
}