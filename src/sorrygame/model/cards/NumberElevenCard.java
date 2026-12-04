package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class NumberElevenCard extends NumberCard{
    //constructor
    public NumberElevenCard(String description) {
        super(11, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}

    public boolean canSwap(Pawn ownPawn, Pawn oppPawn) {return false;}
    public void swap(Pawn ownPawn, Pawn oppPawn) {}
}
