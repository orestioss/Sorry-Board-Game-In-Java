package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;
import sorrygame.model.Player;

public class NumberTenCard extends NumberCard{
    //constructor
    public NumberTenCard(String description) {
        super(10, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}

    public boolean mustMoveBackward(Player player, Board board) {return false;}
}
