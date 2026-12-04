package sorrygame.model;

import java.util.ArrayList;
import sorrygame.model.squares.HomeSquare;
import sorrygame.model.squares.SafetyZoneSquare;
import sorrygame.model.squares.Square;
import sorrygame.model.squares.StartSlideSquare;
import sorrygame.model.squares.StartSquare;

public class Board {
    //attributes
    private Square[][] grid;
    private ArrayList<Square> mainTrack;
    private StartSquare[] startSquares;
    private HomeSquare[] homeSquares;
    private SafetyZoneSquare[][] safetyZones;
    private StartSlideSquare[] slideStarts;

    //constructor
    public Board() {
        this.mainTrack = new ArrayList<>();
    }

    //methods
    public void initializeBoard(Player[] players) {}
    public Square getSquare(int row, int column) {return null;}
    public Square getTrackSquare(int position) {return null;}
    public StartSquare getStartSquare(Player player) {return null;}
    public HomeSquare getHomeSquare(Player player) {return null;}
    public SafetyZoneSquare getSafetyZoneSquare(Player player, int position) {return null;}
    public Square getDestination(Pawn pawn, int steps, boolean movingForward) {return null;}
    public boolean canMove(Pawn pawn, int steps, boolean movingForward) {return false;}
    public boolean canStartPawn(Pawn pawn) {return false;}
    public void movePawn(Pawn pawn, Square destination) {}
    public void sendPawnToStart(Pawn pawn) {}
    public void swapPawns(Pawn firstPawn, Pawn secondPawn) {}
    public void activateSlide(StartSlideSquare slideStart) {}
    public ArrayList<Square> getMainTrack() {return mainTrack;}
}
