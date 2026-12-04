package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class NumberTwoCard extends NumberCard {
    //constructor
    public NumberTwoCard(String description) {
        super(2, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}

    public boolean playAgain() {return true;}
}
