package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class NumberFourCard extends NumberCard {
    //constructor
    public NumberFourCard(String description) {
        super(4, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}
}
