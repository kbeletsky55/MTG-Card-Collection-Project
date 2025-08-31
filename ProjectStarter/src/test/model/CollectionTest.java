package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CollectionTest {

    Collection testCollection;
    Deck testDeck1;
    Deck testDeck2;
    Card testCard;
    Card testCard2;

    @BeforeEach
    void setUp() {
        testCollection = new Collection();
        testDeck1 = new Deck("Deck 1");
        testDeck2 = new Deck("Deck 2");
        testCard = new Spell("Name", 1, "Effects");
        testCard2 = new Spell("Spell 2", 4, "More effects");
    }

    @Test
    void testConstructor() {
        assertTrue(testCollection.getAllCards().isEmpty());
        assertTrue(testCollection.getDecks().isEmpty());
    }

    @Test
    void testAddDeck() {
        testCollection.addDeck(testDeck1);
        assertEquals(1, testCollection.getDecks().size());
        assertEquals(testDeck1, testCollection.getDecks().get(0));
    }

    @Test
    void testAddCardToCollection() {
        testCollection.addCardToCollection(testCard);
        assertEquals(1, testCollection.getAllCards().size());
        assertTrue(testCollection.getAllCards().contains(testCard));

        testCollection.addCardToCollection(testCard2);
        assertEquals(2, testCollection.getAllCards().size());
        assertEquals(testCard, testCollection.getAllCards().get(0));
        assertEquals(testCard2, testCollection.getAllCards().get(1));
    }

    @Test
    void testAddCardToDeck() {
        testCollection.addCardToDeck(testCard, testDeck1);
        assertEquals(1, testDeck1.getCards().size());
        assertTrue(testDeck1.getCards().contains(testCard));

        testCollection.addCardToDeck(testCard, testDeck1);
        assertEquals(1, testDeck1.getCards().size());
        assertTrue(testDeck1.getCards().contains(testCard));

        testCollection.addCardToDeck(testCard2, testDeck1);
        assertEquals(2, testDeck1.getCards().size());
        assertEquals(testCard, testDeck1.getCards().get(0));
        assertEquals(testCard2, testDeck1.getCards().get(1));

        testCollection.addCardToDeck(testCard, testDeck2);
        assertEquals(1, testDeck2.getCards().size());
        assertTrue(testDeck2.getCards().contains(testCard));
        assertEquals(2, testDeck1.getCards().size());
        assertEquals(testCard, testDeck1.getCards().get(0));
        assertEquals(testCard2, testDeck1.getCards().get(1));
    }

    @Test
    void testGetAllCardNames() {
        assertTrue(testCollection.getAllCardNames().isEmpty());

        testCollection.addCardToCollection(testCard);
        assertEquals(1, testCollection.getAllCardNames().size());
        assertTrue(testCollection.getAllCardNames().contains("Name"));

        testCollection.addCardToCollection(testCard2);
        assertEquals(2, testCollection.getAllCardNames().size());
        assertEquals("Name", testCollection.getAllCardNames().get(0));
        assertEquals("Spell 2", testCollection.getAllCardNames().get(1));
    }

    @Test
    void testSearchCollection() {
        assertTrue(testCollection.searchCollection("").isEmpty());

        testCollection.addCardToCollection(testCard);
        assertEquals(1, testCollection.searchCollection("Name").size());
        assertTrue(testCollection.searchCollection("Name").contains(testCard));
        assertTrue(testCollection.searchCollection("a").contains(testCard));
        assertTrue(testCollection.searchCollection("i").isEmpty());

        testCollection.addCardToCollection(testCard2);
        assertEquals(2, testCollection.searchCollection("e").size());
        assertTrue(testCollection.searchCollection("e").contains(testCard));
        assertTrue(testCollection.searchCollection("e").contains(testCard2));
        assertEquals(1, testCollection.searchCollection("spell").size());
        assertTrue(testCollection.searchCollection("spell").contains(testCard2));
    }

    @Test
    void testGetAllDeckNames() {
        assertTrue(testCollection.getAllDeckNames().isEmpty());

        testCollection.addDeck(testDeck1);
        assertEquals(1, testCollection.getAllDeckNames().size());
        assertTrue(testCollection.getAllDeckNames().contains("Deck 1"));

        testCollection.addDeck(testDeck2);
        assertEquals(2, testCollection.getAllDeckNames().size());
        assertEquals("Deck 1", testCollection.getAllDeckNames().get(0));
        assertEquals("Deck 2", testCollection.getAllDeckNames().get(1));
    }

}
