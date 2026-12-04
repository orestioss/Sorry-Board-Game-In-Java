package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class SorryCard extends Card{
    //constructor
    public SorryCard(String description) {
        super(description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}

    public boolean canSwap(Pawn ownPawn, Pawn oppPawn) {return false;}
    public void swap(Pawn ownPawn, Pawn oppPawn) {}
}
