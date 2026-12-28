package org.hexha.majyan.wall;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    void initialWallCountTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        assertEquals(122, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void initialWallNotEmptyTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        assertFalse(wall.isEmpty());
    }

    @Test
    void nullTilesTest() {
        assertThrows(IllegalArgumentException.class, () -> new Wall(null));
    }

    @Test
    void invalidTileCountTest() {
        List<Tile> tiles = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> new Wall(tiles));
    }

    @Test
    void drawTileCountTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);
        assertNotNull(wall.draw());

        assertEquals(121, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void drawOrderTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for (int i = 0; i < 3; i++) {
            assertEquals(tiles.get(i).getId(), wall.draw().getId());
        }
    }

    @Test
    void emptyWallTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for (int i = 0; i < 122; i++) {
            wall.draw();
        }

        assertEquals(0, wall.getRemainingCount());
        assertTrue(wall.isEmpty());
        assertEquals(14, wall.getDeadWallCount());
    }

    @Test
    void drawFromEmptyWallTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);

        Wall wall = new Wall(tiles);

        for (int i = 0; i < 122; i++) {
            wall.draw();
        }

        assertThrows(IllegalStateException.class, () -> wall.draw());
    }

    @Test
    void drawRinshanTest() {
        // 직접 구현
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        Tile rin = wall.drawRinshan();
        assertEquals(tiles.get(122).getId(), rin.getId());
        assertEquals(121, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
        assertTrue(wall.hasRinshanRemaining());
    }

    @Test
    void rinshanExhaustionTest() {
        // 직접 구현
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        for (int i = 0; i < 4; i++) {
            wall.drawRinshan();
        }

        assertEquals(118, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
        assertFalse(wall.hasRinshanRemaining());
        assertThrows(IllegalStateException.class, () -> wall.drawRinshan());
    }

    @Test
    void rinshanWithEmptyLiveWallTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        for (int i = 0; i < 122; i++) {
            wall.draw();
        }

        assertTrue(wall.hasRinshanRemaining());
        assertThrows(IllegalStateException.class, () -> wall.drawRinshan());
        assertEquals(0, wall.getRemainingCount());
        assertEquals(14, wall.getDeadWallCount());
        assertTrue(wall.hasRinshanRemaining());
    }

    @Test
    void initialDoraIndicatorCountTest() {
        // GameRules 생성
        GameRules rules = new GameRules();
        // TileGenerator 생성
        TileGenerator generator = new TileGenerator();
        // 셔플된 패 생성
        List<Tile> tiles = generator.generateShuffled(rules);
        // Wall 생성
        Wall wall = new Wall(tiles);
        // assertEquals로 초기 도라 표시패 개수 검증
        assertEquals(1, wall.getDoraIndicatorCount());
    }

    @Test
    void doraIndicatorCountAfterRinshanTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        assertEquals(1, wall.getDoraIndicatorCount());
        wall.drawRinshan();
        assertEquals(2, wall.getDoraIndicatorCount());
        wall.drawRinshan();
        assertEquals(3, wall.getDoraIndicatorCount());
    }

    @Test
    void maxDoraIndicatorCountTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);
        for (int i = 0; i < 4; i++) {
            wall.drawRinshan();
        }
        assertEquals(5, wall.getDoraIndicatorCount());
        assertThrows(IllegalStateException.class, () -> wall.drawRinshan());
        assertEquals(5, wall.getDoraIndicatorCount());
    }

    @Test
    void doraIndicatorOrderTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        wall.drawRinshan();
        wall.drawRinshan();

        List<Tile> indicators = wall.getDoraIndicators();

        assertEquals(3, indicators.size());
        for (int i = 0; i < indicators.size(); i++) {
            assertEquals(
                    tiles.get(i + 126).getId(),
                    indicators.get(i).getId());
        }
    }

    @Test
    void uraDoraIndicatorOrderTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        wall.drawRinshan();
        wall.drawRinshan();

        List<Tile> indicators = wall.getUraDoraIndicators();

        assertEquals(3, indicators.size());
        for (int i = 0; i < indicators.size(); i++) {
            assertEquals(
                    tiles.get(i + 131).getId(),
                    indicators.get(i).getId());
        }
    }

    @Test
    void indicatorListIsolationTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        List<Tile> indicators = wall.getDoraIndicators();
        indicators.clear();

        assertEquals(0, indicators.size());

        List<Tile> newIndicators = wall.getDoraIndicators();

        assertEquals(1, newIndicators.size());
        assertEquals(tiles.get(126).getId(), newIndicators.get(0).getId());
    }

    @Test
    void deadWallSnapshotIsolationTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        Tile[] tile = wall.getDeadWallSnapshot();
        assertEquals(14, tile.length);
        tile[0] = null;
        Tile[] wan = wall.getDeadWallSnapshot();
        assertEquals(tiles.get(122).getId(), wan[0].getId());
    }

    @Test
    void deadWallRefillTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        Tile tile = wall.drawRinshan();

        Tile[] wan = wall.getDeadWallSnapshot();

        assertEquals(tiles.get(122).getId(), tile.getId());
        assertEquals(tiles.get(121).getId(), wan[0].getId());
        assertEquals(121, wall.getRemainingCount());
        assertEquals(14, wan.length);
    }

    @Test
    void tileConservationTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generateShuffled(rules);
        Wall wall = new Wall(tiles);

        List<Tile> all = new ArrayList<>();

        for(int i=0;i<4;i++){
            all.add(wall.drawRinshan());
        }

        while(!wall.isEmpty()){
            all.add(wall.draw());
        }

        Tile[] wan = wall.getDeadWallSnapshot();

        for(Tile tile : wan) {
            all.add(tile);
        }
        
        assertEquals(136, all.size());

        Set<Integer> checkSet = new HashSet<>();    

        for(Tile tile : all) {
            checkSet.add(tile.getId());
        }

        assertEquals(all.size(), checkSet.size());

        Set<Integer> checkId = new HashSet<>();

        for(Tile tile : tiles) {
            checkId.add(tile.getId());
        }

        assertEquals(checkSet, checkId);
    }
}
