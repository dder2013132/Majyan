package org.hexha.majyan.wall;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import org.hexha.majyan.tile.Tile;

public class Wall {
    private final Deque<Tile> liveWall;
    private final Tile[] deadWall;

    public Wall(List<Tile> shuffledTiles){
        if(shuffledTiles == null||shuffledTiles.size() != 136){
            throw new IllegalArgumentException();
        }

        liveWall = new ArrayDeque<>();
        deadWall = new Tile[14];

        for(int i=0;i<shuffledTiles.size();i++){
            if(i<122){
                liveWall.addLast(shuffledTiles.get(i));
            }
            else{
                deadWall[i-122] = shuffledTiles.get(i);
            }
        }
    }

    public int getRemainingCount() {
        return liveWall.size();
    }

    public int getDeadWallCount() {
        return deadWall.length;
    }

    public boolean isEmpty(){
        return liveWall.isEmpty();
    }

    public Tile draw() {
        if(liveWall.isEmpty()){
            throw new IllegalStateException();
        }

        return liveWall.removeFirst();
    }

}
