package org.hexha.majyan.player;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

import org.hexha.majyan.tile.Tile;

public class Hand {
    private final List<Tile> tiles;
    private Tile drawnTile;

    public Hand() {
        this.tiles = new ArrayList<>();
        this.drawnTile = null;
    }

    public int getConcealedCount() {
        return tiles.size();
    }

    public boolean hasDrawnTile() {
        return drawnTile != null;
    }

    public int getTotalCount() {
        return getConcealedCount() + (hasDrawnTile() ? 1 : 0);
    }

    public Tile getDrawnTile() {
        return drawnTile;
    }

    public void addInitialTile(Tile tile) {
        if (tile == null) {
            throw new IllegalArgumentException();
        }

        if (containsTileId(tile.getId())) {
            throw new IllegalArgumentException();
        }

        tiles.add(tile);
    }

    private boolean containsTileId(int id) {
        // 직접 구현

        for (Tile tile : tiles) {
            if (tile.getId() == id) {
                return true;
            }
        }

        return hasDrawnTile() && drawnTile.getId() == id;
    }

    public void draw(Tile tile) {
        if (tile == null) {
            throw new IllegalArgumentException();
        }

        if (hasDrawnTile()) {
            throw new IllegalStateException();
        }

        if (containsTileId(tile.getId())) {
            throw new IllegalArgumentException();
        }

        drawnTile = tile;
    }

    public Tile discard(int tileId) {
        if(!containsTileId(tileId)) {
            throw new IllegalArgumentException();
        }

        if(hasDrawnTile()&&drawnTile.getId()==tileId){
            Tile tmp = drawnTile;
            drawnTile = null;
            return tmp;
        }
    }
}
