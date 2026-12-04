package sorrygame.controller;

import sorrygame.model.Board;
import sorrygame.model.Deck;
import sorrygame.model.Pawn;
import sorrygame.model.Player;
import sorrygame.model.cards.Card;
import sorrygame.view.GameView;

public class GameController {

    //attributes
    private Board board;
    private Player[] players;
    private Deck deck;
    private Player currentPlayer;
    private Card currentCard;
    private GameView view;
    private Player winner;
    private int currentPlayerIndex;
    private boolean gameOver;

    //constructor
    public GameController() {}

    //methods
    public void initializeGame() {}
    public Card drawCard() {return null;}
    public void handleMove(Pawn pawn) {}
    public void handleSwap(Pawn ownPawn, Pawn opponentPawn) {}
    public void handleSplitMove(Pawn firstPawn, int firstSteps, Pawn secondPawn, int secondSteps) {}
    public void fold() {}
    public boolean checkFold() {return false;}
    public boolean hasAnyLegalMove() {return false;}
    public void endTurn() {}
    public void changePlayer() {}
    public boolean checkGameOver() {return false;}
    public void notifyView() {}
    public Player getCurrentPlayer() {return currentPlayer;}
    public Card getCurrentCard() {return currentCard;}
    public Player getWinner() {return winner;}
}
