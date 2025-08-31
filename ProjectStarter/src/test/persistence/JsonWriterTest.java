package persistence;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Type;
import model.Ability;
import model.Card;
import model.Collection;
import model.Colour;
import model.Creature;
import model.Deck;
import model.Spell;

import static org.junit.jupiter.api.Assertions.*;

// REFERENCE: based on the JsonWriterTest in JsonSerializationDemo
public class JsonWriterTest extends JsonTest {

    @Test
    // REFERENCE: testWriterInvalidFile in JsonSerializationDemo
    public void testWriterInvalidFile() {
        try {
            Collection collection = new Collection();
            JsonWriter writer = new JsonWriter("./data/\0illegalfilename.json");
            writer.open();
            fail("IOException expected");
        } catch (IOException e) {
            // expect this thrown
        }
    }

    @Test
    // REFERENCE: testWriterEmptyWorkroom in JsonSerializationDemo
    public void testWriterEmptyCollection() {
        try {
            Collection collection = new Collection();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCollection.json");
            writer.open();
            writer.write(collection);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCollection.json");
            collection = reader.read();
            assertEquals(0, collection.getAllCards().size());
            assertEquals(0, collection.getDecks().size());
        } catch (IOException e) {
            fail("Do not expect this exception");
        }
    }

    @Test
    // REFERENCE: testWriterGeneralWorkroom in JsonSerializationDemo
    public void testWriterTestCollection() {
        try {
            Collection collection = new Collection();
            setUpCollection(collection);
            JsonWriter writer = new JsonWriter("./data/testWriterTestCollection.json");
            writer.open();
            writer.write(collection);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterTestCollection.json");
            collection = reader.read();
            checkCollection(collection);
        } catch (IOException e) {
            fail("Did not expect this exception");
        }
    }

    @Test
    public void testWriterDeckWithCards() {
        Collection collection = new Collection();
        setUpDeckWithCards(collection);
        try {
            JsonWriter writer = new JsonWriter("./data/testWriterTestDeck.json");
            writer.open();
            writer.write(collection);
            writer.close();
            checkDeck(collection);

            JsonReader reader = new JsonReader("./data/testWriterTestDeck.json");
            collection = reader.read();
            checkDeck(collection);
        } catch (IOException e) {
            fail("Did not expect this exception.");
        }

    }

    private void setUpCollection(Collection collection) {
        Creature newCreature = new Creature("Star Charter", 4, 3, 1);
        newCreature.addColour(Colour.WHITE);
        newCreature.addAbility(Ability.FLYING);

        Spell newSpell = new Spell("Lightning Bolt", 1, "Lightning Bolt deals 3 damage to target creature or player.");
        newSpell.addColour(Colour.RED);
        newSpell.addColour(Colour.GREEN);

        Deck testDeckWhite = new Deck("White Deck");
        Deck testDeckBlueBlack = new Deck("Black/Blue Deck");

        collection.addDeck(testDeckWhite);
        collection.addCardToDeck(newCreature, testDeckWhite);
        collection.addDeck(testDeckBlueBlack);
        collection.addCardToCollection(newSpell);
    }

    private void setUpDeckWithCards(Collection deckCollection) {
        Deck redBlueDeck = new Deck("Red/Blue Deck");
        deckCollection.addDeck(redBlueDeck);
        Creature redCreature = new Creature("Test Creature", 3, 4, 5);
        redCreature.addColour(Colour.RED);
        redCreature.addAbility(Ability.REACH);
        Spell blueSpell = new Spell("Test Spell", 3, "Effects");
        blueSpell.addColour(Colour.BLUE);
        redBlueDeck.addCard(redCreature);
        redBlueDeck.addCard(blueSpell);
    }

    private void checkDeck(Collection collection) {
        assertEquals(0, collection.getAllCards().size());
        assertEquals(1, collection.getDecks().size());
        Deck deck = collection.getDecks().get(0);

        assertEquals("Red/Blue Deck", deck.getName());
        assertEquals(2, deck.getCards().size());

        Card creature = deck.getCards().get(0);
        assertEquals("Test Creature", creature.getName());
        assertEquals(Type.CREATURE, creature.getType());
        assertEquals(1, creature.getColour().size());
        assertTrue(creature.getColour().contains(Colour.RED));
        assertEquals(3, creature.getCost());
        assertEquals(4, ((Creature) creature).getPower());
        assertEquals(5, ((Creature) creature).getToughness());
        assertEquals(1, ((Creature) creature).getAbilities().size());
        assertTrue(((Creature) creature).getAbilities().contains(Ability.REACH));

        Card spell = deck.getCards().get(1);
        assertEquals("Test Spell", spell.getName());
        assertEquals(Type.SPELL, spell.getType());
        assertEquals(3, spell.getCost());
        assertEquals(1, spell.getColour().size());
        assertTrue(spell.getColour().contains(Colour.BLUE));
        assertEquals("Effects", ((Spell) spell).getEffects());
    }

}
