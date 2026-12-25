package org.hexha.majyan.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GameRulesTest {
    
    @Test
    void defaultRedDoraCountTest() {
        GameRules rules = new GameRules();
        assertEquals(1, rules.getRedManCount());
        assertEquals(1, rules.getRedPinCount());
        assertEquals(1, rules.getRedSouCount());
    }
}
