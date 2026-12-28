package org.hexha.majyan.player;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    @Test
    void normalPlayerCreationTest() {
        Player player = new Player(0, "Junyoung", 25000);
        assertEquals(0, player.getId());
        assertEquals("Junyoung", player.getName());
        assertEquals(25000, player.getScore());
    }

    @Test
    void negativeIdTest() {
        assertThrows(IllegalArgumentException.class, () -> new Player(-1, "Junyoung", 25000));
    }

    @Test
    void nullNameTest() {
        assertThrows(IllegalArgumentException.class, () -> new Player(0, null, 25000));

    }

    @Test
    void emptyNameTest() {
        assertThrows(IllegalArgumentException.class, () -> new Player(0, "", 25000));

    }

    @Test
    void blankNameTest() {
        assertThrows(IllegalArgumentException.class, () -> new Player(0, "   ", 25000));

    }

    @Test
    void negativeInitialScoreTest() {
        assertThrows(IllegalArgumentException.class, () -> new Player(0, "Junyoung", -1));

    }

}
