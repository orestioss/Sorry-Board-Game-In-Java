package sorrygame.model.cards;


import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * A Sorry! card. This class stores the description and state shared by all cards.
 * <p>Invariant: the description does not change after the card is created.</p>
 */
public abstract class Card {
    /** Shows whether the card has been played. */
    private boolean played;
    /** Text that describes the card. */
    private String description;

    /**
     * Creates a card with a description.
     * @param description card description
     * <p>Precondition: description is not {@code null}.</p>
     * <p>Postcondition: the description is saved and the card has not been played.</p>
     */
    public Card(String description) {
        this.description = description;
    }

    /**
     * Checks whether this card can be used with the given pawn.
     * @param pawn pawn to check
     * @param board board where the move would happen
     * @return {@code true} if the move is allowed
     * <p>Precondition: the pawn and board are not {@code null}.</p>
     * <p>Postcondition: the game state is unchanged.</p>
     */
    public abstract boolean canPlay(Pawn pawn, Board board);

    /**
     * Makes this card's move with the selected pawn.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the move has been checked and is legal.</p>
     * <p>Postcondition: the pawn has moved according to the card.</p>
     */
    public abstract void movePawn(Pawn pawn, Board board);

    /**
     * Checks whether this card has been played.
     * @return {@code true} if the card has been played
     */
    public boolean isPlayed() {
        return played;
    }

    /**
     * Sets whether the card has been played.
     * @param played new card state
     * <p>Postcondition: {@code played} has the given value.</p>
     */
    public void setPlayed(boolean played) {
        this.played = played;
    }

    /**
     * Returns the card description.
     * @return the card description
     */
    public String getDescription() {
        return description;
    }
}
