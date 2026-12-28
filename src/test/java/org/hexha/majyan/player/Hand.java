package org.hexha.majyan.player;

import java.util.ArrayList;
import java.util.List;

import org.hexha.majyan.tile.Tile;

public class Hand {
    private final List<Tile> tiles;
    private Tile drawnTile;

    public Hand () {
        this.tiles = new ArrayList<>();
        this.drawnTile = null;
    }
}
