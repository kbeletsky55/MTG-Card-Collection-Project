package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Ability;
import model.Card;
import model.Collection;
import model.Colour;
import model.Creature;
import model.Deck;
import model.Spell;
import model.Type;

public class JsonTest {
    protected void checkCollection(Collection collection) {
        Card firstCard = collection.getAllCards().get(0);
        Card secondCard = collection.getAllCards().get(1);

        assertEquals(2, collection.getAllCards().size());

        checkCards(firstCard, secondCard);

        Deck firstDeck = collection.getDecks().get(0);
        Deck secondDeck = collection.getDecks().get(1);

        assertEquals(2, collection.getDecks().size());
        assertEquals("White Deck", collection.getAllDeckNames().get(0));
        assertEquals("Black/Blue Deck", collection.getAllDeckNames().get(1));
        assertEquals(1, firstDeck.getCards().size());
        checkCards(firstDeck.getCards().get(0), secondCard);
        assertEquals(0, secondDeck.getCards().size());
    }

    private void checkCards(Card firstCard, Card secondCard) {
        assertEquals("Star Charter", firstCard.getName());
        assertEquals(4, firstCard.getCost());
        assertEquals(1, firstCard.getColour().size());
        assertEquals(Colour.WHITE, firstCard.getColour().get(0));
        assertEquals(Type.CREATURE, firstCard.getType());
        assertEquals(3, ((Creature) firstCard).getPower());
        assertEquals(1, ((Creature) firstCard).getToughness());
        assertEquals(1, ((Creature) firstCard).getAbilities().size());
        assertEquals(Ability.FLYING, ((Creature) firstCard).getAbilities().get(0));

        assertEquals("Lightning Bolt", secondCard.getName());
        assertEquals(1, secondCard.getCost());
        assertEquals(2, secondCard.getColour().size());
        assertEquals(Colour.RED, secondCard.getColour().get(0));
        assertEquals(Colour.GREEN, secondCard.getColour().get(1));
        assertEquals(Type.SPELL, secondCard.getType());
        assertEquals("Lightning Bolt deals 3 damage to target creature or player.",
                ((Spell) secondCard).getEffects());
    }

}
