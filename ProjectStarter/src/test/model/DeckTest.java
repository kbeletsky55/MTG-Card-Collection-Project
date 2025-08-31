package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DeckTest {

    Deck testDeck;
    Creature blueCreature;
    Creature redCreature;
    Creature colourless;
    Spell greenSpell;
    Spell multiColoured;
    Spell anotherBlue;

    @BeforeEach
    void setUp() {
        testDeck = new Deck("Blue/Red Deck");

        blueCreature = new Creature("Frost Lynx", 3, 2, 1);
        blueCreature.addColour(Colour.BLUE);

        redCreature = new Creature("Goblin", 1, 2, 3);
        redCreature.addColour(Colour.RED);

        colourless = new Creature("Bird", 4, 3, 2);

        greenSpell = new Spell("Growth", 1, "Add +5/+5 counter to target creature");
        greenSpell.addColour(Colour.GREEN);

        multiColoured = new Spell("Life Drain", 1, "Opponent loses 3 life");
        multiColoured.addColour(Colour.BLACK);
        multiColoured.addColour(Colour.WHITE);

        anotherBlue = new Spell("See the Future", 2, "Look at the top 3 cards of your deck");
        anotherBlue.addColour(Colour.BLUE);
    }

    @Test
    void testConstructor() {
        assertEquals("Blue/Red Deck", testDeck.getName());
        assertTrue(testDeck.getCards().isEmpty());
    }

    @Test
    void testAddCard() {
        assertTrue(testDeck.getCards().isEmpty());
        assertTrue(testDeck.addCard(blueCreature));
        assertEquals(1, testDeck.getCards().size());
        assertTrue(testDeck.getCards().contains(blueCreature));

        assertTrue(testDeck.addCard(redCreature));
        assertEquals(2, testDeck.getCards().size());
        assertEquals(blueCreature, testDeck.getCards().get(0));
        assertEquals(redCreature, testDeck.getCards().get(1));

        assertFalse(testDeck.addCard(blueCreature));
        assertEquals(2, testDeck.getCards().size());
        assertEquals(blueCreature, testDeck.getCards().get(0));
        assertEquals(redCreature, testDeck.getCards().get(1));
    }

    @Test
    void testGetDeckColour() {
        assertNull(testDeck.getDeckColour());

        testDeck.addCard(colourless);
        assertTrue(testDeck.getDeckColour().isEmpty());

        testDeck.addCard(blueCreature);
        assertEquals(1, testDeck.getDeckColour().size());
        assertTrue(testDeck.getDeckColour().contains(Colour.BLUE));

        testDeck.addCard(multiColoured);
        assertEquals(3, testDeck.getDeckColour().size());
        assertEquals(Colour.BLUE, testDeck.getDeckColour().get(0));
        assertEquals(Colour.BLACK, testDeck.getDeckColour().get(1));
        assertEquals(Colour.WHITE, testDeck.getDeckColour().get(2));

        testDeck.addCard(anotherBlue);
        assertEquals(3, testDeck.getDeckColour().size());
        assertEquals(Colour.BLUE, testDeck.getDeckColour().get(0));
        assertEquals(Colour.BLACK, testDeck.getDeckColour().get(1));
        assertEquals(Colour.WHITE, testDeck.getDeckColour().get(2));

        testDeck.addCard(greenSpell);
        assertEquals(4, testDeck.getDeckColour().size());
        assertEquals(Colour.BLUE, testDeck.getDeckColour().get(0));
        assertEquals(Colour.BLACK, testDeck.getDeckColour().get(1));
        assertEquals(Colour.WHITE, testDeck.getDeckColour().get(2));
        assertEquals(Colour.GREEN, testDeck.getDeckColour().get(3));
    }

    @Test
    void testSearchDeck() {
        assertTrue(testDeck.searchDeck("o").isEmpty());

        testDeck.addCard(blueCreature);
        assertEquals(1, testDeck.searchDeck("frost lynx").size());
        assertEquals(1, testDeck.searchDeck("lynx").size());
        assertTrue(testDeck.searchDeck("lynx").contains(blueCreature));
        assertEquals(1, testDeck.searchDeck("frost").size());
        assertEquals(0, testDeck.searchDeck("a").size());

        testDeck.addCard(redCreature);
        assertEquals(2, testDeck.searchDeck("o").size());
        assertEquals(blueCreature, testDeck.searchDeck("o").get(0));
        assertEquals(redCreature, testDeck.searchDeck("o").get(1));
        assertEquals(1, testDeck.searchDeck("goblin").size());
        assertTrue(testDeck.searchDeck("goblin").contains(redCreature));
    }

    @Test
    void testGetNumCards() {
        assertEquals(0, testDeck.getNumCards());

        testDeck.addCard(redCreature);
        assertEquals(1, testDeck.getNumCards());

        testDeck.addCard(blueCreature);
        assertEquals(2, testDeck.getNumCards());

        testDeck.addCard(anotherBlue);
        assertEquals(3, testDeck.getNumCards());

        testDeck.addCard(anotherBlue);
        assertEquals(3, testDeck.getNumCards());
    }

    @Test
    void testSetters() {
        assertEquals("Blue/Red Deck", testDeck.getName());
        testDeck.setName("Rainbow Deck");
        assertEquals("Rainbow Deck", testDeck.getName());
    }

}
