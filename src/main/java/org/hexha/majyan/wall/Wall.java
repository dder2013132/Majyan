package org.hexha.majyan.wall;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import org.hexha.majyan.tile.Tile;

public class Wall {
    private final Deque<Tile> liveWall;
    private final Tile[] deadWall;
    private int usedRinshanCount = 0;

    public Wall(List<Tile> shuffledTiles) {
        if (shuffledTiles == null || shuffledTiles.size() != 136) {
            throw new IllegalArgumentException();
        }

        liveWall = new ArrayDeque<>();
        deadWall = new Tile[14];

        for (int i = 0; i < shuffledTiles.size(); i++) {
            if (i < 122) {
                liveWall.addLast(shuffledTiles.get(i));
            } else {
                deadWall[i - 122] = shuffledTiles.get(i);
            }
        }
    }

    public int getRemainingCount() {
        return liveWall.size();
    }

    public int getDeadWallCount() {
        return deadWall.length;
    }

    public boolean isEmpty() {
        return liveWall.isEmpty();
    }

    public Tile draw() {
        if (liveWall.isEmpty()) {
            throw new IllegalStateException();
        }

        return liveWall.removeFirst();
    }

    public boolean hasRinshanRemaining() {
        return usedRinshanCount < 4;
    }

    public Tile drawRinshan() {
        // 직접 구현
        if (!hasRinshanRemaining() || isEmpty()) {
            throw new IllegalStateException();
        }

        Tile rinshanTile = deadWall[usedRinshanCount];
        deadWall[usedRinshanCount] = liveWall.pollLast();
        usedRinshanCount++;

        return rinshanTile;
    }

    public int getDoraIndicatorCount() {
        return usedRinshanCount + 1;
    }

    public List<Tile> getDoraIndicators() {
        return getIndicators(4);
    }

    public List<Tile> getUraDoraIndicators() {
        return getIndicators(9);
    }

    private List<Tile> getIndicators(int startIndex) {
        // 공통 조회 로직
        List<Tile> tiles = new ArrayList<>();

        for (int i = startIndex; i < getDoraIndicatorCount() + startIndex; i++) {
            tiles.add(deadWall[i]);
        }

        return tiles;
    }

    public Tile[] getDeadWallSnapshot() {
        // 직접 구현
        return deadWall.clone();
    }
}
