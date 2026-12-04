package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class NumberSevenCard extends NumberCard{
    //constructor
    public NumberSevenCard(String description) {
        super(7, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}

    public boolean canSplitMove(Pawn pawn1, int steps1, Pawn pawn2, int steps2, Board board) {return false;}
    public void splitMove(Pawn pawn1, int steps1, Pawn pawn2, int steps2, Board board) {}
}
