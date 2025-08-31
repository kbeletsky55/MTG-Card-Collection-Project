package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

public class SpellTest {

    Spell testSpell;
    List<Colour> colourList;

    @BeforeEach
    void setUp() {
        testSpell = new Spell("Lightning Bolt", 1, "Deals 3 damage to player or creature.");
    }

    @Test
    void testConstructorAndSetter() {
        assertEquals("Deals 3 damage to player or creature.", testSpell.getEffects());
        testSpell.setEffects("Test.");
        assertEquals("Test.", testSpell.getEffects());
    }

}
