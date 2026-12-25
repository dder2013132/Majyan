package org.hexha.majyan.tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TileTest {

    @Test
    void tileTypeCountTest() {
        assertEquals(34, TileType.values().length);
    }

    @Test
    void normalTileCreationTest() {
        // Test implementation for normal tile creation
        Tile tile = new Tile(TileType.MAN_1, 10, false);
        assertEquals(TileType.MAN_1, tile.getType());
        assertEquals(10, tile.getId());
        assertEquals(false, tile.isRedDora());
    }

    @Test
    void redDoraTileCreationTest() {
        Tile tile = new Tile(TileType.PIN_5, 20, true);
        assertEquals(TileType.PIN_5, tile.getType());
        assertEquals(20, tile.getId());
        assertTrue(tile.isRedDora());
    }

    @Test
    void negativeIdTest() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tile(TileType.MAN_1, -1, false));
    }

    @Test
    void nullTypeTest() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tile(null, 10, false));
    }

    @Test
    void invalidRedDoraNumberTest() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tile(TileType.MAN_3, 10, true));
    }

    @Test
    void invalidRedDoraHonorTest() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tile(TileType.EAST, 10, true));
    }
}
