package sorrygame.model.cards;

/**
 * Base class for numbered cards.
 * <p>Invariant: the number stays the same after the card is created.</p>
 */
public abstract class NumberCard extends Card{
    /** Number printed on the card. */
    private int number;

    /**
     * Creates a numbered card.
     * @param number card number
     * @param description card description
     * <p>Precondition: the number is one of the numbers listed in the assignment.</p>
     * <p>Postcondition: the number and description are saved in the card.</p>
     */
    public NumberCard(int number, String description) {
        super(description);
        this.number = number;
    }

    /**
     * Returns the number on the card.
     * @return the number on the card
     */
    public int getNumber() {
        return number;
    }
}
