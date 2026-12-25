package org.hexha.majyan.tile;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.hexha.majyan.rule.GameRules;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TileGeneratorTest {

    @Test
    void tileCountTest() {
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate();
        assertEquals(136, tiles.size());
    }

    @Test
    void uniqueIdTest() {
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate();
        Set<Integer> ids = new HashSet<>();
        for (Tile tile : tiles) {
            ids.add(tile.getId());
        }
        assertEquals(136, ids.size());
    }

    @Test
    void tileTypeDistributionTest() {
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate();
        Map<TileType, Integer> typeCountMap = new EnumMap<>(TileType.class);
        for (Tile tile : tiles) {
            TileType type = tile.getType();

            int count = typeCountMap.getOrDefault(type, 0);

            typeCountMap.put(type, count + 1);
        }
        for (TileType type : TileType.values()) {
            // 각 종류의 개수가 4인지 검증
            assertEquals(4, typeCountMap.getOrDefault(type, 0), "Invalid tile count: " + type);
        }
    }

    @Test
    void noRedDoraTest() {
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate();
        for (Tile tile : tiles) {
            assertFalse(tile.isRedDora(),
                    "Unexpected red dora: " + tile.getType()
                            + ", ID: " + tile.getId());
        }
    }

    @Test
    void ruleBasedTileCountTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate(rules);
        assertEquals(136, tiles.size());
    }

    @Test
    void redDoraCountTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate(rules);
        assertEquals(3L, tiles.stream()
                .filter(tile -> tile.isRedDora())
                .count());
    }

    @Test
    void redDoraDistributionTest() {
        TileType[] redDoraTypes = {
                TileType.MAN_5,
                TileType.PIN_5,
                TileType.SOU_5
        };
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate(rules);
        for (TileType type : redDoraTypes) {
            long count = tiles.stream()
                    .filter(tile -> tile.getType() == type && tile.isRedDora())
                    .count();
            assertEquals(1L, count, "Invalid red dora count for type: " + type);
        }
    }

    @Test
    void ruleBasedUniqueIdTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> originalTiles = generator.generate();
        List<Tile> modifiedTiles = generator.generate(rules);
        Set<Integer> originalIds = new HashSet<>();
        for (Tile tile : originalTiles) {
            originalIds.add(tile.getId());
        }
        Set<Integer> modifiedIds = new HashSet<>();
        for (Tile tile : modifiedTiles) {
            modifiedIds.add(tile.getId());
        }
        assertEquals(136, modifiedIds.size());
        assertEquals(originalIds, modifiedIds);
    }

    @Test
    void ruleBasedTileDistributionTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();
        List<Tile> tiles = generator.generate(rules);
        EnumMap<TileType, Integer> typeCountMap = new EnumMap<>(TileType.class);
        for (Tile tile : tiles) {
            TileType type = tile.getType();
            int count = typeCountMap.getOrDefault(type, 0);
            typeCountMap.put(type, count + 1);
        }
        for (TileType type : TileType.values()) {
            int expectedCount = 4;
            assertEquals(expectedCount, typeCountMap.getOrDefault(type, 0), "Invalid tile count: " + type);
        }
    }

    @Test
    void nullRuleTest() {
        TileGenerator generator = new TileGenerator();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> generator.generate(null));

        assertEquals("Game rules cannot be null.",
                exception.getMessage());
    }

    @Test
    void shuffledTileIntegrityTest() {
        Set<Integer> shuffledIds = new HashSet<>();
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> originalTiles = generator.generate(rules);
        List<Tile> shuffledTiles = generator.generateShuffled(rules, new Random(42));

        Map<Integer, Tile> originalMap = new HashMap<>();
        for (Tile tile : originalTiles) {
            originalMap.put(tile.getId(), tile);
        }
        for (Tile tile : shuffledTiles) {
            Tile originalTile = originalMap.get(tile.getId());

            assertNotNull(originalTile,
                    "Unknown tile ID: " + tile.getId());

            assertEquals(originalTile.getType(), tile.getType(),
                    "Tile type mismatch for ID: " + tile.getId());

            assertEquals(originalTile.isRedDora(), tile.isRedDora(),
                    "Red Dora status mismatch for ID: " + tile.getId());

            assertTrue(shuffledIds.add(tile.getId()),
                    "Duplicate tile ID: " + tile.getId());
        }

        assertEquals(136, shuffledTiles.size());
    }

    @Test
    void sameSeedShuffleTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> first = generator.generateShuffled(rules, new Random(42));

        List<Tile> second = generator.generateShuffled(rules, new Random(42));

        assertEquals(first.size(), second.size());

        for (int i = 0; i < first.size(); i++) {
            assertEquals(first.get(i).getId(), second.get(i).getId(),
                    "Shuffle order mismatch at index: " + i);
        }
    }

    @Test
    void shuffleOrderTest() {
        boolean orderChanged = false;
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        List<Tile> first = generator.generate(rules);
        List<Tile> second = generator.generateShuffled(
                rules, new Random(42));

        assertEquals(first.size(), second.size());

        for (int i = 0; i < first.size(); i++) {
            if (first.get(i).getId() != second.get(i).getId()) {
                orderChanged = true;
                break;
            }
        }

        assertTrue(orderChanged, "Shuffle did not change tile order.");
    }

    @Test
    void nullRandomTest() {
        GameRules rules = new GameRules();
        TileGenerator generator = new TileGenerator();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> generator.generateShuffled(rules, null));

        assertEquals("Random cannot be null.",
                exception.getMessage());
    }
}
