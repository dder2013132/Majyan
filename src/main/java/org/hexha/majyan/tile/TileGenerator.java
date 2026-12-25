package org.hexha.majyan.tile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.hexha.majyan.rule.GameRules;

public class TileGenerator {

    public List<Tile> generate() {
        List<Tile> tiles = new ArrayList<>(136);

        // 직접 구현
        int id = 0;
        for (TileType type : TileType.values()) {
            for (int num = 0; num < 4; num++) {
                boolean redDora = false;
                tiles.add(new Tile(type, id, redDora));
                id++;
            }
        }

        return tiles;
    }

    public List<Tile> generate(GameRules rules) {
        if (rules == null) {
            throw new IllegalArgumentException("Game rules cannot be null.");
        }

        List<Tile> tiles = generate();

        // Red Dora 적용
        replaceRedDora(tiles, TileType.MAN_5, rules.getRedManCount());
        replaceRedDora(tiles, TileType.PIN_5, rules.getRedPinCount());
        replaceRedDora(tiles, TileType.SOU_5, rules.getRedSouCount());

        return tiles;
    }

    private void replaceRedDora(
            List<Tile> tiles, TileType type, int count) {

        // 교체 로직
        for (int i = 0; i < tiles.size() && count > 0; i++) {
            Tile tile = tiles.get(i);
            if (tile.getType() == type && !tile.isRedDora()) {
                tiles.set(i, new Tile(type, tile.getId(), true));
                count--;
            }
        }
    }

    public List<Tile> generateShuffled(GameRules rules) {
        return generateShuffled(rules, new Random());
    }

    public List<Tile> generateShuffled(GameRules rules, Random random) {
        // 셔플 로직
        if (random == null) {
            throw new IllegalArgumentException("Random cannot be null.");
        }
        List<Tile> tiles = generate(rules);
        Collections.shuffle(tiles, random);
        return tiles;
    }
}
