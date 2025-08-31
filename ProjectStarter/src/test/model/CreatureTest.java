package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

public class CreatureTest {

    Creature testCreature;
    List<Colour> blueList;

    @BeforeEach
    void runBefore() {
        testCreature = new Creature("Frost Lynx", 3, 2, 1);
    }

    @Test
    void testConstructor() {
        assertEquals("Frost Lynx", testCreature.getName());
        assertEquals(0, testCreature.getColour().size());
        assertEquals(3, testCreature.getCost());
        assertEquals(2, testCreature.getPower());
        assertEquals(1, testCreature.getToughness());
        assertEquals(0, testCreature.getAbilities().size());
        assertEquals(Type.CREATURE, testCreature.getType());
    }

    @Test
    void testSetters() {
        testCreature.setName("Village Bellringer");
        assertEquals("Village Bellringer", testCreature.getName());

        List<Colour> colourList = new ArrayList<>();
        colourList.add(Colour.GREEN);
        colourList.add(Colour.RED);

        testCreature.setColour(colourList);
        assertEquals(2, testCreature.getColour().size());
        assertEquals(Colour.GREEN, testCreature.getColour().get(0));
        assertEquals(Colour.RED, testCreature.getColour().get(1));

        testCreature.setType(Type.SPELL);
        assertEquals(Type.SPELL, testCreature.getType());
        testCreature.setType(Type.CREATURE);
        assertEquals(Type.CREATURE, testCreature.getType());

        testCreature.setCost(2);
        assertEquals(2, testCreature.getCost());

        testCreature.setPower(5);
        assertEquals(5, testCreature.getPower());
        testCreature.setToughness(3);
        assertEquals(3, testCreature.getToughness());

        testAbilityList(testCreature);
    }

    private void testAbilityList(Creature testCreature) {
        List<Ability> abilityList = new ArrayList<>();
        abilityList.add(Ability.TRAMPLE);
        abilityList.add(Ability.DEATHTOUCH);
        testCreature.setAbilities(abilityList);
        assertEquals(2, testCreature.getAbilities().size());
        assertEquals(Ability.TRAMPLE, testCreature.getAbilities().get(0));
        assertEquals(Ability.DEATHTOUCH, testCreature.getAbilities().get(1));
    }

    @Test
    void testIsColourAndAddColour() {
        testCreature.addColour(Colour.BLUE);
        assertTrue(testCreature.isColour(Colour.BLUE));
        assertFalse(testCreature.isColour(Colour.BLACK));
        assertFalse(testCreature.isColour(Colour.GREEN));
        assertFalse(testCreature.isColour(Colour.RED));
        assertFalse(testCreature.isColour(Colour.WHITE));

        testCreature.addColour(Colour.BLACK);
        assertTrue(testCreature.isColour(Colour.BLUE));
        assertTrue(testCreature.isColour(Colour.BLACK));
        assertFalse(testCreature.isColour(Colour.GREEN));
        assertFalse(testCreature.isColour(Colour.RED));
        assertFalse(testCreature.isColour(Colour.WHITE));

        testCreature.addColour(Colour.RED);
        assertTrue(testCreature.isColour(Colour.BLUE));
        assertTrue(testCreature.isColour(Colour.BLACK));
        assertFalse(testCreature.isColour(Colour.GREEN));
        assertTrue(testCreature.isColour(Colour.RED));
        assertFalse(testCreature.isColour(Colour.WHITE));
    }

    @Test
    void testAddColourTwice() {
        testCreature.addColour(Colour.BLACK);
        assertEquals(1, testCreature.getColour().size());
        assertTrue(testCreature.getColour().contains(Colour.BLACK));
        testCreature.addColour(Colour.BLACK);
        assertEquals(1, testCreature.getColour().size());
        assertTrue(testCreature.getColour().contains(Colour.BLACK));
    }

    @Test
    void testNameContainsDoesNotContain() {
        assertFalse(testCreature.nameContains("a"));
        assertFalse(testCreature.nameContains("hello"));
        assertFalse(testCreature.nameContains("Frosty"));
        assertFalse(testCreature.nameContains("frosty"));
        assertFalse(testCreature.nameContains("lynxx"));
        assertFalse(testCreature.nameContains("FrostLynx"));
    }

    @Test
    void testNameContainsContains() {
        assertTrue(testCreature.nameContains("Frost Lynx"));
        assertTrue(testCreature.nameContains("Frost"));
        assertTrue(testCreature.nameContains("Lynx"));
        assertTrue(testCreature.nameContains("frost lynx"));
        assertTrue(testCreature.nameContains("frost"));
        assertTrue(testCreature.nameContains("lynx"));
        assertTrue(testCreature.nameContains("fr"));
        assertTrue(testCreature.nameContains("lyn"));
        assertTrue(testCreature.nameContains("FROST LYNX"));
        assertTrue(testCreature.nameContains("FrOsT LyNx"));
    }

    @Test
    void testCostEqualTo() {
        assertTrue(testCreature.costEqualTo(3));
        assertFalse(testCreature.costEqualTo(2));
        assertFalse(testCreature.costEqualTo(4));
    }

    @Test
    void testAddAbility() {
        assertEquals(0, testCreature.getAbilities().size());

        assertTrue(testCreature.addAbility(Ability.FLASH));
        assertEquals(1, testCreature.getAbilities().size());
        assertTrue(testCreature.getAbilities().contains(Ability.FLASH));
        assertTrue(testCreature.hasAbility(Ability.FLASH));
        assertFalse(testCreature.hasAbility(Ability.REACH));

        assertFalse(testCreature.addAbility(Ability.FLASH));
        assertEquals(1, testCreature.getAbilities().size());
        assertTrue(testCreature.getAbilities().contains(Ability.FLASH));

        assertTrue(testCreature.addAbility(Ability.REACH));
        assertEquals(2, testCreature.getAbilities().size());
        assertEquals(Ability.FLASH, testCreature.getAbilities().get(0));
        assertEquals(Ability.REACH, testCreature.getAbilities().get(1));
        assertTrue(testCreature.hasAbility(Ability.FLASH));
        assertTrue(testCreature.hasAbility(Ability.REACH));
    }

}
