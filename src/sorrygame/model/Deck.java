package sorrygame.model;

import java.util.ArrayList;
import sorrygame.model.cards.Card;

/**
 * Manages the 44 cards, the draw pile, and the discarded cards.
 * <p>After initialization, cards are not lost when the draw pile runs out; discarded cards are shuffled and used again.</p>
 */
public class Deck {
    /** Cards that can be drawn. */
    private ArrayList<Card> drawPile;
    /** Cards that have been played and can be reused after shuffling. */
    private ArrayList<Card> discardPile;

    /** Creates two empty card piles. */
    public Deck() {
        this.drawPile = new ArrayList<>();
        this.discardPile = new ArrayList<>();
    }

    /**
     * Creates the game cards and shuffles the draw pile.
     * <p>Postcondition: there are 44 cards: four each of 1, 2, 3, 4, 5, 7, 8, 10, 11, and 12, plus four Sorry! cards.</p>
     */
    public void initializeDeck() {}

    /**
     * Draws the next card.
     * @return the drawn card, or {@code null} if no card is available
     * <p>Precondition: the deck has been initialized.</p>
     * <p>Postcondition: the card is removed from {@code drawPile}. If it is empty, the discard pile is shuffled first.</p>
     */
    public Card drawCard() {return null;}

    /**
     * Puts a played card in the discard pile.
     * @param card card whose turn is finished
     * <p>Precondition: the card is not {@code null} and is not already in a pile.</p>
     * <p>Postcondition: the card is in {@code discardPile}.</p>
     */
    public void discardCard(Card card) {}

    /**
     * Shuffles the cards in the draw pile.
     * <p>Postcondition: the same cards remain in the pile, but their order is random.</p>
     */
    public void shuffleDrawPile() {}

    /**
     * Moves discarded cards to the draw pile and shuffles them.
     * <p>Precondition: the draw pile is empty.</p>
     * <p>Postcondition: the discard pile is empty and its cards are shuffled in the draw pile.</p>
     */
    public void reshuffleDiscardPile() {}

    /**
     * Checks whether there are no cards left to draw.
     * @return {@code true} if the draw pile is empty
     * <p>Postcondition: the deck is unchanged.</p>
     */
    public boolean isEmpty() {return false;}

    /**
     * Counts the cards left to draw.
     * @return number of cards in the draw pile
     * <p>Postcondition: the deck is unchanged.</p>
     */
    public int getRemainingCards() {return 0;}

    /**
     * Returns the draw pile.
     * @return list of cards to draw
     */
    public ArrayList<Card> getDrawPile() {return drawPile;}

    /**
     * Returns the discard pile.
     * @return list of discarded cards
     */
    public ArrayList<Card> getDiscardPile() {return discardPile;}
}
