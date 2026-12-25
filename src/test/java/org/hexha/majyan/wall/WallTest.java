package org.hexha.majyan.wall;

import java.util.ArrayList;
import java.util.List;

import org.hexha.majyan.rule.GameRules;
import org.hexha.majyan.tile.Tile;
import org.hexha.majyan.tile.TileGenerator;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class WallTest {
    
    @Test
    void initialWallCountTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        assertEquals(122, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void initialWallNotEmptyTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);
        
        assertFalse(wall.isEmpty());
    }

    @Test
    void nullTilesTest(){
        assertThrows(IllegalArgumentException.class, () -> new Wall(null));
    }

    @Test
    void invalidTileCountTest(){
        List<Tile> tiles = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> new Wall(tiles));
    }

    @Test
    void drawTileCountTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);
        assertNotNull(wall.draw());

        assertEquals(121, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void drawOrderTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for(int i=0;i<3;i++){
            assertEquals(tiles.get(i).getId(), wall.draw().getId());
        }
    }

    @Test
    void emptyWallTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for(int i=0;i<122;i++){
            wall.draw();
        }

        assertEquals(0, wall.getRemainingCount());
        assertTrue(wall.isEmpty());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void drawFromEmptyWallTest(){
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for(int i=0;i<122;i++){
            wall.draw();
        }

        assertThrows(IllegalStateException.class, () -> wall.draw());
    }
}
